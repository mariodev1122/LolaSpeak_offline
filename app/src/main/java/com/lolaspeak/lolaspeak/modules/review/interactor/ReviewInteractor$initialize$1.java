package com.lolaspeak.lolaspeak.modules.review.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReviewInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor$initialize$1", f = "ReviewInteractor.kt", i = {}, l = {57, 67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class ReviewInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ReviewInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReviewInteractor$initialize$1(ReviewInteractor reviewInteractor, Continuation<? super ReviewInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = reviewInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReviewInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0097, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0099, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r7 == r0) goto L19;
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
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto La5
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            java.lang.Object r1 = r6.L$0
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r1 = (com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r7 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeInfoData$p(r7)
            if (r7 == 0) goto La0
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getNetworking$p(r1)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r4 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeInfoData$p(r4)
            int r4 = r4.getId()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r7.getEpisodeData(r4, r5)
            if (r7 != r0) goto L4c
            goto L99
        L4c:
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r7 = (com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData) r7
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$setEpisodeData$p(r1, r7)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r7 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeData$p(r7)
            if (r7 == 0) goto L9a
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getMixpanelAnalytics$p(r7)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r1 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeInfoData$p(r1)
            java.lang.String r1 = r1.getName()
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r3 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r3 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeInfoData$p(r3)
            java.lang.String r3 = r3.getCourseTitle()
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode r4 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeMode$p(r4)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r5 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r5 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getSource$p(r5)
            r7.REVIEW_STARTED(r1, r3, r4, r5)
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r1 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$getEpisodeData$p(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4 = 0
            r6.L$0 = r4
            r6.label = r2
            java.lang.Object r6 = com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor.access$addAudioTracks(r7, r1, r3)
            if (r6 != r0) goto La5
        L99:
            return r0
        L9a:
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r6 = r6.this$0
            r6.requestClose()
            goto La5
        La0:
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor r6 = r6.this$0
            r6.requestClose()
        La5:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
