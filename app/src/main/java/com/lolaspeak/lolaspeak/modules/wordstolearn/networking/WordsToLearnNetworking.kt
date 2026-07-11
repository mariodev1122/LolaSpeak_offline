package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant

class WordsToLearnNetworking(
    private val apiService: NetworkApiService,
) : WordsToLearnNetworkingInput {

    override suspend fun getAiWordsToLearn(packId: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getAiWordsList(packId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse? {
        return (try {
            apiService.getDailyWordsWidgetData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getJourneyWordsToLearn(itemId)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getWordsToLearn(fromWidget: Boolean, state: NewOldTestVariant): WordsToLearnDataResponse? {
        return (try {
            apiService.getWordsToLearn(if (fromWidget) 1 else 0, state.toString())
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(itemId, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveSelectedWords(words: List<WordSelectionAnswer>, batch: Boolean) {
        try {
            apiService.saveSelectedWords(SelectWordsRequest(prepareBatch = batch, words = words))
        } catch (_: Exception) {
        }
    }
}
