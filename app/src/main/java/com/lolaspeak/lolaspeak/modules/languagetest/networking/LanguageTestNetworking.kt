package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult

class LanguageTestNetworking(
    private val apiService: NetworkApiService,
) : LanguageTestNetworkingInput {

    override suspend fun getGrammarTestData(): GrammarTestDataResponse? {
        return (try {
            apiService.getGrammarTestData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getLexicalTestData(): LexicalTestDataResponse? {
        return (try {
            apiService.getLexicalTestData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getVocabularyTestData(): VocabularyTestDataResponse? {
        return (try {
            apiService.getVocabularyTestData()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveVocabularyTestResult(vocabularyTestResult: VocabularyTestResult) {
        try {
            apiService.saveVocabularyTestResult(vocabularyTestResult)
        } catch (e: Exception) {
        }
    }

}
