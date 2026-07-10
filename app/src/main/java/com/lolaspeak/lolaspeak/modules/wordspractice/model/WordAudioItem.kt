package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption

data class WordAudioItem(
    val audio: String?,
    val text: String
) {
    constructor(option: WordsPracticeItemOption) : this(option.audio, option.word)
}
