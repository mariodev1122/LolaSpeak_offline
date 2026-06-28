package com.lolaspeak.lolaspeak.modules.phrasepacklist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhrasePackListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworking", f = "PhrasePackListNetworking.kt", i = {}, l = {12}, m = "getPhrasePacks", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PhrasePackListNetworking$getPhrasePacks$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhrasePackListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhrasePackListNetworking$getPhrasePacks$1(PhrasePackListNetworking phrasePackListNetworking, Continuation<? super PhrasePackListNetworking$getPhrasePacks$1> continuation) {
        super(continuation);
        this.this$0 = phrasePackListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPhrasePacks(this);
    }
}
