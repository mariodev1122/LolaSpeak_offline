package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService

class FreeSpeakingCategoryNetworking(
    private val apiService: NetworkApiService,
) : FreeSpeakingCategoryNetworkingInput {

    override suspend fun getFreeSpeakingTopics(categoryId: Int): Any {
        return (try {
            apiService.getFreeSpeakingCategoryTopics(categoryId)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getGeneratedAiChatList(): Any {
        return (try {
            apiService.getGeneratedAiChatList()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
