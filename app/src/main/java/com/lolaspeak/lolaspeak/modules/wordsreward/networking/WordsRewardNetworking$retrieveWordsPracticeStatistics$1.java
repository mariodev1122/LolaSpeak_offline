package com.lolaspeak.lolaspeak.modules.wordsreward.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsRewardNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking", f = "WordsRewardNetworking.kt", i = {0}, l = {12}, m = "retrieveWordsPracticeStatistics", n = {"request"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsRewardNetworking$retrieveWordsPracticeStatistics$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsRewardNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsRewardNetworking$retrieveWordsPracticeStatistics$1(WordsRewardNetworking wordsRewardNetworking, Continuation<? super WordsRewardNetworking$retrieveWordsPracticeStatistics$1> continuation) {
        super(continuation);
        this.this$0 = wordsRewardNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.retrieveWordsPracticeStatistics(null, this);
    }
}
