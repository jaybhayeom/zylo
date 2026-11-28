package com.maxrave.simpmusic.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UpdateManagerTest {
    @Test
    fun parseReleaseJsonExtractsTagNameAndHtmlUrl() {
        val payload =
            """
            {
              "url": "https://api.github.com/repos/jaybhayeom/zylo/releases/123",
              "html_url": "https://github.com/jaybhayeom/zylo/releases/tag/v1.0.1",
              "tag_name": "v1.0.1",
              "name": "Zylo v1.0.1",
              "draft": false,
              "prerelease": false,
              "published_at": "2026-11-28T12:00:00Z",
              "body": "## Changes\n- Initial release",
              "unknown_field": 42
            }
            """.trimIndent()

        val parsed = UpdateManager.parseReleaseJson(payload)

        assertEquals("v1.0.1", parsed.tagName)
        assertEquals("https://github.com/jaybhayeom/zylo/releases/tag/v1.0.1", parsed.htmlUrl)
        assertEquals("2026-11-28T12:00:00Z", parsed.publishedAt)
        assertEquals("## Changes\n- Initial release", parsed.body)
        assertFalse(parsed.draft)
    }

    @Test
    fun isNewerVersionDetectsNewerRemoteTags() {
        assertTrue(UpdateManager.isNewerVersion("1.0.0", "v1.0.1"))
        assertTrue(UpdateManager.isNewerVersion("2.7.0", "v2.7.1"))
        assertTrue(UpdateManager.isNewerVersion("2.7.0-dev", "v2.7.1"))
        assertTrue(UpdateManager.isNewerVersion("2.9.0", "v2.10.0"))
        assertTrue(UpdateManager.isNewerVersion("2.7.0", "V3.0.0"))
    }

    @Test
    fun isNewerVersionRejectsSameOlderOrBlankVersions() {
        assertFalse(UpdateManager.isNewerVersion("1.0.1", "v1.0.1"))
        assertFalse(UpdateManager.isNewerVersion("2.7.0-dev", "v2.7.0"))
        assertFalse(UpdateManager.isNewerVersion("2.7.0", "v1.0.1"))
        assertFalse(UpdateManager.isNewerVersion("", "v1.0.1"))
        assertFalse(UpdateManager.isNewerVersion("1.0.0", ""))
    }
}
