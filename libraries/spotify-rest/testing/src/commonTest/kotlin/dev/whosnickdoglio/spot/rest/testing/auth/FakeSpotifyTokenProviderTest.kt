// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT
package dev.whosnickdoglio.spot.rest.testing.auth

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import dev.whosnickdoglio.spot.rest.auth.Tokens
import kotlinx.coroutines.test.runTest
import org.junit.Test

class FakeSpotifyTokenProviderTest {

    @Test
    fun `empty token provider returns null`() = runTest {
        val provider = FakeSpotifyTokenProvider()
        assertThat(provider.getTokens()).isNull()
    }

    @Test
    fun `token provider returns previously set tokens`() = runTest {
        val provider = FakeSpotifyTokenProvider()
        val tokens = Tokens("access", "scope", 0, "refresh")
        provider.putTokens(tokens)
        assertThat(provider.getTokens()).isEqualTo(tokens)
    }
}
