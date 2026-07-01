package com.lolaspeak.lolaspeak.services.downloader

interface DownloaderServiceInput {

    fun cleanup()
    suspend fun downloadFile(url: String, fileName: String?): String?
    suspend fun downloadFiles(urls: List<String>, parallel: Boolean): List<String?>
}
