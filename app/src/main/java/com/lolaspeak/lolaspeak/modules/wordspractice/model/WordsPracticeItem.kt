package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData

data class WordsPracticeItem(
    val id: Int,
    val kind: WordsPracticeItemKind,
    val data: WordsPracticeItemData,
    val translationsEnabled: Boolean,
) {
    fun getContentString(recognizedText: String): String = when (kind) {
        WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE,
        WordsPracticeItemKind.LISTEN_SINGLE_CHOICE,
        -> "options: ${data.options.joinToString(", ") { it.word }}"

        WordsPracticeItemKind.FILL_IN_BLANKS ->
            "sentence: ${data.sentence}, options: ${data.options.joinToString(", ") { it.word }}"

        WordsPracticeItemKind.LISTEN_PUZZLE ->
            "correct: ${data.sentence}, options: ${data.options.joinToString(", ") { it.word }}"

        WordsPracticeItemKind.TRANSLATE_PUZZLE ->
            "exercise: ${data.translation}, correct: ${data.sentence}, options: ${data.options.joinToString(", ") { it.word }}"

        WordsPracticeItemKind.TRANSLATE_PAIRS,
        WordsPracticeItemKind.LISTEN_PAIRS,
        -> {
            val options = data.options.joinToString(", ") { it.word }
            val translations = data.options.joinToString(", ") { it.translation.orEmpty() }
            "options: $options, translations: $translations"
        }

        WordsPracticeItemKind.READ_SPEAK ->
            "text: ${data.sentence}, translation: ${data.translation}, recognized: $recognizedText"

        WordsPracticeItemKind.TRANSLATE_SPEAK ->
            "text: ${data.word}, translation: ${data.translation}, recognized: $recognizedText"
    }
}
