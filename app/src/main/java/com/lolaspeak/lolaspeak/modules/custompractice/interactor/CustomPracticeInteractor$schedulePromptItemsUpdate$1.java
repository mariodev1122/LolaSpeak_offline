package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CustomPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$schedulePromptItemsUpdate$1", f = "CustomPracticeInteractor.kt", i = {}, l = {TypedValues.CycleType.TYPE_PATH_ROTATE, 417, 418, 419}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeInteractor$schedulePromptItemsUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CustomPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeInteractor$schedulePromptItemsUpdate$1(CustomPracticeInteractor customPracticeInteractor, Continuation<? super CustomPracticeInteractor$schedulePromptItemsUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = customPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomPracticeInteractor$schedulePromptItemsUpdate$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CustomPracticeInteractor$schedulePromptItemsUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r8 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1500, r8) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003a, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1500, r8) == r0) goto L25;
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
            r2 = 1500(0x5dc, double:7.41E-321)
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2e
            if (r1 == r7) goto L2a
            if (r1 == r6) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L65
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L26:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L2a:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3d
        L2e:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.label = r7
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r9 != r0) goto L3d
            goto L64
        L3d:
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r9 = r8.this$0
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r8.label = r6
            java.lang.Object r9 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$updatePromptItems(r9, r1)
            if (r9 != r0) goto L4b
            goto L64
        L4b:
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r9 != r0) goto L57
            goto L64
        L57:
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r9 = r8.this$0
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r8.label = r4
            java.lang.Object r8 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$updatePromptItems(r9, r1)
            if (r8 != r0) goto L65
        L64:
            return r0
        L65:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$schedulePromptItemsUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
