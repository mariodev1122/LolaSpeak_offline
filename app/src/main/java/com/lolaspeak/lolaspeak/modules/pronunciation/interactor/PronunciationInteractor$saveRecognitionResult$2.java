package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$saveRecognitionResult$2", f = "PronunciationInteractor.kt", i = {1, 1, 2, 2}, l = {466, 472, 476}, m = "invokeSuspend", n = {"it", "$i$a$-let-PronunciationInteractor$saveRecognitionResult$2$1", "it", "$i$a$-let-PronunciationInteractor$saveRecognitionResult$2$1"}, s = {"L$2", "I$0", "L$1", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationInteractor$saveRecognitionResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ PronunciationProgressRequestData $phraseProgress;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PronunciationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationInteractor$saveRecognitionResult$2(String str, PronunciationProgressRequestData pronunciationProgressRequestData, PronunciationInteractor pronunciationInteractor, Continuation<? super PronunciationInteractor$saveRecognitionResult$2> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$phraseProgress = pronunciationProgressRequestData;
        this.this$0 = pronunciationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationInteractor$saveRecognitionResult$2(this.$filePath, this.$phraseProgress, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationInteractor$saveRecognitionResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r12 == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00db  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L41
            if (r1 == r6) goto L3d
            if (r1 == r5) goto L28
            if (r1 != r4) goto L20
            java.lang.Object r0 = r11.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r11 = r11.L$0
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r11 = (com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lca
        L20:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L28:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r11.L$1
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r6 = (com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor) r6
            java.lang.Object r7 = r11.L$0
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r7 = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r7
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r1
            r1 = r6
            goto Lb0
        L3d:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L81
        L41:
            kotlin.ResultKt.throwOnFailure(r12)
            com.lolaspeak.lolaspeak.networking.UploadService r12 = com.lolaspeak.lolaspeak.networking.UploadService.INSTANCE
            java.lang.String r1 = r11.$filePath
            com.google.firebase.auth.FirebaseAuth r7 = com.google.firebase.auth.FirebaseAuth.getInstance()
            java.lang.String r7 = r7.getUid()
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r8 = r11.$phraseProgress
            int r8 = r8.getPhraseID()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "audio-files/"
            r9.<init>(r10)
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.String r9 = "/pronunciation/"
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = ".wav"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r6
            java.lang.Object r12 = r12.uploadFile(r1, r7, r8)
            if (r12 != r0) goto L81
            goto Lc8
        L81:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto Le2
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r7 = r11.$phraseProgress
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor r1 = r11.this$0
            r7.setAudioFile(r12)
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$saveRecognitionResult$2$1$1 r8 = new com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$saveRecognitionResult$2$1$1
            r8.<init>(r1, r3)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r11.L$0 = r7
            r11.L$1 = r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$2 = r9
            r11.I$0 = r2
            r11.label = r5
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r8, r11)
            if (r5 != r0) goto Lae
            goto Lc8
        Lae:
            r5 = r12
            r12 = r2
        Lb0:
            com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworkingInput r6 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPronunciationNetworking$p(r1)
            r11.L$0 = r1
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r11.L$1 = r5
            r11.L$2 = r3
            r11.I$0 = r12
            r11.label = r4
            java.lang.Object r11 = r6.savePhraseProgress(r7, r11)
            if (r11 != r0) goto Lc9
        Lc8:
            return r0
        Lc9:
            r11 = r1
        Lca:
            java.util.concurrent.atomic.AtomicBoolean r12 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getNetworkRequestInProgress$p(r11)
            r12.set(r2)
            java.util.concurrent.atomic.AtomicBoolean r12 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getCloseModuleRequested$p(r11)
            boolean r12 = r12.get()
            if (r12 == 0) goto Le2
            com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput r11 = com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.access$getPresenter$p(r11)
            r11.close()
        Le2:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$saveRecognitionResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
