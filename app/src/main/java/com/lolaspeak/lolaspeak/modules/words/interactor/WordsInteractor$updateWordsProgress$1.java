package com.lolaspeak.lolaspeak.modules.words.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor", f = "WordsInteractor.kt", i = {1}, l = {299, 309}, m = "updateWordsProgress", n = {"wordsUpdateData"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$updateWordsProgress$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$updateWordsProgress$1(WordsInteractor wordsInteractor, Continuation<? super WordsInteractor$updateWordsProgress$1> continuation) {
        super(continuation);
        this.this$0 = wordsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateWordsProgress;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateWordsProgress = this.this$0.updateWordsProgress(this);
        return updateWordsProgress;
    }
}
