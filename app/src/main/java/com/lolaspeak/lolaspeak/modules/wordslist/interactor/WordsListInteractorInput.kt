package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListInteractorInput {

    fun close()
    fun initialize()
    fun requestAudioFinished()
    fun requestCollectionDataUpdate(newTitle: String, newEmoji: String)
    fun requestDeleteCollection()
    fun requestDeleteCollectionAlert()
    fun requestDeleteItem(position: Int)
    fun requestFeedback(packId: Int, words: List<Int>?)
    fun requestPlay(position: Int)
    fun requestRenameCollection()
    fun requestSort(sortKind: SortKind)
    fun requestSortModal()
    fun requestStop()
    fun requestWordsPractice()
    fun requestWordsUserPackMenuModal()
    fun sendFiveStarRateResult(result: Int)
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean)
    fun showFeedback()
    fun trackDailyWordsWidgetModalResult(result: Boolean)
    fun wordItemClicked(item: WordListItem)
    fun wordsTimerFinished()
}
