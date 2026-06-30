package com.lolaspeak.lolaspeak.services.grammar.model

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.extensions.getWordIndices
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

data class GrammarResult(
    val similarity: Float,
    @SerializedName("corrected_sentence")
    val correctedSentence: String,
    val inserts: List<Insert>,
    val deletions: List<Deletion>,
    val replaces: List<Replace>,
    @SerializedName("equals")
    val equals: List<Equal>,
    @SerializedName("recognized_sentence_list")
    val recognizedSentenceList: List<String>,
    @SerializedName("improved_sentence_list")
    val improvedSentenceList: List<String>,
    val nativeness: Nativeness?,
    @SerializedName("goal_completed")
    val goalCompleted: Boolean?,
) {
    val isCorrectGrammar: Boolean
        get() = inserts.isEmpty() && deletions.isEmpty() && replaces.isEmpty()

    fun getMistakeIndices(recognizedSentence: String): List<WordIndex> {
        val result = ArrayList<WordIndex>()
        val wordIndices = recognizedSentence.getWordIndices()
        val ranges = deletions.map { it.recognized } + replaces.map { it.recognized }
        for (range in ranges) {
            for (start in range.start until range.end) {
                if (start in wordIndices.indices) {
                    result.add(wordIndices[start])
                }
            }
        }
        return result
    }

    fun getImprovedIndices(): List<WordIndex> {
        val result = ArrayList<WordIndex>()
        val wordIndices = correctedSentence.getWordIndices()
        val ranges = inserts.map { it.improved } + replaces.map { it.improved }
        for (range in ranges) {
            for (start in range.start until range.end) {
                if (start in wordIndices.indices) {
                    result.add(wordIndices[start])
                }
            }
        }
        return result
    }

    data class Insert(
        @SerializedName("recognized_insert_position")
        val recognizedInsertPosition: Int,
        val improved: Range,
    )

    data class Deletion(
        val recognized: Range,
    )

    data class Replace(
        val recognized: Range,
        val improved: Range,
    )

    data class Equal(
        val recognized: Range,
        val improved: Range,
    )

    data class Range(
        val start: Int,
        val end: Int,
        val length: Int,
    )

    data class Nativeness(
        val level: String?,
        @SerializedName("native")
        val isNative: Boolean,
        @SerializedName("native_phrase")
        val nativePhrase: String?,
        @SerializedName("user_phrase")
        val userPhrase: String?,
    ) {
        val isCorrect: Boolean
            get() = isNative || nativePhrase.isNullOrEmpty()
    }
}
