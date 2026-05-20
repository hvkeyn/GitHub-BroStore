package zed.rainxch.core.domain.model

enum class AppTheme {
    BROTHERHOOD,
    ;

    companion object {
        fun fromName(name: String?): AppTheme = BROTHERHOOD
    }
}
