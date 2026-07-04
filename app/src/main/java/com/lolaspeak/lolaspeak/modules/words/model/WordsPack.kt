package com.lolaspeak.lolaspeak.modules.words.model

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack
import kotlin.random.Random

data class WordsPack(
    val cover: String,
    val emoji: String,
    val englishLevel: String,
    val id: Int,
    val isAvailable: Boolean,
    val title: String,
    val wordsCollectionKind: WordsCollectionKind,
    val wordsCompleted: Int,
    val wordsInProgress: Int,
    val wordsTotal: Int
) {
    constructor(
        model: WordsBuildInPack,
        isSubscribed: Boolean,
        wordsCollectionKind: WordsCollectionKind,
    ) : this(
        id = model.id,
        title = model.title,
        cover = model.cover.orEmpty(),
        emoji = "",
        wordsTotal = model.progress.total,
        wordsCompleted = model.progress.completed,
        wordsInProgress = model.progress.inProgress,
        isAvailable = model.availableForFree || isSubscribed,
        englishLevel = model.englishLevel?.takeIf { it.isNotEmpty() } ?: "A1",
        wordsCollectionKind = wordsCollectionKind,
    )

    constructor(model: WordsFavoritesPack) : this(
        id = Random.nextInt(Int.MIN_VALUE, 0),
        title = "",
        cover = "",
        emoji = "",
        wordsTotal = model.progress.total,
        wordsCompleted = model.progress.completed,
        wordsInProgress = model.progress.inProgress,
        isAvailable = true,
        englishLevel = "",
        wordsCollectionKind = WordsCollectionKind.FAVORITES,
    )

    constructor(model: WordsUserPack) : this(
        id = model.id,
        title = model.title,
        cover = "",
        emoji = model.emoji.orEmpty(),
        wordsTotal = model.progress?.total ?: 0,
        wordsCompleted = model.progress?.completed ?: 0,
        wordsInProgress = model.progress?.inProgress ?: 0,
        isAvailable = true,
        englishLevel = "",
        wordsCollectionKind = WordsCollectionKind.USER_PACKS,
    )
}
