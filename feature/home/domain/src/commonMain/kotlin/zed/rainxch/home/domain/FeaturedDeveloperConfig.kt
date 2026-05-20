package zed.rainxch.home.domain

data class FeaturedRepository(
    val owner: String,
    val name: String,
)

interface FeaturedDeveloperConfig {
    fun username(): String?

    fun primaryRepository(): FeaturedRepository?
}
