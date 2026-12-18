// SPDX-FileCopyrightText: 2026 ybblab
// SPDX-License-Identifier: Apache-2.0

package com.ybblab.jiumi.access

/**
 * Keeps access-method availability consistent between saved preferences, setup and settings.
 * Wireless debugging pairing is available from Android 11 (API 30).
 */
internal object AccessMethodPolicy {
    fun default(sdkInt: Int, savedName: String?): AccessMethod {
        val saved = AccessMethod.entries.firstOrNull { it.name == savedName }
        val selected = saved ?: if (sdkInt >= 30) AccessMethod.WIRELESS else AccessMethod.NETWORK
        return sanitize(sdkInt, selected)
    }

    fun sanitize(sdkInt: Int, requested: AccessMethod): AccessMethod =
        if (sdkInt < 30 && requested == AccessMethod.WIRELESS) AccessMethod.NETWORK else requested

    fun supportedMethods(sdkInt: Int): List<AccessMethod> =
        AccessMethod.entries.filter { sdkInt >= 30 || it != AccessMethod.WIRELESS }
}
