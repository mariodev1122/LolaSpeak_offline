package com.lolaspeak.lolaspeak.modules.languagetest.presenter

import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.lang.ref.WeakReference

class LanguageTestPresenter(
    private val activity: WeakReference<LanguageTestActivityInput>,
) : LanguageTestPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentVocabularyPages(vocabularyPages: List<VocabularyTestPage>) {
        activity.get()?.displayVocabularyPages(vocabularyPages)
    }

    override fun presentVocabularyPage(index: Int) {
        activity.get()?.displayVocabularyPage(index)
    }

    override fun presentVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int) {
        activity.get()?.displayVocabularyTestResult(vocabSizeToday, vocabSizeNext)
    }

    override fun presentVocabularyTestResultHidden() {
        activity.get()?.displayVocabularyTestResultHidden()
    }

    override fun presentStartPracticeAfterResult(startPracticeAfter: Boolean) {
        activity.get()?.displayStartPracticeAfterResult(startPracticeAfter)
    }

    override fun presentTestCompletedActivityResult() {
        activity.get()?.displayTestCompletedActivityResult()
    }

    override fun presentPrepareScreen() {
        activity.get()?.displayPrepareScreen()
    }

    override fun presentGrammarPages(grammarPages: List<GrammarTestItem>) {
        activity.get()?.displayGrammarPages(grammarPages)
    }

    override fun presentGrammarTestInvitation() {
        activity.get()?.displayGrammarTestInvitation()
    }

    override fun presentGrammarTest() {
        activity.get()?.displayGrammarTest()
    }

    override fun presentGrammarTestHidden() {
        activity.get()?.displayGrammarTestHidden()
    }

    override fun presentGrammarTestResultHidden() {
        activity.get()?.displayGrammarTestResultHidden()
    }

    override fun presentGrammarPage(index: Int) {
        activity.get()?.displayGrammarPage(index)
    }

    override fun presentGrammarTestResult(levelToday: String, levelNext: String) {
        activity.get()?.displayGrammarTestResult(levelToday, levelNext)
    }

    override fun presentLexicalPages(lexicalPages: List<LexicalTestItem>) {
        activity.get()?.displayLexicalPages(lexicalPages)
    }

    override fun presentLexicalTestInvitation() {
        activity.get()?.displayLexicalTestInvitation()
    }

    override fun presentLexicalTest() {
        activity.get()?.displayLexicalTest()
    }

    override fun presentLexicalPage(index: Int) {
        activity.get()?.displayLexicalPage(index)
    }

    override fun presentStopLexicalTestTimer() {
        activity.get()?.displayStopLexicalTestTimer()
    }

    override fun presentLexicalTestResult(quality: Int, percentage: String, seconds: Int) {
        activity.get()?.displayLexicalTestResult(quality, percentage, seconds)
    }
}
