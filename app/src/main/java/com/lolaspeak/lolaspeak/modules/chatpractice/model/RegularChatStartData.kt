package com.lolaspeak.lolaspeak.modules.chatpractice.model


data class RegularChatStartData(
    val chatTitle: String,
    val isUserPhraseMap: List<Boolean>,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem,
    val partnerName: String,
    val started: Boolean,
    val totalPhrasesCount: Int
)
