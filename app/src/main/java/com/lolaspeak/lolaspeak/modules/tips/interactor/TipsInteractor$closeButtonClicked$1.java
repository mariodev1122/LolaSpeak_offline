package com.lolaspeak.lolaspeak.modules.tips.interactor;

import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TipsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$closeButtonClicked$1", f = "TipsInteractor.kt", i = {0, 1, 1}, l = {568, 576}, m = "invokeSuspend", n = {"completionRate", "watchVideo", "completionRate"}, s = {"F$0", "L$0", "F$0"}, v = 1)
/* loaded from: classes5.dex */
final class TipsInteractor$closeButtonClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    Object L$0;
    int label;
    final /* synthetic */ TipsInteractor this$0;

    /* compiled from: TipsInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TipsSource.values().length];
            try {
                iArr[TipsSource.EPISODE_TIPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TipsSource.JOURNEY_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TipsSource.WATCH_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TipsInteractor$closeButtonClicked$1(TipsInteractor tipsInteractor, Continuation<? super TipsInteractor$closeButtonClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = tipsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TipsInteractor$closeButtonClicked$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TipsInteractor$closeButtonClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        if (r3.watchVideoClose(r4, r1, r6) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00db, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        if (r7.tipsClose(r2, r1, r6) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L12
            if (r1 != r2) goto L17
            java.lang.Object r6 = r6.L$0
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r6 = (com.lolaspeak.lolaspeak.networking.model.tips.TipData) r6
        L12:
            kotlin.ResultKt.throwOnFailure(r7)
            goto Ldc
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            boolean r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$isStruggles$p(r7)
            if (r7 != 0) goto Ldc
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsData$p(r7)
            if (r7 == 0) goto Ldc
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsSource$p(r7)
            int[] r1 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$closeButtonClicked$1.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r1[r7]
            r1 = 0
            if (r7 == r3) goto L8e
            if (r7 == r2) goto L4a
            r3 = 3
            if (r7 == r3) goto L4a
            goto Ldc
        L4a:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsData$p(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.util.List r7 = r7.getTips()
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r7 = (com.lolaspeak.lolaspeak.networking.model.tips.TipData) r7
            if (r7 == 0) goto L6e
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r1 = r6.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getProgress$p(r1)
            float r1 = (float) r1
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r3
            float r3 = r7.getDuration()
            float r1 = r1 / r3
        L6e:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r3 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r3 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getInternalAnalyticsV2$p(r3)
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r4 = r6.this$0
            java.lang.String r4 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getPracticeSessionId$p(r4)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.F$0 = r1
            r6.label = r2
            java.lang.Object r6 = r3.watchVideoClose(r4, r1, r5)
            if (r6 != r0) goto Ldc
            goto Ldb
        L8e:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsData$p(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.util.List r7 = r7.getTips()
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto Lc2
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            java.util.Set r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getFinishedTips$p(r7)
            int r7 = r7.size()
            float r7 = (float) r7
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r1 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsData$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.List r1 = r1.getTips()
            int r1 = r1.size()
            float r1 = (float) r1
            float r1 = r7 / r1
        Lc2:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r7 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getInternalAnalyticsV2$p(r7)
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r2 = r6.this$0
            java.lang.String r2 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getPracticeSessionId$p(r2)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.F$0 = r1
            r6.label = r3
            java.lang.Object r6 = r7.tipsClose(r2, r1, r4)
            if (r6 != r0) goto Ldc
        Ldb:
            return r0
        Ldc:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$closeButtonClicked$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
