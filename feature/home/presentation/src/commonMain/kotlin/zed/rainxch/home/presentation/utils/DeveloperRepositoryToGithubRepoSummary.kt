package zed.rainxch.home.presentation.utils

import zed.rainxch.core.domain.model.GithubRepoSummary
import zed.rainxch.core.domain.model.GithubUser
import zed.rainxch.devprofile.domain.model.DeveloperRepository

internal fun DeveloperRepository.toGithubRepoSummary(
    ownerLogin: String,
    ownerAvatarUrl: String,
): GithubRepoSummary {
    val ownerName = fullName.substringBefore('/').ifEmpty { ownerLogin }
    return GithubRepoSummary(
        id = id,
        name = name,
        fullName = fullName,
        owner =
            GithubUser(
                id = 0L,
                login = ownerName,
                avatarUrl = ownerAvatarUrl,
                htmlUrl = "https://github.com/$ownerName",
            ),
        description = description,
        defaultBranch = "main",
        htmlUrl = htmlUrl,
        stargazersCount = stargazersCount,
        forksCount = forksCount,
        language = language,
        topics = null,
        releasesUrl = "https://api.github.com/repos/$fullName/releases",
        updatedAt = updatedAt,
        isFork = false,
    )
}
