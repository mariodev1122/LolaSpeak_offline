package com.lolaspeak.lolaspeak.modules.grammar.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrammarInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor", f = "GrammarInteractor.kt", i = {}, l = {153}, m = "checkFirstLoadTooltip", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarInteractor$checkFirstLoadTooltip$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrammarInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarInteractor$checkFirstLoadTooltip$1(GrammarInteractor grammarInteractor, Continuation<? super GrammarInteractor$checkFirstLoadTooltip$1> continuation) {
        super(continuation);
        this.this$0 = grammarInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkFirstLoadTooltip;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkFirstLoadTooltip = this.this$0.checkFirstLoadTooltip(this);
        return checkFirstLoadTooltip;
    }
}
