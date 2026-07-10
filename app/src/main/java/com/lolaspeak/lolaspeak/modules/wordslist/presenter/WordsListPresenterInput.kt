package com.lolaspeak.lolaspeak.modules.wordslist.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListPresenterInput {

    fun close()
    fun presentDailyWordsWidgetModal()
    fun presentDeleteCollectionAlert(packTitle: String)
    fun presentFirstWordsFeedbackModal(packId: Int)
    fun presentFiveStarRateModal()
    fun presentItemUpdate(items: List<WordListItem>)
    fun presentLoaderState(visible: Boolean)
    fun presentPaywall()
    fun presentPlay(text: String)
    fun presentRenameCollection(packId: Int, packTitle: String, packEmoji: String)
    fun presentSortModal(sortOptions: List<SortKindItem>)
    fun presentStop()
    fun presentWinbackOffer()
    fun presentWordInReviewHint()
    fun presentWordItems(wordsCollectionKind: WordsCollectionKind, packTitle: String, packIcon: String, packEmoji: String, items: List<WordListItem>, practiceAvailable: Boolean, expiresInMillis: Long, hasWordsAvailableForPractice: Boolean)
    fun presentWordsListReviewButtonTooltip()
    fun presentWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Int>, packId: Int, difficulty: String, wordsCount: Int)
    fun presentWordsUserPackMenuModal()
}
