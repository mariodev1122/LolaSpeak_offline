package com.lolaspeak.lolaspeak.modules.journey.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$sendFiveStarRateResult$2", f = "JourneyInteractor.kt", i = {}, l = {669, 676}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$sendFiveStarRateResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$sendFiveStarRateResult$2(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$sendFiveStarRateResult$2> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$sendFiveStarRateResult$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$sendFiveStarRateResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        if (r5 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r6.saveJourneyItemType(new com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData(r4.getType().getSettingsValue(), true), r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput r6 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getJourneyNetworking$p(r6)
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData r1 = new com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r4 = r5.this$0
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r4 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLastOpenedJourneyItem$p(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r4 = r4.getType()
            java.lang.String r4 = r4.getSettingsValue()
            r1.<init>(r4, r3)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r3
            java.lang.Object r6 = r6.saveJourneyItemType(r1, r4)
            if (r6 != r0) goto L49
            goto L57
        L49:
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r6 = r5.this$0
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            r5 = 0
            java.lang.Object r5 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$updateAllJourneyItems(r6, r5, r1)
            if (r5 != r0) goto L58
        L57:
            return r0
        L58:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$sendFiveStarRateResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
