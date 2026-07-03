package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse

class WordsListNetworking(
    private val apiService: NetworkApiService,
) : WordsListNetworkingInput {

    override suspend fun deleteCollection(i: Int): OkResponse? {
        return (try {
            apiService.deleteCollection(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteWordFromCollection(i: Int, i2: Int): OkResponse? {
        return (try {
            apiService.deleteWordFromCollection(i, i2)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteWordFromFavorites(i: Int): OkResponse? {
        return (try {
            apiService.deleteWordFromFavorites(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getBuiltInWordsPack(i: Int, sortKind: SortKind): WordsBuiltInPackResponse? {
        return (try {
            apiService.getBuiltInWordsPack(i, sortKind.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getCompletedWords(sortKind: SortKind): WordsCompletedPackResponse? {
        return (try {
            apiService.getCompletedWords(sortKind.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getFavoriteWordsPack(sortKind: SortKind): WordsUserPackResponse? {
        return (try {
            apiService.getFavoriteWordsPack(sortKind.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getInProgressWords(sortKind: SortKind): WordsInProgressPackResponse? {
        return (try {
            apiService.getInProgressWords(sortKind.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getUserWordsPack(i: Int, sortKind: SortKind): WordsUserPackResponse? {
        return (try {
            apiService.getUserWordsPack(i, sortKind.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData): Any {
        return (try {
            apiService.sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
