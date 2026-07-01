package com.lolaspeak.lolaspeak.networking

import java.io.ByteArrayOutputStream
import java.net.URL

object SimpleFileDownloader {
    @JvmStatic
    @Throws(Exception::class)
    fun getBytesFromUrl(url: String): ByteArray {
        URL(url).openStream().use { inputStream ->
            val outputStream = ByteArrayOutputStream()
            val buffer = ByteArray(1024)
            while (true) {
                val read = inputStream.read(buffer)
                if (read == -1) {
                    break
                }
                outputStream.write(buffer, 0, read)
            }
            return outputStream.toByteArray()
        }
    }
}
