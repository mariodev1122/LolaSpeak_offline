package com.lolaspeak.lolaspeak.modules.practice.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$setVideoCompleted$1", f = "PracticeInteractor.kt", i = {}, l = {TypedValues.PositionType.TYPE_DRAWPATH, 512, InputDeviceCompat.SOURCE_DPAD}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PracticeInteractor$setVideoCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $quality;
    int label;
    final /* synthetic */ PracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PracticeInteractor$setVideoCompleted$1(PracticeInteractor practiceInteractor, float f, Continuation<? super PracticeInteractor$setVideoCompleted$1> continuation) {
        super(2, continuation);
        this.this$0 = practiceInteractor;
        this.$quality = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PracticeInteractor$setVideoCompleted$1(this.this$0, this.$quality, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PracticeInteractor$setVideoCompleted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b9, code lost:
    
        if (r12.episodeFinish(r1, r11.$quality, r11) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00bb, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009f, code lost:
    
        if (r12.eventEpisodeFinished(r11.$quality, r11) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r12.saveEpisodesProgress(new com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest(r6, r1, r8, r9, r10), r11) == r0) goto L34;
     */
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lbc
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            goto La2
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L8e
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r12 = r11.this$0
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r12 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getEpisode$p(r12)
            if (r12 == 0) goto Lbc
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r12 = r11.this$0
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput r12 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getNetworking$p(r12)
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest r5 = new com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r1 = r11.this$0
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r1 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getEpisode$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r6 = r1.getId()
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r1 = r11.this$0
            boolean r1 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getNonePauseMode$p(r1)
            r7 = 0
            if (r1 == 0) goto L52
            r1 = r7
            goto L58
        L52:
            float r1 = r11.$quality
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
        L58:
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r8 = r11.this$0
            boolean r8 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getNonePauseMode$p(r8)
            if (r8 != 0) goto L62
            r8 = r7
            goto L68
        L62:
            float r8 = r11.$quality
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
        L68:
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r9 = r11.this$0
            boolean r9 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getNonePauseMode$p(r9)
            if (r9 == 0) goto L71
            goto L77
        L71:
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r7 = r11.this$0
            java.util.List r7 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getSegmentProgressList$p(r7)
        L77:
            r9 = r7
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r7 = r11.this$0
            java.lang.Integer r10 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getUnitId$p(r7)
            r7 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r1 = r11
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r11.label = r4
            java.lang.Object r12 = r12.saveEpisodesProgress(r5, r1)
            if (r12 != r0) goto L8e
            goto Lbb
        L8e:
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r12 = r11.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r12 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getInternalAnalytics$p(r12)
            float r1 = r11.$quality
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r11.label = r3
            java.lang.Object r12 = r12.eventEpisodeFinished(r1, r4)
            if (r12 != r0) goto La2
            goto Lbb
        La2:
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r12 = r11.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r12 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getInternalAnalyticsV2$p(r12)
            com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor r1 = r11.this$0
            java.lang.String r1 = com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.access$getPracticeSessionId$p(r1)
            float r3 = r11.$quality
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r11.label = r2
            java.lang.Object r11 = r12.episodeFinish(r1, r3, r4)
            if (r11 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$setVideoCompleted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
