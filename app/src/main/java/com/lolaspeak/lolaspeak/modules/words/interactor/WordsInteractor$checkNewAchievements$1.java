package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$checkNewAchievements$1", f = "WordsInteractor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {214, 215, 222}, m = "invokeSuspend", n = {"$this$launch", "achievementsProgressDeferred", "leaderboardResultDeferred", "$this$launch", "achievementsProgressDeferred", "leaderboardResultDeferred", "achievementsProgress", "$this$launch", "achievementsProgressDeferred", "leaderboardResultDeferred", "achievementsProgress", "leaderboardResult", "earnedAwards"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$checkNewAchievements$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$checkNewAchievements$1(WordsInteractor wordsInteractor, Continuation<? super WordsInteractor$checkNewAchievements$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WordsInteractor$checkNewAchievements$1 wordsInteractor$checkNewAchievements$1 = new WordsInteractor$checkNewAchievements$1(this.this$0, continuation);
        wordsInteractor$checkNewAchievements$1.L$0 = obj;
        return wordsInteractor$checkNewAchievements$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsInteractor$checkNewAchievements$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (r12 == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x012d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$checkNewAchievements$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$checkNewAchievements$1$1", f = "WordsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$checkNewAchievements$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AchievementsProgressData $achievementsProgress;
        final /* synthetic */ List<AchievementItem> $earnedAwards;
        int label;
        final /* synthetic */ WordsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AchievementsProgressData achievementsProgressData, List<AchievementItem> list, WordsInteractor wordsInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$achievementsProgress = achievementsProgressData;
            this.$earnedAwards = list;
            this.this$0 = wordsInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$achievementsProgress, this.$earnedAwards, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsPresenterInput wordsPresenterInput;
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            WordsPresenterInput wordsPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StreakProgress currentStreak = this.$achievementsProgress.getCurrentStreak();
            if (currentStreak != null) {
                wordsPresenterInput2 = this.this$0.presenter;
                wordsPresenterInput2.presentStreakDayCompleted(currentStreak);
            }
            List<AchievementItem> list = this.$earnedAwards;
            WordsInteractor wordsInteractor = this.this$0;
            for (AchievementItem achievementItem : list) {
                wordsPresenterInput = wordsInteractor.presenter;
                wordsPresenterInput.presentAchievement(achievementItem, true);
                mixpanelAnalyticsInput = wordsInteractor.mixpanelAnalytics;
                mixpanelAnalyticsInput.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.WORDS, achievementItem.getKind(), achievementItem.getLevel());
            }
            return Unit.INSTANCE;
        }
    }
}
