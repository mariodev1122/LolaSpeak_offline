package com.lolaspeak.lolaspeak.services.remoteconfig.model


data class PronunciationModelSettings(
    val downloadUrl: String = "",
    val key: String = "",
    val version: Int = 0
) {
    constructor() : this(version = 0, key = "", downloadUrl = "")
}
