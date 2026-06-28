package com.lolaspeak.lolaspeak.modules.grammar.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrammarNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworking", f = "GrammarNetworking.kt", i = {}, l = {9}, m = "getGrammarProgram", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarNetworking$getGrammarProgram$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrammarNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarNetworking$getGrammarProgram$1(GrammarNetworking grammarNetworking, Continuation<? super GrammarNetworking$getGrammarProgram$1> continuation) {
        super(continuation);
        this.this$0 = grammarNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getGrammarProgram(this);
    }
}
