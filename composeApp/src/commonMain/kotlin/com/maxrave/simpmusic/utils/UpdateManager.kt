package com.maxrave.simpmusic.utils

import com.maxrave.logger.Logger
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class GitHubReleaseResponse(
    @SerialName("tag_name")
    val tagName: String = "",
    @SerialName("html_url")
    val htmlUrl: String = "",
    @SerialName("name")
    val name: String? = null,
    @SerialName("body")
    val body: String? = null,
    @SerialName("published_at")
    val publishedAt: String? = null,
    @SerialName("draft")
    val draft: Boolean = false,
    @SerialName("prerelease")
    val prerelease: Boolean = false,
)

data class UpdateInfo(
    val tagName: String,
    val version: String,
    val htmlUrl: String,
    val body: String,
    val publishedAt: String?,
)

sealed interface UpdateCheckResult {
    data class UpdateAvailable(
        val release: UpdateInfo,
    ) : UpdateCheckResult

    data class UpToDate(
        val currentVersion: String,
        val latestTag: String?,
    ) : UpdateCheckResult

    data class Error(
        val message: String,
    ) : UpdateCheckResult
}

object UpdateManager {
    private const val TAG = "UpdateManager"
    const val LATEST_RELEASE_API_URL = "https://api.github.com/repos/jaybhayeom/zylo/releases/latest"

    private val json =
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }

    private val httpClient by lazy {
        HttpClient(CIO) {
            install(HttpTimeout) {
                connectTimeoutMillis = 10_000
                requestTimeoutMillis = 15_000
                socketTimeoutMillis = 15_000
            }
        }
    }

    private val _availableUpdate = MutableStateFlow<UpdateInfo?>(null)
    val availableUpdate: StateFlow<UpdateInfo?> = _availableUpdate.asStateFlow()

    private val _isChecking = MutableStateFlow(false)
    val isChecking: StateFlow<Boolean> = _isChecking.asStateFlow()

    fun dismissUpdate() {
        _availableUpdate.value = null
    }

    suspend fun checkForUpdates(currentVersion: String = VersionManager.getVersionName()): UpdateCheckResult {
        if (_isChecking.value) {
            val existing = _availableUpdate.value
            return if (existing != null) {
                UpdateCheckResult.UpdateAvailable(existing)
            } else {
                UpdateCheckResult.UpToDate(currentVersion, null)
            }
        }

        _isChecking.value = true
        return try {
            val release =
                withContext(Dispatchers.IO) {
                    val response =
                        httpClient.get(LATEST_RELEASE_API_URL) {
                            header(HttpHeaders.Accept, "application/vnd.github+json")
                            header(HttpHeaders.UserAgent, "Zylo-App")
                        }
                    if (!response.status.isSuccess()) {
                        throw IllegalStateException("GitHub API returned HTTP ${response.status.value}")
                    }
                    parseReleaseJson(response.bodyAsText())
                }

            val tagName = release.tagName.trim()
            val htmlUrl = release.htmlUrl.trim()
            if (release.draft || tagName.isBlank() || !htmlUrl.startsWith("https://")) {
                _availableUpdate.value = null
                return UpdateCheckResult.UpToDate(currentVersion, tagName.ifBlank { null })
            }

            if (isNewerVersion(currentVersion = currentVersion, remoteTag = tagName)) {
                val info =
                    UpdateInfo(
                        tagName = tagName,
                        version = normalizeVersion(tagName),
                        htmlUrl = htmlUrl,
                        body = release.body.orEmpty(),
                        publishedAt = release.publishedAt,
                    )
                _availableUpdate.value = info
                UpdateCheckResult.UpdateAvailable(info)
            } else {
                _availableUpdate.value = null
                UpdateCheckResult.UpToDate(currentVersion, tagName)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val message = e.message ?: "Failed to check for updates"
            Logger.w(TAG, "Update check failed: $message")
            UpdateCheckResult.Error(message)
        } finally {
            _isChecking.value = false
        }
    }

    internal fun parseReleaseJson(rawJson: String): GitHubReleaseResponse = json.decodeFromString<GitHubReleaseResponse>(rawJson)

    internal fun normalizeVersion(version: String): String =
        version
            .trim()
            .removePrefix("v")
            .removePrefix("V")
            .substringBefore('-')
            .trim()

    fun isNewerVersion(
        currentVersion: String,
        remoteTag: String,
    ): Boolean {
        val currentNormalized = normalizeVersion(currentVersion)
        val remoteNormalized = normalizeVersion(remoteTag)
        return currentNormalized.isNotBlank() &&
            remoteNormalized.isNotBlank() &&
            compareVersions(currentNormalized, remoteNormalized) < 0
    }
}
