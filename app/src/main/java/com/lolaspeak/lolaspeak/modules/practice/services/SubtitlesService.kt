package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

class SubtitlesService(
    private val language: String,
    private val callback: Callback,
) {
    fun interface Callback {
        fun onVisibleSubtitlesUpdate(subtitles: Subtitles)
    }

    private var subtitlesEnabled = false
    private var translationSubtitlesEnabled = false
    private var practiceMode = PracticeMode.READ_SPEAK
    private var subtitles = Subtitles.empty()

    fun setSubtitles(subtitles: Subtitles) {
        if (subtitles == this.subtitles) return
        this.subtitles = subtitles
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun getVisibleSubtitles(): Subtitles {
        val translation = if (translationSubtitlesEnabled && language != UserLanguageHelper.ENG_LANG_CODE) {
            subtitles.translation
        } else {
            ""
        }
        return when (practiceMode) {
            PracticeMode.LISTEN_SPEAK -> Subtitles(
                original = subtitles.original,
                translation = translation,
                isInteractive = subtitles.isInteractive,
                audioTrack = subtitles.audioTrack,
                hiddenIndexes = subtitles.hiddenIndexes,
            )
            PracticeMode.HIDDEN_WORDS -> if (subtitles.isInteractive || subtitlesEnabled) {
                Subtitles(
                    original = subtitles.original,
                    translation = translation,
                    isInteractive = subtitles.isInteractive,
                    audioTrack = "",
                    hiddenIndexes = subtitles.hiddenIndexes,
                )
            } else {
                Subtitles(
                    original = "",
                    translation = translation,
                    isInteractive = subtitles.isInteractive,
                    audioTrack = "",
                    hiddenIndexes = subtitles.hiddenIndexes,
                )
            }
            PracticeMode.READ_SPEAK -> if (subtitles.isInteractive || subtitlesEnabled) {
                Subtitles(
                    original = subtitles.original,
                    translation = translation,
                    isInteractive = subtitles.isInteractive,
                    audioTrack = "",
                    hiddenIndexes = emptyList(),
                )
            } else {
                Subtitles(
                    original = "",
                    translation = translation,
                    isInteractive = subtitles.isInteractive,
                    audioTrack = "",
                    hiddenIndexes = emptyList(),
                )
            }
        }
    }

    fun setActorSubtitlesEnabledSetting(enabled: Boolean) {
        subtitlesEnabled = enabled
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun setTranslationSubtitlesEnabledSetting(enabled: Boolean) {
        translationSubtitlesEnabled = enabled
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun isSubtitlesEnabled(): Boolean = subtitlesEnabled

    fun isTranslationSubtitlesEnabled(): Boolean = translationSubtitlesEnabled

    fun setMode(practiceMode: PracticeMode) {
        this.practiceMode = practiceMode
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    data class Subtitles(
        val original: String = "",
        val translation: String = "",
        val isInteractive: Boolean = false,
        val audioTrack: String = "",
        val hiddenIndexes: List<WordIndex> = emptyList(),
    ) {
        companion object {
            fun empty(): Subtitles = Subtitles()
        }
    }
}
