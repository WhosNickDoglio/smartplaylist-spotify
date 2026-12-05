// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT
package dev.whosnickdoglio.spot.rest.testing.auth

import assertk.assertThat
import assertk.assertions.isEqualTo
import com.slack.eithernet.ApiResult
import dev.whosnickdoglio.spot.rest.auth.TokenRequestResponse
import kotlinx.coroutines.test.runTest
import org.junit.Test

class FakeSpotifyAccountServiceTest {

    @Test
    fun `stubbed auth URL request returns stubbed data`() = runTest {
        val stub = "auth.com"
        val service = FakeSpotifyAccountService(authUrl = { _, _ -> stub })
        val response = service.getAuthUrl("state", "challenge")
        assertThat(response).isEqualTo(stub)
    }

    @Test
    fun `stubbed access token request returns stubbed data`() = runTest {
        val stub =
            ApiResult.success(
                TokenRequestResponse(
                    accessToken = "",
                    scope = "",
                    expiresIn = 1,
                    refreshToken = "",
                ),
            )
        val service = FakeSpotifyAccountService(accessToken = { _, _ -> stub })
        val response = service.requestAccessToken("", "")
        assertThat(response).isEqualTo(stub)
    }
}
