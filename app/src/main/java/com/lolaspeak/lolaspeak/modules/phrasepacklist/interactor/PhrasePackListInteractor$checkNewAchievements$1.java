package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput;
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

/* compiled from: PhrasePackListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1", f = "PhrasePackListInteractor.kt", i = {1, 1}, l = {74, 81}, m = "invokeSuspend", n = {"achievementsProgressData", "earnedAwards"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class PhrasePackListInteractor$checkNewAchievements$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PhrasePackListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhrasePackListInteractor$checkNewAchievements$1(PhrasePackListInteractor phrasePackListInteractor, Continuation<? super PhrasePackListInteractor$checkNewAchievements$1> continuation) {
        super(2, continuation);
        this.this$0 = phrasePackListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhrasePackListInteractor$checkNewAchievements$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhrasePackListInteractor$checkNewAchievements$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1.AnonymousClass1(r8, r3, r7.this$0, null), r7) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        if (r8 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r7.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData r7 = (com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L96
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3c
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor.access$getProfileNetworking$p(r8)
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r3
            java.lang.Object r8 = r8.getAchievementsProgress(r1)
            if (r8 != r0) goto L3c
            goto L95
        L3c:
            com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData r8 = (com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData) r8
            if (r8 == 0) goto L96
            java.util.List r1 = r8.getCompleted()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r3.<init>(r4)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r1 = r1.iterator()
        L57:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r1.next()
            com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem r4 = (com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem) r4
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem r5 = new com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
            r5.<init>(r4)
            r3.add(r5)
            goto L57
        L6c:
            java.util.List r3 = (java.util.List) r3
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1$1 r4 = new com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1$1
            com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor r5 = r7.this$0
            r6 = 0
            r4.<init>(r8, r3, r5, r6)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r7.L$1 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r5)
            if (r7 != r0) goto L96
        L95:
            return r0
        L96:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PhrasePackListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1$1", f = "PhrasePackListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor$checkNewAchievements$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AchievementsProgressData $achievementsProgressData;
        final /* synthetic */ List<AchievementItem> $earnedAwards;
        int label;
        final /* synthetic */ PhrasePackListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AchievementsProgressData achievementsProgressData, List<AchievementItem> list, PhrasePackListInteractor phrasePackListInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$achievementsProgressData = achievementsProgressData;
            this.$earnedAwards = list;
            this.this$0 = phrasePackListInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$achievementsProgressData, this.$earnedAwards, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PhrasePackListPresenterInput phrasePackListPresenterInput;
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            PhrasePackListPresenterInput phrasePackListPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StreakProgress currentStreak = this.$achievementsProgressData.getCurrentStreak();
            if (currentStreak != null) {
                phrasePackListPresenterInput2 = this.this$0.presenter;
                phrasePackListPresenterInput2.presentStreakDayCompleted(currentStreak);
            }
            List<AchievementItem> list = this.$earnedAwards;
            PhrasePackListInteractor phrasePackListInteractor = this.this$0;
            for (AchievementItem achievementItem : list) {
                phrasePackListPresenterInput = phrasePackListInteractor.presenter;
                phrasePackListPresenterInput.presentAchievement(achievementItem);
                mixpanelAnalyticsInput = phrasePackListInteractor.mixpanelAnalytics;
                mixpanelAnalyticsInput.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.PHRASE_PACK_LIST, achievementItem.getKind(), achievementItem.getLevel());
            }
            return Unit.INSTANCE;
        }
    }
}
