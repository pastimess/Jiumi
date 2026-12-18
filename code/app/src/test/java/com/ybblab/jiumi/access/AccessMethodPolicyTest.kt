// SPDX-FileCopyrightText: 2026 ybblab
// SPDX-License-Identifier: Apache-2.0

package com.ybblab.jiumi.access

import org.junit.Assert.assertEquals
import org.junit.Test

class AccessMethodPolicyTest {
    @Test
    fun android10DefaultsToNetwork() {
        assertEquals(AccessMethod.NETWORK, AccessMethodPolicy.default(29, null))
    }

    @Test
    fun android11AndLaterDefaultsToWireless() {
        assertEquals(AccessMethod.WIRELESS, AccessMethodPolicy.default(30, null))
        assertEquals(AccessMethod.WIRELESS, AccessMethodPolicy.default(35, null))
    }

    @Test
    fun android10MigratesSavedWirelessPreferenceToNetwork() {
        assertEquals(AccessMethod.NETWORK, AccessMethodPolicy.default(29, "WIRELESS"))
    }

    @Test
    fun supportedSavedMethodIsPreserved() {
        assertEquals(AccessMethod.ROOT, AccessMethodPolicy.default(29, "ROOT"))
        assertEquals(AccessMethod.NETWORK, AccessMethodPolicy.default(30, "NETWORK"))
    }

    @Test
    fun android10NeverOffersWirelessPairing() {
        assertEquals(
            listOf(AccessMethod.NETWORK, AccessMethod.SHIZUKU, AccessMethod.ROOT),
            AccessMethodPolicy.supportedMethods(29)
        )
    }

    @Test
    fun android11AndLaterKeepAllAccessMethods() {
        assertEquals(AccessMethod.entries, AccessMethodPolicy.supportedMethods(30))
    }

    @Test
    fun selectingWirelessOnAndroid10FallsBackToNetwork() {
        assertEquals(AccessMethod.NETWORK, AccessMethodPolicy.sanitize(29, AccessMethod.WIRELESS))
        assertEquals(AccessMethod.WIRELESS, AccessMethodPolicy.sanitize(30, AccessMethod.WIRELESS))
    }
}
