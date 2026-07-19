package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PronunciationResult(
    val word: String,
    val probs: List<PronunciationProb>
) : Parcelable
