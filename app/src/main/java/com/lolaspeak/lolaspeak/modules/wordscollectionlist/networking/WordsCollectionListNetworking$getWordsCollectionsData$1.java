package com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsCollectionListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworking", f = "WordsCollectionListNetworking.kt", i = {}, l = {12}, m = "getWordsCollectionsData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsCollectionListNetworking$getWordsCollectionsData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsCollectionListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCollectionListNetworking$getWordsCollectionsData$1(WordsCollectionListNetworking wordsCollectionListNetworking, Continuation<? super WordsCollectionListNetworking$getWordsCollectionsData$1> continuation) {
        super(continuation);
        this.this$0 = wordsCollectionListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getWordsCollectionsData(this);
    }
}
