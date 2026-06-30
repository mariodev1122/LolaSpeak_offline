package com.lolaspeak.lolaspeak.services.downloader

import io.sentry.SentryReplayEvent
import kotlin.coroutines.Continuation

interface DownloaderServiceInput {

    fun cleanup(): Unit
    suspend fun downloadFile(str: String, str2: String): Any
    suspend fun downloadFiles(list: List<String>, z: Boolean, continuation: Continuation<List<String>?>): Any
}
