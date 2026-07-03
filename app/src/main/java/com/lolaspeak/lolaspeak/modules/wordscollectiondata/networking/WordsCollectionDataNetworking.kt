package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse

class WordsCollectionDataNetworking(
    private val apiService: NetworkApiService,
) : WordsCollectionDataNetworkingInput {

    override suspend fun createWordsUserPack(wordsUserPackDataRequest: WordsUserPackDataRequest): WordsUserPackDataResponse? {
        return (try {
            apiService.createWordsUserPack(wordsUserPackDataRequest)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun updateWordsUserPack(i: Int, wordsUserPackDataRequest: WordsUserPackDataRequest): WordsUserPackDataResponse? {
        return (try {
            apiService.updateWordsUserPack(i, wordsUserPackDataRequest)
        } catch (e: Exception) {
            null
        })
    }

}
