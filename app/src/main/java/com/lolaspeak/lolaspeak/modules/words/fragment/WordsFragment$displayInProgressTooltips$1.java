package com.lolaspeak.lolaspeak.modules.words.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment", f = "WordsFragment.kt", i = {}, l = {571, 584}, m = "displayInProgressTooltips", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsFragment$displayInProgressTooltips$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsFragment$displayInProgressTooltips$1(WordsFragment wordsFragment, Continuation<? super WordsFragment$displayInProgressTooltips$1> continuation) {
        super(continuation);
        this.this$0 = wordsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.displayInProgressTooltips(this);
    }
}
