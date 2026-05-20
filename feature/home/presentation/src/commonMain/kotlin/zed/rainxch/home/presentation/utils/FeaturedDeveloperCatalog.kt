package zed.rainxch.home.presentation.utils

import zed.rainxch.devprofile.domain.model.DeveloperRepository
import zed.rainxch.home.domain.FeaturedRepository
import zed.rainxch.home.domain.model.HomeCategory
import zed.rainxch.home.domain.model.TopicCategory

internal object FeaturedDeveloperCatalog {
    fun sort(
        repos: List<DeveloperRepository>,
        category: HomeCategory,
        primary: FeaturedRepository?,
    ): List<DeveloperRepository> {
        val filtered =
            when (category) {
                HomeCategory.HOT_RELEASE -> repos.filter { it.hasReleases }
                HomeCategory.TRENDING,
                HomeCategory.MOST_POPULAR,
                -> repos
            }

        val sorted =
            when (category) {
                HomeCategory.TRENDING -> {
                    filtered.sortedByDescending { (it.pushedAt ?: it.updatedAt) }
                }

                HomeCategory.HOT_RELEASE -> {
                    filtered.sortedWith(
                        compareByDescending<DeveloperRepository> { it.hasInstallableAssets }
                            .thenByDescending { it.pushedAt ?: it.updatedAt },
                    )
                }

                HomeCategory.MOST_POPULAR -> {
                    filtered.sortedByDescending { it.stargazersCount }
                }
            }

        return pinPrimary(sorted, primary)
    }

    fun filterByTopics(
        repos: List<DeveloperRepository>,
        topics: Set<TopicCategory>,
    ): List<DeveloperRepository> {
        if (topics.isEmpty()) return repos
        return repos.filter { repo ->
            topics.any { topic ->
                topic.matchesRepo(
                    topics = null,
                    description = repo.description,
                    name = repo.name,
                )
            }
        }
    }

    private fun pinPrimary(
        repos: List<DeveloperRepository>,
        primary: FeaturedRepository?,
    ): List<DeveloperRepository> {
        if (primary == null) return repos
        val key = "${primary.owner}/${primary.name}"
        val pinned = repos.find { it.fullName.equals(key, ignoreCase = true) } ?: return repos
        return listOf(pinned) + repos.filterNot { it.id == pinned.id }
    }
}
