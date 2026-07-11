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

    override suspend fun deleteCollection(packId: Int): OkResponse? {
        return (try {
            apiService.deleteCollection(packId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse? {
        return (try {
            apiService.deleteWordFromCollection(packId, wordId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteWordFromFavorites(wordId: Int): OkResponse? {
        return (try {
            apiService.deleteWordFromFavorites(wordId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getBuiltInWordsPack(packId: Int, sort: SortKind): WordsBuiltInPackResponse? {
        return (try {
            apiService.getBuiltInWordsPack(packId, sort.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getCompletedWords(sort: SortKind): WordsCompletedPackResponse? {
        return (try {
            apiService.getCompletedWords(sort.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getFavoriteWordsPack(sort: SortKind): WordsUserPackResponse? {
        return (try {
            apiService.getFavoriteWordsPack(sort.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getInProgressWords(sort: SortKind): WordsInProgressPackResponse? {
        return (try {
            apiService.getInProgressWords(sort.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getUserWordsPack(packId: Int, sort: SortKind): WordsUserPackResponse? {
        return (try {
            apiService.getUserWordsPack(packId, sort.value)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData): Any {
        return (try {
            apiService.sendUnspeakableItemFeedback(data)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
