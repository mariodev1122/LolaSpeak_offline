package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestAudioFinished(): Unit
    fun requestCollectionDataUpdate(newTitle: String, newEmoji: String): Unit
    fun requestDeleteCollection(): Unit
    fun requestDeleteCollectionAlert(): Unit
    fun requestDeleteItem(position: Int): Unit
    fun requestFeedback(packId: java.lang.Integer?, words: List<java.lang.Integer>): Unit
    fun requestPlay(position: Int): Unit
    fun requestRenameCollection(): Unit
    fun requestSort(sortKind: SortKind): Unit
    fun requestSortModal(): Unit
    fun requestStop(): Unit
    fun requestWordsPractice(): Unit
    fun requestWordsUserPackMenuModal(): Unit
    fun sendFiveStarRateResult(result: Int): Unit
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean): Unit
    fun showFeedback(): Unit
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit
    fun wordItemClicked(item: WordListItem): Unit
    fun wordsTimerFinished(): Unit
}
