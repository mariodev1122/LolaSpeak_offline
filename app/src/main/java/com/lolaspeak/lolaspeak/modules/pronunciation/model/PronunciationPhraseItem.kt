package com.lolaspeak.lolaspeak.modules.pronunciation.model

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult

data class PronunciationPhraseItem(
    val model: PronunciationPhrase,
    var processedResult: ProcessedPronunciationResult? = null,
)
