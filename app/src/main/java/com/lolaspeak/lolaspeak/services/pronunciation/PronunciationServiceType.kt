package com.lolaspeak.lolaspeak.services.pronunciation

import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.practice.merged
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import kotlin.text.Typography

interface PronunciationServiceType {

    fun setServerUrl(url: String)

    fun recognize(filepath: String, target: String)

    fun cancel()

    fun setListener(listener: PronunciationListener)

    fun setIsBeginnerModel(value: Boolean)

    interface PronunciationListener {
        fun pronunciationOnError(exception: Exception) {}

        fun pronunciationOnRecognized(response: PronunciationResponse, filePath: String) {}
    }

    companion object {
        const val SERVICE_PATH = "http://157.245.24.198:81"
        const val SERVICE_USER_NAME = "ipa-recognizer-user"
        const val SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p\$\$swd"
        const val OUTPUT_FILE_NAME = "pronunciation.wav"

        private val SKIP_SYMBOLS = listOf('.', '\u02C8', '\u02CC', Typography.middleDot)

        @JvmOverloads
        fun processRecognitionResult(
            transcription: String,
            sensitivity: Int,
            results: List<Float>,
            targetSymbols: List<String> = emptyList(),
        ): ProcessedPronunciationResult {
            val zeroScoreIndices = ArrayList<WordIndex>()
            val correctScoreIndices = ArrayList<WordIndex>()
            val partialScoreIndices = ArrayList<WordIndex>()

            val charIndices = ArrayList<Pair<Char, WordIndex>>()
            var charIndex = 0
            for (char in transcription) {
                val nextIndex = charIndex + 1
                if (char !in SKIP_SYMBOLS) {
                    charIndices.add(char to WordIndex(charIndex, nextIndex))
                }
                charIndex = nextIndex
            }

            var resultIndex = 0
            for ((char, wordIndex) in charIndices) {
                val nextResultIndex = resultIndex + 1
                if (char != ' ') {
                    val scorePercent = (results.getOrNull(resultIndex) ?: 0f) * 100f
                    when {
                        scorePercent == 0f -> zeroScoreIndices.add(wordIndex)
                        scorePercent < sensitivity -> partialScoreIndices.add(wordIndex)
                        else -> correctScoreIndices.add(wordIndex)
                    }
                }
                resultIndex = nextResultIndex
            }

            val mergedZeroScore = zeroScoreIndices.merged.toMutableList()
            val mergedPartial = partialScoreIndices.merged.toMutableList()
            val mergedCorrect = correctScoreIndices.merged.toMutableList()

            val targetMatches = targetSymbols.flatMap { pattern ->
                Regex(pattern).findAll(transcription).map { match ->
                    WordIndex(match.range.first, match.range.last + 1)
                }
            }

            if (targetSymbols.isEmpty() || targetMatches.isEmpty()) {
                var correctLength = 0
                for (wordIndex in mergedCorrect) {
                    correctLength += wordIndex.end - wordIndex.start
                }
                var partialLength = 0
                for (wordIndex in mergedPartial) {
                    partialLength += wordIndex.end - wordIndex.start
                }
                val nonSpaceChars = charIndices.count { it.first != ' ' }
                val score = ((correctLength + partialLength * 0.5f) / nonSpaceChars) * 100f
                return ProcessedPronunciationResult(
                    transcription = transcription,
                    incorrectIndices = mergedZeroScore,
                    correctIndices = mergedPartial,
                    errorIndices = mergedCorrect,
                    score = if (score.isNaN()) 0f else score,
                )
            }

            val filteredZeroScore = ArrayList<WordIndex>()
            val filteredPartial = ArrayList<WordIndex>()
            val filteredCorrect = ArrayList<WordIndex>()

            for (targetIndex in targetMatches) {
                for (wordIndex in mergedZeroScore) {
                    if (wordIndex.contains(targetIndex)) {
                        filteredZeroScore.add(targetIndex)
                    }
                }
                for (wordIndex in mergedPartial) {
                    if (wordIndex.contains(targetIndex)) {
                        filteredPartial.add(targetIndex)
                    }
                }
                for (wordIndex in mergedCorrect) {
                    if (wordIndex.contains(targetIndex)) {
                        filteredCorrect.add(targetIndex)
                    }
                }
            }

            var partialLength = 0
            for (wordIndex in filteredPartial) {
                partialLength += wordIndex.end - wordIndex.start
            }
            var correctLength = 0
            for (wordIndex in filteredCorrect) {
                correctLength += wordIndex.end - wordIndex.start
            }
            val weightedScore = correctLength + partialLength * 0.5f
            var totalTargetLength = 0
            for (wordIndex in targetMatches) {
                totalTargetLength += wordIndex.end - wordIndex.start
            }
            val score = (weightedScore / totalTargetLength) * 100f
            return ProcessedPronunciationResult(
                transcription = transcription,
                incorrectIndices = filteredZeroScore,
                correctIndices = filteredPartial,
                errorIndices = filteredCorrect,
                score = if (score.isNaN()) 0f else score,
            )
        }
    }
}
