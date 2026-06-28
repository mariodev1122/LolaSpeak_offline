package com.lolaspeak.lolaspeak.modules.wordspractice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking", f = "WordsPracticeNetworking.kt", i = {0}, l = {26}, m = "getJourneyWordsPracticeData", n = {"journeyItemId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeNetworking$getJourneyWordsPracticeData$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeNetworking$getJourneyWordsPracticeData$1(WordsPracticeNetworking wordsPracticeNetworking, Continuation<? super WordsPracticeNetworking$getJourneyWordsPracticeData$1> continuation) {
        super(continuation);
        this.this$0 = wordsPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getJourneyWordsPracticeData(0, this);
    }
}
