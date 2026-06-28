package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsCollectionDataNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking", f = "WordsCollectionDataNetworking.kt", i = {0}, l = {14}, m = "createWordsUserPack", n = {"request"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsCollectionDataNetworking$createWordsUserPack$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsCollectionDataNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCollectionDataNetworking$createWordsUserPack$1(WordsCollectionDataNetworking wordsCollectionDataNetworking, Continuation<? super WordsCollectionDataNetworking$createWordsUserPack$1> continuation) {
        super(continuation);
        this.this$0 = wordsCollectionDataNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createWordsUserPack(null, this);
    }
}
