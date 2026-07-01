package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import kotlin.random.Random

class ShuffleRandomizer {
    private val modes = listOf(
        PracticeMode.READ_SPEAK,
        PracticeMode.HIDDEN_WORDS,
        PracticeMode.LISTEN_SPEAK,
    )
    private val remaining = modes.toMutableList()

    fun next(): PracticeMode {
        if (remaining.isEmpty()) {
            remaining.addAll(modes)
        }
        val index = Random.nextInt(remaining.size)
        return remaining.removeAt(index)
    }
}
