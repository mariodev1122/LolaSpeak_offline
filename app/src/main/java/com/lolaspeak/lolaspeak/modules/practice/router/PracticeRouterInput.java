package com.lolaspeak.lolaspeak.modules.practice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;

/* loaded from: classes5.dex */
public interface PracticeRouterInput {
    void finishEpisode();

    void goToReward(ActivityResultLauncher<Intent> activityResultLauncher, int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7);

    void openFavoritesScreen(ActivityResultLauncher<Intent> activityResultLauncher, int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3);

    void openIssueReportModal(int i);

    void openWordsCollectionSelector(ActivityResultLauncher<Intent> activityResultLauncher);
}
