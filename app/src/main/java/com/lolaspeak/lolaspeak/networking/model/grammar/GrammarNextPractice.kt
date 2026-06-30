package com.lolaspeak.lolaspeak.networking.model.grammar

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class GrammarNextPractice(
    @SerializedName("cefr_level")
    val cefrLevel: GrammarCefrLevel,
    val id: Int,
    val locked: Boolean,
    @SerializedName("program_id")
    val programId: Int,
    val started: Boolean,
    val state: GrammarExerciseState,
    val type: GrammarExerciseType
) : Parcelable
