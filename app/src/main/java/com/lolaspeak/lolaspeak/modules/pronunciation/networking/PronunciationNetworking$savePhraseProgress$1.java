package com.lolaspeak.lolaspeak.modules.pronunciation.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PronunciationNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking", f = "PronunciationNetworking.kt", i = {0}, l = {36}, m = "savePhraseProgress", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationNetworking$savePhraseProgress$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PronunciationNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationNetworking$savePhraseProgress$1(PronunciationNetworking pronunciationNetworking, Continuation<? super PronunciationNetworking$savePhraseProgress$1> continuation) {
        super(continuation);
        this.this$0 = pronunciationNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.savePhraseProgress(null, this);
    }
}
