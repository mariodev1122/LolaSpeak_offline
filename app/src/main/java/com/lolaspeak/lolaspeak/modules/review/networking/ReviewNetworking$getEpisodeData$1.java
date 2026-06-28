package com.lolaspeak.lolaspeak.modules.review.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ReviewNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworking", f = "ReviewNetworking.kt", i = {0}, l = {9}, m = "getEpisodeData", n = {"episodeId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class ReviewNetworking$getEpisodeData$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReviewNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReviewNetworking$getEpisodeData$1(ReviewNetworking reviewNetworking, Continuation<? super ReviewNetworking$getEpisodeData$1> continuation) {
        super(continuation);
        this.this$0 = reviewNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getEpisodeData(0, this);
    }
}
