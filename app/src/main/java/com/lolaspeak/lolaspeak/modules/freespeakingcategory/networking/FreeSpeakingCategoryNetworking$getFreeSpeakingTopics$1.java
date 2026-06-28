package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FreeSpeakingCategoryNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking", f = "FreeSpeakingCategoryNetworking.kt", i = {0}, l = {13}, m = "getFreeSpeakingTopics", n = {"categoryId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FreeSpeakingCategoryNetworking$getFreeSpeakingTopics$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FreeSpeakingCategoryNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeSpeakingCategoryNetworking$getFreeSpeakingTopics$1(FreeSpeakingCategoryNetworking freeSpeakingCategoryNetworking, Continuation<? super FreeSpeakingCategoryNetworking$getFreeSpeakingTopics$1> continuation) {
        super(continuation);
        this.this$0 = freeSpeakingCategoryNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getFreeSpeakingTopics(0, this);
    }
}
