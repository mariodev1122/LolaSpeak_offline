package com.lolaspeak.lolaspeak.modules.practice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity;
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class PracticeRouter implements PracticeRouterInput {
    private final WeakReference<PracticeActivity> activity;

    public PracticeRouter(WeakReference<PracticeActivity> weakReference) {
        this.activity = weakReference;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
    public void finishEpisode() {
        this.activity.get().finish();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
    public void goToReward(ActivityResultLauncher<Intent> activityResultLauncher, int i, String str, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, int i6, int i7) {
        PracticeActivity practiceActivity = this.activity.get();
        if (practiceActivity == null) {
            return;
        }
        Intent intent = new Intent(practiceActivity, (Class<?>) RewardActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", i);
        intent.putExtra("EPISODE_NAME_EXTRA", str);
        intent.putExtra("QUALITY_EXTRA", i2);
        intent.putExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, z);
        intent.putExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", z2);
        intent.putExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, i4);
        intent.putExtra(RewardActivity.EPISODES_COUNT_EXTRA, i3);
        intent.putExtra(RewardActivity.COURSE_TITLE_EXTRA, str2);
        intent.putExtra("PRONUNCIATION_SCORE_EXTRA", i5);
        intent.putExtra(RewardActivity.SMOOTHNESS_EXTRA, i6);
        intent.putExtra(RewardActivity.INTONATION_EXTRA, i7);
        activityResultLauncher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
    public void openIssueReportModal(int i) {
        if (this.activity.get() == null) {
            return;
        }
        FeedbackFragment.INSTANCE.newInstance(FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.EPISODES, Integer.valueOf(i), null, null, null, null, null, null).show(this.activity.get().getSupportFragmentManager(), FeedbackFragment.TAG);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
    public void openFavoritesScreen(ActivityResultLauncher<Intent> activityResultLauncher, int i, String str, String str2, FavoritesWordsAddedSource favoritesWordsAddedSource, int i2, String str3, WordsCollectionKind wordsCollectionKind, int i3) {
        PracticeActivity practiceActivity = this.activity.get();
        if (practiceActivity == null) {
            return;
        }
        Intent intent = new Intent(practiceActivity, (Class<?>) FavoritesAddActivity.class);
        intent.putExtra("PHRASE_ID_EXTRA", i);
        intent.putExtra("PHRASE_TEXT_EXTRA", str);
        intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, str2);
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, favoritesWordsAddedSource);
        intent.putExtra("EPISODE_ID_EXTRA", i2);
        intent.putExtra(FavoritesAddActivity.COURSE_NAME_EXTRA, str3);
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", i3);
        activityResultLauncher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> activityResultLauncher) {
        PracticeActivity practiceActivity = this.activity.get();
        if (practiceActivity == null) {
            return;
        }
        Intent intent = new Intent(practiceActivity, (Class<?>) WordsCollectionListActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE);
        activityResultLauncher.launch(intent);
    }
}
