package com.lolaspeak.lolaspeak.modules.practice.interactor;

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$saveRecognitionResult$1", f = "PracticeInteractor.kt", i = {1, 1}, l = {793, 799}, m = "invokeSuspend", n = {"audioFile", "$i$a$-let-PracticeInteractor$saveRecognitionResult$1$1"}, s = {"L$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class PracticeInteractor$saveRecognitionResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ PronunciationProgressRequestData $phraseProgress;
    final /* synthetic */ int $segmentId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ PracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PracticeInteractor$saveRecognitionResult$1(String str, PronunciationProgressRequestData pronunciationProgressRequestData, PracticeInteractor practiceInteractor, int i, Continuation<? super PracticeInteractor$saveRecognitionResult$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$phraseProgress = pronunciationProgressRequestData;
        this.this$0 = practiceInteractor;
        this.$segmentId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PracticeInteractor$saveRecognitionResult$1(this.$filePath, this.$phraseProgress, this.this$0, this.$segmentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PracticeInteractor$saveRecognitionResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a9, code lost:
    
        if (r1.pushPhraseProgress(r3, r8) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ab, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if (r9 == r0) goto L27;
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
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r8 = r8.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lac
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.networking.UploadService r9 = com.lolaspeak.lolaspeak.networking.UploadService.INSTANCE
            java.lang.String r1 = r8.$filePath
            com.google.firebase.auth.FirebaseAuth r4 = com.google.firebase.auth.FirebaseAuth.getInstance()
            java.lang.String r4 = r4.getUid()
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r5 = r8.$phraseProgress
            int r5 = r5.getPhraseID()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "audio-files/"
            r6.<init>(r7)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r6 = "/pronunciation/"
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ".wav"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.label = r3
            java.lang.Object r9 = r9.uploadFile(r1, r4, r5)
            if (r9 != r0) goto L63
            goto Lab
        L63:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto Lac
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r1 = r8.this$0
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r3 = r8.$phraseProgress
            int r4 = r8.$segmentId
            java.util.List r5 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getSegmentProgressList$p(r1)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L77:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L8b
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress r7 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress) r7
            int r7 = r7.getSegmentId()
            if (r7 != r4) goto L77
            goto L8c
        L8b:
            r6 = 0
        L8c:
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress r6 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress) r6
            if (r6 == 0) goto L93
            r6.setFile(r9)
        L93:
            r3.setAudioFile(r9)
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput r1 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getNetworking$p(r1)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r9 = 0
            r8.I$0 = r9
            r8.label = r2
            java.lang.Object r8 = r1.pushPhraseProgress(r3, r8)
            if (r8 != r0) goto Lac
        Lab:
            return r0
        Lac:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$saveRecognitionResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
