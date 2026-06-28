package com.lolaspeak.lolaspeak.modules.grammartheory.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrammarTheoryNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking", f = "GrammarTheoryNetworking.kt", i = {0, 0}, l = {21}, m = "getGrammarTheoryByIdAndProgramId", n = {"id", "programId"}, s = {"I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrammarTheoryNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1(GrammarTheoryNetworking grammarTheoryNetworking, Continuation<? super GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1> continuation) {
        super(continuation);
        this.this$0 = grammarTheoryNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getGrammarTheoryByIdAndProgramId(0, 0, this);
    }
}
