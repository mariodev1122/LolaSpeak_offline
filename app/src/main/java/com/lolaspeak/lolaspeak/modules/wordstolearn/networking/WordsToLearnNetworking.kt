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

    override suspend fun getAiWordsToLearn(i: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getAiWordsList(i)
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

    override suspend fun getJourneyWordsToLearn(i: Int): WordsToLearnDataResponse? {
        return (try {
            apiService.getJourneyWordsToLearn(i)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getWordsToLearn(z: Boolean, newOldTestVariant: NewOldTestVariant): WordsToLearnDataResponse? {
        return (try {
            apiService.getWordsToLearn(if (z) 1 else 0, newOldTestVariant.toString())
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveJourneyWordsState(i: Int, request: JourneyWordsProgressRequest): OkResponse? {
        return (try {
            apiService.saveJourneyWordsState(i, request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveSelectedWords(list: List<WordSelectionAnswer>, z: Boolean) {
        try {
            apiService.saveSelectedWords(SelectWordsRequest(prepareBatch = z, words = list))
        } catch (_: Exception) {
        }
    }
}
