package com.lolaspeak.lolaspeak.modules.episodeinfo.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EpisodeInfoNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking", f = "EpisodeInfoNetworking.kt", i = {0}, l = {19}, m = "checkCourseIsCompleted", n = {"courseId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class EpisodeInfoNetworking$checkCourseIsCompleted$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EpisodeInfoNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodeInfoNetworking$checkCourseIsCompleted$1(EpisodeInfoNetworking episodeInfoNetworking, Continuation<? super EpisodeInfoNetworking$checkCourseIsCompleted$1> continuation) {
        super(continuation);
        this.this$0 = episodeInfoNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkCourseIsCompleted(0, this);
    }
}
