package com.lolaspeak.lolaspeak.modules.wordstolearn.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsToLearnNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking", f = "WordsToLearnNetworking.kt", i = {}, l = {50}, m = "getDailyWordsWidgetData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnNetworking$getDailyWordsWidgetData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsToLearnNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnNetworking$getDailyWordsWidgetData$1(WordsToLearnNetworking wordsToLearnNetworking, Continuation<? super WordsToLearnNetworking$getDailyWordsWidgetData$1> continuation) {
        super(continuation);
        this.this$0 = wordsToLearnNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getDailyWordsWidgetData(this);
    }
}
