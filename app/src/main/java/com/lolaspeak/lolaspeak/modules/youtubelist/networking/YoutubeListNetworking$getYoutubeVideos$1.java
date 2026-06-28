package com.lolaspeak.lolaspeak.modules.youtubelist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: YoutubeListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.youtubelist.networking.YoutubeListNetworking", f = "YoutubeListNetworking.kt", i = {}, l = {9}, m = "getYoutubeVideos", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class YoutubeListNetworking$getYoutubeVideos$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ YoutubeListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeListNetworking$getYoutubeVideos$1(YoutubeListNetworking youtubeListNetworking, Continuation<? super YoutubeListNetworking$getYoutubeVideos$1> continuation) {
        super(continuation);
        this.this$0 = youtubeListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getYoutubeVideos(this);
    }
}
