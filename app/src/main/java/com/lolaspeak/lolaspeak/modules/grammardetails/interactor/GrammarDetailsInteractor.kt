package com.lolaspeak.lolaspeak.modules.grammardetails.interactor

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsServiceType
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem as ServiceGrammarDetailsItem
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrammarDetailsInteractor(
    private val presenter: GrammarDetailsPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val grammarDetailsService: GrammarDetailsServiceType,
    private val localStorage: LocalStorageInput,
    private val originalText: String,
    private val originalTextEnglish: String,
    private val recognizedText: String,
    private val targetText: String,
    private val mistakeIndices: List<WordIndex>,
    private val improvedIndices: List<WordIndex>,
    private val incorrectMeaning: Boolean,
    private val grammarTask: String?,
    private val assignmentText: String?,
    private val source: Source,
) : GrammarDetailsInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        launch(Dispatchers.IO) {
            val language = localStorage.currentLanguage
            val serviceItems: List<ServiceGrammarDetailsItem> =
                grammarDetailsService.getGrammarDetails(
                sentence = recognizedText,
                targetSentence = targetText,
                language = language,
                task = grammarTask,
                assignmentText = assignmentText,
            ) ?: emptyList()
            val grammarDetailsItems = serviceItems.map { GrammarDetailsItem(item = it) }
            val correctedTextToShow = buildCorrectedText(serviceItems, recognizedText)
            withContext(Dispatchers.Main) {
                presenter.presentGrammarDetails(
                    originalText,
                    recognizedText,
                    correctedTextToShow,
                    incorrectMeaning,
                    source,
                    mistakeIndices,
                    improvedIndices,
                    grammarDetailsItems,
                )
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val phrase = if (incorrectMeaning) originalTextEnglish else targetText
        presenter.presentFavoritesScreen(phrase, wordsCollectionKind, wordsUserPackId)
    }

    private fun buildCorrectedText(items: List<ServiceGrammarDetailsItem>, baseText: String): String {
        var result = baseText
        for (item in items) {
            for (correction in item.corrections) {
                result = result.replace(correction.wrong, correction.correct)
            }
        }
        return result
    }
}
