package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import kotlin.Unit
import kotlin.coroutines.Continuation

interface WordsListNetworkingInput {

    suspend fun deleteCollection(i: Int): OkResponse?
    suspend fun deleteWordFromCollection(i: Int, i2: Int): OkResponse?
    suspend fun deleteWordFromFavorites(i: Int): OkResponse?
    suspend fun getBuiltInWordsPack(i: Int, sortKind: SortKind): WordsBuiltInPackResponse?
    suspend fun getCompletedWords(sortKind: SortKind): WordsCompletedPackResponse?
    suspend fun getFavoriteWordsPack(sortKind: SortKind): WordsUserPackResponse?
    suspend fun getInProgressWords(sortKind: SortKind): WordsInProgressPackResponse?
    suspend fun getUserWordsPack(i: Int, sortKind: SortKind): WordsUserPackResponse?
    suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData): Any
}
