#!/usr/bin/env python3
"""Generate Brotherhood icons from Logo_white.png / Logo_dark.png."""

from __future__ import annotations

import struct
import zlib
from pathlib import Path

from PIL import Image, ImageOps

ROOT = Path(__file__).resolve().parents[1]
NOD_DIR = Path(r"C:\Users\hex\Pictures\NOD")

LOGO_LIGHT = NOD_DIR / "Logo_white.png"
LOGO_DARK = NOD_DIR / "Logo_dark.png"

BG_DARK = (10, 10, 12)

ICON_SIZE = 512
UI_PAD_RATIO = 0.02
ANDROID_FOREGROUND_DP = 108
ANDROID_DENSITIES = {
    "mipmap-mdpi": 1,
    "mipmap-hdpi": 1.5,
    "mipmap-xhdpi": 2,
    "mipmap-xxhdpi": 3,
    "mipmap-xxxhdpi": 4,
}


def strip_background(img: Image.Image, mode: str) -> Image.Image:
    rgba = img.convert("RGBA")
    data = rgba.load()
    w, h = rgba.size
    for y in range(h):
        for x in range(w):
            r, g, b, a = data[x, y]
            if a == 0:
                continue
            lum = 0.299 * r + 0.587 * g + 0.114 * b
            chroma = max(r, g, b) - min(r, g, b)
            if mode == "light":
                if lum > 242 and chroma < 25:
                    data[x, y] = (0, 0, 0, 0)
                elif lum > 210 and chroma < 35:
                    fade = int(max(0, min(255, 255 - (lum - 210) * 8)))
                    data[x, y] = (r, g, b, min(a, fade))
            else:
                if lum < 28:
                    data[x, y] = (0, 0, 0, 0)
                elif lum < 55 and chroma < 30:
                    fade = int(max(0, min(255, (lum - 28) * 9)))
                    data[x, y] = (r, g, b, min(a, fade))
                elif r > 55 and g < 55 and b < 55 and r > g + 18 and r > b + 18 and lum < 150:
                    data[x, y] = (0, 0, 0, 0)
    bbox = rgba.getbbox()
    return rgba.crop(bbox) if bbox else rgba


def extract_shimmer_layer(logo: Image.Image) -> Image.Image:
    rgba = logo.convert("RGBA")
    out = Image.new("RGBA", rgba.size, (0, 0, 0, 0))
    src = rgba.load()
    dst = out.load()
    w, h = rgba.size
    for y in range(h):
        for x in range(w):
            r, g, b, a = src[x, y]
            if a < 24:
                continue
            lum = 0.299 * r + 0.587 * g + 0.114 * b
            chroma = max(r, g, b) - min(r, g, b)
            if 95 <= lum <= 235 and chroma < 90:
                boost = 1.15
                dst[x, y] = (
                    min(255, int(r * boost)),
                    min(255, int(g * boost)),
                    min(255, int(b * boost)),
                    min(255, int(a * 0.95)),
                )
    bbox = out.getbbox()
    return out.crop(bbox) if bbox else out


def compose_ui_icon(logo: Image.Image, size: int) -> Image.Image:
    canvas = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    pad = int(size * UI_PAD_RATIO)
    target = size - 2 * pad
    fitted = logo.copy()
    fitted.thumbnail((target, target), Image.Resampling.LANCZOS)
    x = (size - fitted.width) // 2
    y = (size - fitted.height) // 2
    canvas.alpha_composite(fitted, (x, y))
    return canvas


def compose_ui_pair(src: Image.Image, mode: str) -> tuple[Image.Image, Image.Image]:
    stripped = strip_background(src, mode)
    shimmer_bits = extract_shimmer_layer(stripped)
    base = compose_ui_icon(stripped, ICON_SIZE)
    shimmer = compose_ui_icon(shimmer_bits, ICON_SIZE)
    return base, shimmer


def fit_launcher_icon(img: Image.Image, size: int) -> Image.Image:
    stripped = strip_background(img, "dark" if img is LOGO_DARK else "light")
    canvas = Image.new("RGBA", (size, size), BG_DARK + (255,))
    pad = int(size * 0.06)
    target = size - 2 * pad
    fitted = stripped.copy()
    fitted.thumbnail((target, target), Image.Resampling.LANCZOS)
    x = (size - fitted.width) // 2
    y = (size - fitted.height) // 2
    canvas.alpha_composite(fitted, (x, y))
    return canvas


def compose_adaptive_foreground(logo: Image.Image, size: int) -> Image.Image:
    canvas = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    target = int(size * 0.76)
    fitted = logo.copy()
    fitted.thumbnail((target, target), Image.Resampling.LANCZOS)
    x = (size - fitted.width) // 2
    y = (size - fitted.height) // 2
    canvas.alpha_composite(fitted, (x, y))
    return canvas


def to_monochrome(logo: Image.Image, size: int) -> Image.Image:
    base = compose_ui_icon(logo, size).convert("L")
    base = ImageOps.autocontrast(base)
    alpha = base.point(lambda p: 255 if p > 30 else 0)
    mono = Image.new("RGBA", (size, size), (0, 0, 0, 255))
    mono.putalpha(alpha)
    return mono


def save_png(path: Path, image: Image.Image) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    image.save(path, "PNG", optimize=True)


def save_webp(path: Path, image: Image.Image) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    image.save(path, "WEBP", quality=92, method=6)


def write_ico(path: Path, image: Image.Image) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    sizes = [256, 128, 64, 48, 32, 16]
    frames = [image.resize((s, s), Image.Resampling.LANCZOS) for s in sizes]
    frames[0].save(
        path,
        format="ICO",
        sizes=[(s, s) for s in sizes],
        append_images=frames[1:],
    )


def write_icns(path: Path, image: Image.Image) -> None:
    def png_chunk(chunk_type: bytes, data: bytes) -> bytes:
        return struct.pack(">I", len(data)) + chunk_type + data + struct.pack(
            ">I", zlib.crc32(chunk_type + data) & 0xFFFFFFFF
        )

    def to_png(im: Image.Image) -> bytes:
        rgba = im.convert("RGBA")
        w, h = rgba.size
        raw = b"".join(
            b"\x00" + rgba.tobytes("raw", "BGRA", 0, 1)[y * w * 4 : (y + 1) * w * 4]
            for y in range(h)
        )
        compressed = zlib.compress(raw, 9)
        ihdr = struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0)
        return (
            b"\x89PNG\r\n\x1a\n"
            + png_chunk(b"IHDR", ihdr)
            + png_chunk(b"IDAT", compressed)
            + png_chunk(b"IEND", b"")
        )

    entries: list[tuple[bytes, bytes]] = []
    for ostype, side in ((b"ic07", 128), (b"ic08", 256), (b"ic13", 32)):
        data = to_png(image.resize((side, side), Image.Resampling.LANCZOS))
        entries.append((ostype, data))
    body = b"".join(struct.pack(">4sI", ostype, len(data)) + data for ostype, data in entries)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(b"icns" + struct.pack(">I", len(body) + 8) + body)


def main() -> None:
    if not LOGO_LIGHT.exists() or not LOGO_DARK.exists():
        raise SystemExit(f"Need {LOGO_LIGHT} and {LOGO_DARK}")

    light_src = Image.open(LOGO_LIGHT)
    dark_src = Image.open(LOGO_DARK)

    icon_light, shimmer_light = compose_ui_pair(light_src, "light")
    icon_dark, shimmer_dark = compose_ui_pair(dark_src, "dark")
    icon_launcher = fit_launcher_icon(dark_src, ICON_SIZE)

    fg_dark = strip_background(dark_src, "dark")
    icon_mono = to_monochrome(fg_dark, ICON_SIZE)

    compose_res = ROOT / "core/presentation/src/commonMain/composeResources/drawable"
    assets = (
        ("app_icon.png", icon_dark),
        ("app_icon_dark.png", icon_dark),
        ("app_icon_dark_shimmer.png", shimmer_dark),
        ("app_icon_light.png", icon_light),
        ("app_icon_light_shimmer.png", shimmer_light),
    )
    for name, img in assets:
        save_png(compose_res / name, img)

    android_drawable = ROOT / "composeApp/src/androidMain/res/drawable"
    save_png(android_drawable / "app_icon.png", icon_dark)
    save_png(android_drawable / "app_icon_light.png", icon_light)
    save_png(android_drawable / "app_icon_mono.png", icon_mono)

    save_png(ROOT / "composeApp/src/jvmMain/resources/logo/app_icon.png", icon_launcher)
    save_png(ROOT / "media-resources/app_icon.png", icon_launcher)
    save_png(ROOT / "composeApp/src/androidMain/ic_launcher-playstore.png", icon_light)

    write_ico(ROOT / "composeApp/src/jvmMain/resources/logo/app_icon.ico", icon_launcher)
    write_icns(ROOT / "composeApp/src/jvmMain/resources/logo/app_icon.icns", icon_launcher)

    for folder, scale in ANDROID_DENSITIES.items():
        px = int(ANDROID_FOREGROUND_DP * scale)
        base = ROOT / f"composeApp/src/androidMain/res/{folder}"
        save_webp(base / "ic_launcher.webp", icon_launcher.resize((px, px), Image.Resampling.LANCZOS))
        save_webp(base / "ic_launcher_round.webp", icon_launcher.resize((px, px), Image.Resampling.LANCZOS))
        save_webp(
            base / "ic_launcher_foreground.webp",
            compose_adaptive_foreground(fg_dark, px),
        )

    print("OK: Logo_white.png + Logo_dark.png (transparent UI + shimmer layers)")


if __name__ == "__main__":
    main()
