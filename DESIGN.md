---
version: alpha
name: Brotherhood GitHub Store (BGitHub Store)
description: Brotherhood / NOD industrial identity — dark metal, crimson energy, hvkeyn catalog.
colors:
  primary: "#0A0A0C"
  secondary: "#1A1A1E"
  tertiary: "#C41E1E"
  neutral: "#2A2A30"
  surface: "#121216"
  on-surface: "#F2F2F4"
  accent-glow: "#8B0000"
typography:
  headline-md:
    fontFamily: Inter
    fontSize: 24px
    fontWeight: 600
    lineHeight: 1.2
    letterSpacing: -0.01em
  body-md:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: 400
    lineHeight: 1.5
  label-caps:
    fontFamily: Inter
    fontSize: 12px
    fontWeight: 600
    lineHeight: 1
    letterSpacing: 0.08em
rounded:
  sm: 4px
  md: 8px
  lg: 12px
  hex: 0px
spacing:
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
components:
  chip-featured-primary:
    backgroundColor: "{colors.tertiary}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.md}"
    padding: 12px
  chip-featured-secondary:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.md}"
    padding: 12px
---

# Brotherhood GitHub Store (BGitHub Store)

## Overview

Visual identity for the hvkeyn-branded build: **industrial, tactical, high-contrast**. The hex emblem signals precision and network structure; crimson energy reads as power and focus without cartoon brightness. UI should feel like brushed gunmetal with a controlled red core glow — never flat corporate blue.

Target: developers installing their own GitHub releases. Tone is confident and utilitarian, not playful.

## Colors

- **Primary (#0A0A0C):** Deep void — app chrome, launcher background, window frame areas.
- **Secondary (#1A1A1E):** Brushed metal panels, cards on dark theme, borders.
- **Tertiary (#C41E1E):** NOD crimson — primary actions, featured chips, release badges, focus rings.
- **Accent glow (#8B0000):** Radial highlights behind hero/logo areas only; never full-bleed backgrounds.
- **On-surface (#F2F2F4):** Primary text on dark surfaces.

### Logo assets (source: `C:\Users\hex\Pictures\NOD`)

| File | Use |
|------|-----|
| `Logo_white.png` | Light theme UI (transparent) + shimmer layer |
| `Logo_dark.png` | Dark theme UI (transparent) + shimmer layer |

In-app: `BrotherhoodAppLogo` overlays a pulsing shimmer mask on circuit nodes. Launcher `.ico` uses `Logo_dark` on `#0A0A0C`.

Regenerate: `python scripts/generate_nod_brand_assets.py`

## Typography

Inter (system fallback: Segoe UI, Roboto). Headlines semi-bold; body regular 16px; metadata labels uppercase with letter-spacing when mimicking HUD readouts.

## Layout

8px base grid. Featured project chips sit below category filters with 8px horizontal gap. Logo safe zone in icons: **82%** of canvas; Android adaptive foreground **76%**.

## Elevation & Depth

Prefer **tonal layers + soft red ambient** over heavy drop shadows. Cards: `surface` on `primary` with 1px `secondary` border. Glow reserved for brand moments (splash, auth header, featured chip selected state).

## Shapes

**Hex-forward geometry** in brand assets; UI controls stay **4–8px** rounded (Material 3). Do not mix hex containers with pill buttons on the same row.

## Components

- **Featured primary chip:** `tertiary` fill, selected=true, label white.
- **Featured secondary chip:** `surface` fill, outline `secondary`, navigates to developer profile.
- **App icon:** NOD hex on generated metal background; no extra text in icon.

## Do's and Don'ts

- Do use tertiary only for one primary action per screen and the main featured chip.
- Do keep launcher/splash background aligned with `colors.primary`.
- Don't use GitHub-green or default Material blue as brand accents in this fork.
- Don't place the raw logo on pure white — always use the styled radial background.
- Do maintain WCAG AA contrast for body text on `surface` and `primary`.
