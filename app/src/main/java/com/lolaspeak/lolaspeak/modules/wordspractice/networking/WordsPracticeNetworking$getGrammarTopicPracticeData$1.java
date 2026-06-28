package com.lolaspeak.lolaspeak.modules.wordspractice.networking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking", f = "WordsPracticeNetworking.kt", i = {0, 0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "getGrammarTopicPracticeData", n = {"grammarTopicId", "programId"}, s = {"I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeNetworking$getGrammarTopicPracticeData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeNetworking$getGrammarTopicPracticeData$1(WordsPracticeNetworking wordsPracticeNetworking, Continuation<? super WordsPracticeNetworking$getGrammarTopicPracticeData$1> continuation) {
        super(continuation);
        this.this$0 = wordsPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getGrammarTopicPracticeData(0, 0, this);
    }
}
