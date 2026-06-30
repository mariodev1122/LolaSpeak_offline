package com.lolaspeak.lolaspeak.modules.readingchats.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class ReadingChatsNetworking(
    private val apiService: NetworkApiService,
) : ReadingChatsNetworkingInput {

    override suspend fun getReadingChats(): Any {
        return (try {
            apiService.getReadingChats()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
