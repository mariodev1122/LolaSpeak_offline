package com.lolaspeak.lolaspeak.modules.tips.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TipsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$playIndex$1", f = "TipsInteractor.kt", i = {}, l = {249, 253}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class TipsInteractor$playIndex$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TipsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TipsInteractor$playIndex$1(TipsInteractor tipsInteractor, Continuation<? super TipsInteractor$playIndex$1> continuation) {
        super(2, continuation);
        this.this$0 = tipsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TipsInteractor$playIndex$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TipsInteractor$playIndex$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (r8.saveWatchProgress(new com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData(r3, false, r5, r6), r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0091, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        if (r8.saveTipProgress(new com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData(r2, false, r5), r7) == r0) goto L19;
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
            if (r1 == 0) goto L1b
            if (r1 == r3) goto Le
            if (r1 != r2) goto L13
        Le:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r8 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsSource$p(r8)
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r1 = com.lolaspeak.lolaspeak.modules.tips.model.TipsSource.TIP
            r4 = 0
            if (r8 == r1) goto L68
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r8 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsSource$p(r8)
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r1 = com.lolaspeak.lolaspeak.modules.tips.model.TipsSource.EPISODE_TIPS
            if (r8 != r1) goto L34
            goto L68
        L34:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsNetworking$p(r8)
            com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData r1 = new com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r3 = r7.this$0
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r3 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipData(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.getId()
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r5 = r7.this$0
            com.lolaspeak.lolaspeak.modules.tips.model.TipsSource r5 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsSource$p(r5)
            java.lang.String r5 = r5.name()
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r6 = r7.this$0
            java.lang.Integer r6 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getUnitId$p(r6)
            r1.<init>(r3, r4, r5, r6)
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            java.lang.Object r7 = r8.saveWatchProgress(r1, r3)
            if (r7 != r0) goto L92
            goto L91
        L68:
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipsNetworking$p(r8)
            com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData r1 = new com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r2 = r7.this$0
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r2 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getTipData(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r2 = r2.getId()
            com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor r5 = r7.this$0
            java.lang.Integer r5 = com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.access$getUnitId$p(r5)
            r1.<init>(r2, r4, r5)
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.label = r3
            java.lang.Object r7 = r8.saveTipProgress(r1, r2)
            if (r7 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$playIndex$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
