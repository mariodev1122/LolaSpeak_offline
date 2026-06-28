package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2", f = "StudyBuddyInteractor.kt", i = {0, 0, 0, 1, 1, 1}, l = {686, 687}, m = "invokeSuspend", n = {"$this$coroutineScope", "saveWordsJob", "analyticsJob", "$this$coroutineScope", "saveWordsJob", "analyticsJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$saveNewWordsResults$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$saveNewWordsResults$2(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super StudyBuddyInteractor$saveNewWordsResults$2> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StudyBuddyInteractor$saveNewWordsResults$2 studyBuddyInteractor$saveNewWordsResults$2 = new StudyBuddyInteractor$saveNewWordsResults$2(this.this$0, continuation);
        studyBuddyInteractor$saveNewWordsResults$2.L$0 = obj;
        return studyBuddyInteractor$saveNewWordsResults$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$saveNewWordsResults$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008f, code lost:
    
        if (r2.join(r10) == r0) goto L16;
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
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L33
            if (r2 == r8) goto L27
            if (r2 != r7) goto L1f
            java.lang.Object r0 = r10.L$2
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            java.lang.Object r10 = r10.L$1
            kotlinx.coroutines.Job r10 = (kotlinx.coroutines.Job) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L92
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L27:
            java.lang.Object r2 = r10.L$2
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            java.lang.Object r3 = r10.L$1
            kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3
            kotlin.ResultKt.throwOnFailure(r11)
            goto L74
        L33:
            kotlin.ResultKt.throwOnFailure(r11)
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2$saveWordsJob$1 r11 = new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2$saveWordsJob$1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r2 = r10.this$0
            r9 = 0
            r11.<init>(r2, r9)
            r4 = r11
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1 r2 = new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r3 = r10.this$0
            r2.<init>(r3, r9)
            r4 = r2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = 0
            r3 = 0
            kotlinx.coroutines.Job r2 = kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            r3 = r10
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$1 = r4
            r10.L$2 = r2
            r10.label = r8
            java.lang.Object r3 = r11.join(r3)
            if (r3 != r0) goto L73
            goto L91
        L73:
            r3 = r11
        L74:
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r10.L$1 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r10.L$2 = r1
            r10.label = r7
            java.lang.Object r10 = r2.join(r11)
            if (r10 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
