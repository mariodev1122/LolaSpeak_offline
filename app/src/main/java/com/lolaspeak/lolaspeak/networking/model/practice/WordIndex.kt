package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WordIndex(
    var start: Int,
    var end: Int,
) : Parcelable {
    constructor(parcel: Parcel) : this(parcel.readInt(), parcel.readInt())

    fun contains(other: WordIndex): Boolean =
        start <= other.start && end >= other.end
}
