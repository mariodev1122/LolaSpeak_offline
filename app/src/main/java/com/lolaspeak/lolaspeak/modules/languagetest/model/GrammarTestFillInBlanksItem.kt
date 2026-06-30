package com.lolaspeak.lolaspeak.modules.languagetest.model

data class GrammarTestFillInBlanksItem(
    val id: Int,
    val text: String,
    val isBlank: Boolean = false,
    val options: List<String> = emptyList(),
    val state: State = State.NORMAL,
) {
    enum class State {
        NORMAL,
        ANSWERED
    }
}
