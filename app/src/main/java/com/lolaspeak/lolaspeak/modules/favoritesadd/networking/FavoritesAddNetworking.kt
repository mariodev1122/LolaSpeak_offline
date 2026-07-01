package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse

class FavoritesAddNetworking(
    private val apiService: NetworkApiService,
) : FavoritesAddNetworkingInput {

    override suspend fun addWordToCollection(i: Int, i2: Int): OkResponse? {
        return try {
            apiService.addWordToCollection(i, AddWordToCollectionRequest(i2))
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addWordToFavorites(i: Int): OkResponse? {
        return try {
            apiService.addWordToFavorites(i)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteWordFromCollection(i: Int, i2: Int): Any {
        return (try {
            apiService.deleteWordFromCollection(i, i2)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun deleteWordFromFavorites(i: Int): Any {
        return (try {
            apiService.deleteWordFromFavorites(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun sentenceToWords(sentence: String, phraseId: Int?, engLevel: String?): SentenceToWordsResponse? {
        try {
            return apiService.sentenceToWords(
                SentenceToWordsRequest(engLevel, phraseId, sentence))
        } catch (_: Exception) {}
        return null
    }
}
