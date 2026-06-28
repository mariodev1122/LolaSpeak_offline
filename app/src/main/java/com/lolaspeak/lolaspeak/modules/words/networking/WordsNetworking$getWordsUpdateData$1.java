package com.lolaspeak.lolaspeak.modules.words.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking", f = "WordsNetworking.kt", i = {}, l = {20}, m = "getWordsUpdateData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsNetworking$getWordsUpdateData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsNetworking$getWordsUpdateData$1(WordsNetworking wordsNetworking, Continuation<? super WordsNetworking$getWordsUpdateData$1> continuation) {
        super(continuation);
        this.this$0 = wordsNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getWordsUpdateData(this);
    }
}
