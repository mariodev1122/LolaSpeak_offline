package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$requestClose$1", f = "PronunciationInteractor.kt", i = {0, 0, 1, 1, 1}, l = {591, 596}, m = "invokeSuspend", n = {"qualityResult", "averageQuality", "qualityResult", "averageQuality", "completionRate"}, s = {"L$0", "F$0", "L$0", "F$0", "F$1"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationInteractor$requestClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    float F$1;
    Object L$0;
    int label;
    final /* synthetic */ PronunciationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationInteractor$requestClose$1(PronunciationInteractor pronunciationInteractor, Continuation<? super PronunciationInteractor$requestClose$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationInteractor$requestClose$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationInteractor$requestClose$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ae, code lost:
    
        if (r2.pronunciationFinish(r4, r6, r8) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f8, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f6, code lost:
    
        if (r3.pronunciationClose(r4, r6, r1, r8) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L17:
            java.lang.Object r8 = r8.L$0
            java.lang.Float r8 = (java.lang.Float) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lf9
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r9 = r8.this$0
            java.util.Map r9 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getResults$p(r9)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = r9.size()
            r1.<init>(r4)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L3c:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r9.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r4
            float r4 = r4.getQuality()
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            r1.add(r4)
            goto L3c
        L5a:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            double r4 = kotlin.collections.CollectionsKt.averageOfFloat(r1)
            float r9 = (float) r4
            boolean r1 = java.lang.Float.isNaN(r9)
            if (r1 == 0) goto L6b
            r1 = 0
            goto L74
        L6b:
            r1 = 100
            float r1 = (float) r1
            float r1 = r9 / r1
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
        L74:
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r4 = r8.this$0
            java.util.Map r4 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getResults$p(r4)
            int r4 = r4.size()
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r5 = r8.this$0
            java.util.List r5 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPhrases$p(r5)
            int r5 = r5.size()
            r6 = 0
            if (r4 != r5) goto Lb1
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r2 = r8.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r2 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getInternalAnalyticsV2$p(r2)
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r4 = r8.this$0
            java.lang.String r4 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPracticeSessionId$p(r4)
            if (r1 == 0) goto L9d
            float r6 = r1.floatValue()
        L9d:
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$0 = r1
            r8.F$0 = r9
            r8.label = r3
            java.lang.Object r8 = r2.pronunciationFinish(r4, r6, r5)
            if (r8 != r0) goto Lf9
            goto Lf8
        Lb1:
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r3 = r8.this$0
            java.util.List r3 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPhrases$p(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto Ld7
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r3 = r8.this$0
            java.util.Map r3 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getResults$p(r3)
            int r3 = r3.size()
            float r3 = (float) r3
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r4 = r8.this$0
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPhrases$p(r4)
            int r4 = r4.size()
            float r4 = (float) r4
            float r6 = r3 / r4
        Ld7:
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r3 = r8.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r3 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getInternalAnalyticsV2$p(r3)
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r4 = r8.this$0
            java.lang.String r4 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPracticeSessionId$p(r4)
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$0 = r7
            r8.F$0 = r9
            r8.F$1 = r6
            r8.label = r2
            java.lang.Object r8 = r3.pronunciationClose(r4, r6, r1, r5)
            if (r8 != r0) goto Lf9
        Lf8:
            return r0
        Lf9:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$requestClose$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
