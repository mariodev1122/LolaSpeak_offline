package com.lolaspeak.lolaspeak.services.remoteconfig.model

class UpdateStatus(
    minimalVersionStr: String,
    newestVersionStr: String,
) {
    val minimalVersion: Int = getAppVersionFromString(minimalVersionStr)
    val newestVersion: Int = getAppVersionFromString(newestVersionStr)

    companion object {
        @JvmField
        val INSTANCE = Companion

        fun getAppVersionFromString(version: String): Int {
            val parts = version.split(".")
            val major = parts.getOrNull(0)?.toIntOrNull() ?: 0
            val minor = parts.getOrNull(1)?.toIntOrNull() ?: 0
            val patch = parts.getOrNull(2)?.toIntOrNull() ?: 0
            return major * 10000 + minor * 100 + patch
        }
    }
}
