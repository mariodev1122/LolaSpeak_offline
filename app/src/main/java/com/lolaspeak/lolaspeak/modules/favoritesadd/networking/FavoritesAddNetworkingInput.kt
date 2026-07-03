package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse

interface FavoritesAddNetworkingInput {

    suspend fun addWordToCollection(i: Int, i2: Int): OkResponse?
    suspend fun addWordToFavorites(i: Int): OkResponse?
    suspend fun deleteWordFromCollection(i: Int, i2: Int): OkResponse?
    suspend fun deleteWordFromFavorites(i: Int): OkResponse?
    suspend fun sentenceToWords(sentence: String, phraseId: Int?, engLevel: String?): SentenceToWordsResponse?
}
