package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import kotlin.Unit
import kotlin.coroutines.Continuation

interface LanguageTestNetworkingInput {

    suspend fun getGrammarTestData(): GrammarTestDataResponse?
    suspend fun getLexicalTestData(): LexicalTestDataResponse?
    suspend fun getVocabularyTestData(): VocabularyTestDataResponse?
    suspend fun saveVocabularyTestResult(vocabularyTestResult: VocabularyTestResult)
}
