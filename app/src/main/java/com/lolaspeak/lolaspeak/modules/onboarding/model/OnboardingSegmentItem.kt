package com.lolaspeak.lolaspeak.modules.onboarding.model

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.regex.Pattern

class OnboardingSegmentItem {
    var endTime: String? = null
    var hiddenWords: String? = null
    var id: String? = null
    var listenAndSpeak: String? = null
    var recognition: Boolean = false
    var startTime: String? = null
    var subtitleAudio: String? = null
    var subtitlesSource: String? = null
    var subtitlesTarget: String? = null
    var wizardID: String? = null
    var startMilliseconds: Int = 0
    var endMilliseconds: Int = 0

    constructor(segment: OnboardingSegment) {
        id = segment.id
        startTime = segment.startTime
        endTime = segment.endTime
        recognition = segment.recognition
        subtitlesSource = segment.subtitlesSource
        subtitlesTarget = segment.subtitlesTarget
        wizardID = segment.wizardID
        listenAndSpeak = segment.listenAndSpeak ?: ""
        hiddenWords = segment.hiddenWords ?: ""
        subtitleAudio = segment.subtitleAudio ?: ""
        startMilliseconds = parseTimeToMilliseconds(startTime, "Start time")
        endMilliseconds = parseTimeToMilliseconds(endTime, "End time")
    }

    fun getHiddenWordsIndexes(practiceMode: PracticeMode): List<WordIndex> {
        val hiddenWordList = if (practiceMode == PracticeMode.LISTEN_SPEAK) {
            listenAndSpeak!!.lowercase().replace('’', '\'').split(",")
        } else {
            hiddenWords!!.lowercase().replace('’', '\'').split(",")
        }
        val sourceWords = subtitlesSource!!.lowercase().replace('’', '\'').split(" ")
        val result = ArrayList<WordIndex>()
        for (word in hiddenWordList) {
            val trimmed = word.trim()
            val pattern = Pattern.compile("(\\W|^)($trimmed)(\\W|$)")
            var offset = 0
            for (i in sourceWords.indices) {
                if (pattern.matcher(sourceWords[i]).matches()) {
                    val endIndex = offset + sourceWords[i].length
                    if (subtitlesSource!!.length > endIndex) {
                        result.add(WordIndex(offset, endIndex + 1))
                    } else if (subtitlesSource!!.length == endIndex) {
                        result.add(WordIndex(offset, endIndex))
                    }
                }
                offset += if (i == 0) sourceWords[i].length else sourceWords[i].length + 1
            }
        }
        return result
    }

    companion object {
        fun createList(segments: List<OnboardingSegment>?): List<OnboardingSegmentItem> {
            if (segments == null) return ArrayList()
            return segments.map { OnboardingSegmentItem(it) }
        }

        private fun parseTimeToMilliseconds(time: String?, label: String): Int {
            if (time.isNullOrEmpty()) {
                throw IllegalArgumentException("$label must not be null.")
            }
            val parts = time.split(":")
            if (parts.size != 3) {
                throw IllegalArgumentException("Illegal format on ${label.lowercase()}.")
            }
            var fractionParts = parts[2].split(",")
            if (fractionParts.size != 2) {
                fractionParts = parts[2].split(".")
            }
            if (fractionParts.size != 2) {
                throw IllegalArgumentException("Illegal format on ${label.lowercase()}.")
            }
            return parts[0].toInt() * 3600000 +
                parts[1].toInt() * 60000 +
                fractionParts[0].toInt() * 1000 +
                fractionParts[1].toInt()
        }
    }
}
