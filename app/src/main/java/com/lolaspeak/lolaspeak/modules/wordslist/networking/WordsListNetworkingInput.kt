package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse

interface WordsListNetworkingInput {

    suspend fun deleteCollection(packId: Int): OkResponse?
    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse?
    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse?
    suspend fun getBuiltInWordsPack(packId: Int, sort: SortKind): WordsBuiltInPackResponse?
    suspend fun getCompletedWords(sort: SortKind): WordsCompletedPackResponse?
    suspend fun getFavoriteWordsPack(sort: SortKind): WordsUserPackResponse?
    suspend fun getInProgressWords(sort: SortKind): WordsInProgressPackResponse?
    suspend fun getUserWordsPack(packId: Int, sort: SortKind): WordsUserPackResponse?
    suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData): Any
}
