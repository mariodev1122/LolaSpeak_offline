package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult

class LanguageTestNetworking(
    private val apiService: NetworkApiService,
) : LanguageTestNetworkingInput {

    override suspend fun getGrammarTestData(): Any {
        return (try {
            apiService.getGrammarTestData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getLexicalTestData(): Any {
        return (try {
            apiService.getLexicalTestData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getVocabularyTestData(): Any {
        return (try {
            apiService.getVocabularyTestData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveVocabularyTestResult(vocabularyTestResult: VocabularyTestResult): Any {
        return (try {
            apiService.saveVocabularyTestResult(vocabularyTestResult)
        } catch (e: Exception) {
            null
        }) as Any
    }

}
