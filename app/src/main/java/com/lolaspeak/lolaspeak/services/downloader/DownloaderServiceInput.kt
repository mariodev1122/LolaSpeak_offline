package com.lolaspeak.lolaspeak.services.downloader

interface DownloaderServiceInput {

    fun cleanup(): Unit
    suspend fun downloadFile(str: String, str2: String): Any
    suspend fun downloadFiles(list: List<String>, z: Boolean): List<String>?
}
