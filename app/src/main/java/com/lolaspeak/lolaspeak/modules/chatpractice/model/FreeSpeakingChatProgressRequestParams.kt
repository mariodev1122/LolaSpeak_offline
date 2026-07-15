package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class FreeSpeakingChatProgressRequestParams(
    val audioPath: String,
    val chatId: Int,
    val grammarResult: GrammarResult?,
    val previewPath: String,
    val quality: Float,
    val recognizedString: String,
    val videoPath: String
)
