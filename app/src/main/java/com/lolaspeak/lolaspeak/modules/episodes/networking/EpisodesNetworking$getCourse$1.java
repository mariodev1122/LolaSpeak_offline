package com.lolaspeak.lolaspeak.modules.episodes.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EpisodesNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworking", f = "EpisodesNetworking.kt", i = {0}, l = {9}, m = "getCourse", n = {"id"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class EpisodesNetworking$getCourse$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EpisodesNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodesNetworking$getCourse$1(EpisodesNetworking episodesNetworking, Continuation<? super EpisodesNetworking$getCourse$1> continuation) {
        super(continuation);
        this.this$0 = episodesNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCourse(0, this);
    }
}
