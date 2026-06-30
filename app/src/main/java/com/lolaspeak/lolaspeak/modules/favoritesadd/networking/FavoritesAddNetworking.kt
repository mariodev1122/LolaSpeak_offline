package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest

class FavoritesAddNetworking(
    private val apiService: NetworkApiService,
) : FavoritesAddNetworkingInput {

    override suspend fun addWordToCollection(i: Int, i2: Int): Any {
        return (try {
            apiService.addWordToCollection(i, AddWordToCollectionRequest(i2))
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun addWordToFavorites(i: Int): Any {
        return (try {
            apiService.addWordToFavorites(i)
        } catch (e: Exception) {
            null
        }) as Any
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

    override suspend fun sentenceToWords(str: String, num: Int, str2: String): Any {
        return (try {
            apiService.sentenceToWords(
                SentenceToWordsRequest(
                    englishLevel = str2,
                    phraseId = java.lang.Integer(num),
                    sentence = str,
                ),
            )
        } catch (e: Exception) {
            null
        }) as Any
    }
}
