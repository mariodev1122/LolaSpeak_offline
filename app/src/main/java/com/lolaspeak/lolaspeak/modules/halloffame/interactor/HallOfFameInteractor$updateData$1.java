package com.lolaspeak.lolaspeak.modules.halloffame.interactor;

import androidx.media3.container.MdtaMetadataEntry;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput;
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

/* compiled from: HallOfFameInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1", f = "HallOfFameInteractor.kt", i = {0, 0, 1, 1, 1}, l = {48, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, m = "invokeSuspend", n = {"$this$launch", "progressDataDeferred", "$this$launch", "progressDataDeferred", "progressData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class HallOfFameInteractor$updateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HallOfFameInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HallOfFameInteractor$updateData$1(HallOfFameInteractor hallOfFameInteractor, Continuation<? super HallOfFameInteractor$updateData$1> continuation) {
        super(2, continuation);
        this.this$0 = hallOfFameInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallOfFameInteractor$updateData$1 hallOfFameInteractor$updateData$1 = new HallOfFameInteractor$updateData$1(this.this$0, continuation);
        hallOfFameInteractor$updateData$1.L$0 = obj;
        return hallOfFameInteractor$updateData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HallOfFameInteractor$updateData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ef, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1.AnonymousClass1(r10.this$0, null), r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00f1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r11 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r7 = 0
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L31
            if (r2 == r9) goto L29
            if (r2 != r8) goto L21
            java.lang.Object r0 = r10.L$2
            com.lolaspeak.lolaspeak.networking.model.progress.ProgressData r0 = (com.lolaspeak.lolaspeak.networking.model.progress.ProgressData) r0
            java.lang.Object r10 = r10.L$1
            kotlinx.coroutines.Deferred r10 = (kotlinx.coroutines.Deferred) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lf2
        L21:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L29:
            java.lang.Object r2 = r10.L$1
            kotlinx.coroutines.Deferred r2 = (kotlinx.coroutines.Deferred) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5f
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$progressDataDeferred$1 r11 = new com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$progressDataDeferred$1
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r2 = r10.this$0
            r11.<init>(r2, r7)
            r4 = r11
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            kotlinx.coroutines.Deferred r2 = kotlinx.coroutines.BuildersKt.async$default(r1, r2, r3, r4, r5, r6)
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r10.L$1 = r3
            r10.label = r9
            java.lang.Object r11 = r2.await(r11)
            if (r11 != r0) goto L5f
            goto Lf1
        L5f:
            com.lolaspeak.lolaspeak.networking.model.progress.ProgressData r11 = (com.lolaspeak.lolaspeak.networking.model.progress.ProgressData) r11
            if (r11 == 0) goto Lf2
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setInitialized$p(r3, r9)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData r4 = r11.getAchievements()
            java.util.List r4 = r4.getLoscarAward()
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$getLoscarAwardsItems(r3, r4)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setLoscarAwardsItems$p(r3, r4)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.LORD_OF_TIME
            com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData r5 = r11.getAchievements()
            java.util.List r5 = r5.getLordOfTime()
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$getAchievementItems(r3, r4, r5)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setLordOfTimeItems$p(r3, r4)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.PRONUNCIATION_GURU
            com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData r5 = r11.getAchievements()
            java.util.List r5 = r5.getPronunciationGuru()
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$getAchievementItems(r3, r4, r5)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setPronunciationGuruItems$p(r3, r4)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.SPEAKING_MASTER
            com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData r5 = r11.getAchievements()
            java.util.List r5 = r5.getSpeakingMaster()
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$getAchievementItems(r3, r4, r5)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setSpeakingMasterItems$p(r3, r4)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r3 = r10.this$0
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.STREAKS_POWER
            com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData r5 = r11.getAchievements()
            java.util.List r5 = r5.getStreakPower()
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$getAchievementItems(r3, r4, r5)
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor.access$setStreakPowerItems$p(r3, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$1 r4 = new com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$1
            com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor r5 = r10.this$0
            r4.<init>(r5, r7)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r10.L$1 = r1
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$2 = r11
            r10.label = r8
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r5)
            if (r10 != r0) goto Lf2
        Lf1:
            return r0
        Lf2:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: HallOfFameInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$1", f = "HallOfFameInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor$updateData$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ HallOfFameInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HallOfFameInteractor hallOfFameInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hallOfFameInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            List<AchievementItem> addSeeMoreItem;
            List list2;
            List<AchievementItem> addSeeMoreItem2;
            List list3;
            List<AchievementItem> addSeeMoreItem3;
            List list4;
            List<AchievementItem> addSeeMoreItem4;
            List list5;
            List<AchievementItem> addSeeMoreItem5;
            HallOfFamePresenterInput hallOfFamePresenterInput;
            HallOfFamePresenterInput hallOfFamePresenterInput2;
            HallOfFamePresenterInput hallOfFamePresenterInput3;
            HallOfFamePresenterInput hallOfFamePresenterInput4;
            HallOfFamePresenterInput hallOfFamePresenterInput5;
            HallOfFamePresenterInput hallOfFamePresenterInput6;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HallOfFameInteractor hallOfFameInteractor = this.this$0;
            list = hallOfFameInteractor.loscarAwardsItems;
            addSeeMoreItem = hallOfFameInteractor.addSeeMoreItem(list);
            HallOfFameInteractor hallOfFameInteractor2 = this.this$0;
            list2 = hallOfFameInteractor2.lordOfTimeItems;
            addSeeMoreItem2 = hallOfFameInteractor2.addSeeMoreItem(list2);
            HallOfFameInteractor hallOfFameInteractor3 = this.this$0;
            list3 = hallOfFameInteractor3.pronunciationGuruItems;
            addSeeMoreItem3 = hallOfFameInteractor3.addSeeMoreItem(list3);
            HallOfFameInteractor hallOfFameInteractor4 = this.this$0;
            list4 = hallOfFameInteractor4.speakingMasterItems;
            addSeeMoreItem4 = hallOfFameInteractor4.addSeeMoreItem(list4);
            HallOfFameInteractor hallOfFameInteractor5 = this.this$0;
            list5 = hallOfFameInteractor5.streakPowerItems;
            addSeeMoreItem5 = hallOfFameInteractor5.addSeeMoreItem(list5);
            hallOfFamePresenterInput = this.this$0.presenter;
            hallOfFamePresenterInput.presentLoscarAwards(addSeeMoreItem);
            hallOfFamePresenterInput2 = this.this$0.presenter;
            hallOfFamePresenterInput2.presentLordOfTime(addSeeMoreItem2);
            hallOfFamePresenterInput3 = this.this$0.presenter;
            hallOfFamePresenterInput3.presentPronunciationGuru(addSeeMoreItem3);
            hallOfFamePresenterInput4 = this.this$0.presenter;
            hallOfFamePresenterInput4.presentSpeakingMaster(addSeeMoreItem4);
            hallOfFamePresenterInput5 = this.this$0.presenter;
            hallOfFamePresenterInput5.presentStreakPower(addSeeMoreItem5);
            hallOfFamePresenterInput6 = this.this$0.presenter;
            hallOfFamePresenterInput6.presentLoaderState(false);
            return Unit.INSTANCE;
        }
    }
}
