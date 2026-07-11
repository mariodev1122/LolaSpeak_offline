package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse

interface WordsCollectionDataNetworkingInput {

    suspend fun createWordsUserPack(request: WordsUserPackDataRequest): WordsUserPackDataResponse?
    suspend fun updateWordsUserPack(packId: Int, request: WordsUserPackDataRequest): WordsUserPackDataResponse?
}
