package com.lolaspeak.lolaspeak.modules.wordslist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking", f = "WordsListNetworking.kt", i = {0}, l = {57}, m = "sendUnspeakableItemFeedback", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsListNetworking$sendUnspeakableItemFeedback$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsListNetworking$sendUnspeakableItemFeedback$1(WordsListNetworking wordsListNetworking, Continuation<? super WordsListNetworking$sendUnspeakableItemFeedback$1> continuation) {
        super(continuation);
        this.this$0 = wordsListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendUnspeakableItemFeedback(null, this);
    }
}
