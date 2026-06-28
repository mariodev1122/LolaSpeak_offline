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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepVosk$1", f = "StudyBuddyInteractor.kt", i = {}, l = {369, 377}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$checkWordStepVosk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$checkWordStepVosk$1(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super StudyBuddyInteractor$checkWordStepVosk$1> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyBuddyInteractor$checkWordStepVosk$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$checkWordStepVosk$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0064, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(androidx.media3.exoplayer.ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, r5) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1000, r5) == r0) goto L15;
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
            goto L67
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r3
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L2f
            goto L66
        L2f:
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType r6 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getSimpleRecognizer$p(r6)
            r6.cancel()
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType r6 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getAudioRecorderService$p(r6)
            r6.cancel()
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput r6 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getPresenter$p(r6)
            r6.presentRecordingFinished()
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput r6 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getPresenter$p(r6)
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r1 = r5.this$0
            java.lang.String r1 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getLastRecognizedText$p(r1)
            r6.presentAnswerIsCorrect(r1)
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            r1 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r1, r6)
            if (r6 != r0) goto L67
        L66:
            return r0
        L67:
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r5 = r5.this$0
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$goToNexStep(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepVosk$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
