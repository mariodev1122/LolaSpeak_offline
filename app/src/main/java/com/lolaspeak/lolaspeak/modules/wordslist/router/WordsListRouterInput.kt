package com.lolaspeak.lolaspeak.modules.wordslist.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface WordsListRouterInput {

    fun close()
    fun openDailyWordsWidgetModal()
    fun openFirstWordsFeedbackModal(packId: Int)
    fun openFiveStarRateModal()
    fun openPaywall()
    fun openRenameCollection(launcher: ActivityResultLauncher<Intent>, packId: Int, packTitle: String, packEmoji: String)
    fun openSortModal(sortOptions: List<SortKindItem>)
    fun openWinbackOffer()
    fun openWordInReviewHint()
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, wordsCollectionKind: WordsCollectionKind, selectedWords: List<Int>, packId: Int, difficulty: String, wordsCount: Int)
    fun openWordsUserPackMenuModal()
}
