package com.lolaspeak.lolaspeak.modules.practice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface PracticeRouterInput {
    fun finishEpisode()
    fun goToReward(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        episodeName: String,
        quality: Int,
        finished: Boolean,
        tipsPassed: Boolean,
        tipsCount: Int,
        tipsWithProgress: Int,
        courseId: String,
        pronunciationScore: Int,
        pronunciationPassed: Int,
        readAndSpeakOnly: Int,
    )
    fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        phraseId: String,
        phraseText: String,
        source: FavoritesWordsAddedSource,
        wordId: Int,
        wordText: String,
        collectionKind: WordsCollectionKind,
        collectionId: Int,
    )
    fun openIssueReportModal(episodeId: Int)
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
