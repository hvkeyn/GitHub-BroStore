package zed.rainxch.home.data

import zed.rainxch.feature.home.data.BuildKonfig
import zed.rainxch.home.domain.FeaturedDeveloperConfig
import zed.rainxch.home.domain.FeaturedRepository

class FeaturedDeveloperConfigImpl : FeaturedDeveloperConfig {
    override fun username(): String? {
        val configured =
            BuildKonfig.FEATURED_DEVELOPER_USERNAME
                .trim()
                .takeIf { it.isNotEmpty() }
        return configured ?: DEFAULT_USERNAME
    }

    override fun primaryRepository(): FeaturedRepository? {
        val owner = BuildKonfig.FEATURED_REPOSITORY_OWNER.trim()
        val name = BuildKonfig.FEATURED_REPOSITORY_NAME.trim()
        if (owner.isEmpty() || name.isEmpty()) return null
        return FeaturedRepository(owner = owner, name = name)
    }

    private companion object {
        const val DEFAULT_USERNAME = "hvkeyn"
    }
}
