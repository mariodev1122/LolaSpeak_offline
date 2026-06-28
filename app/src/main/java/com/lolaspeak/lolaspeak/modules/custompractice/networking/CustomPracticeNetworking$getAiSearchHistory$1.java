package com.lolaspeak.lolaspeak.modules.custompractice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CustomPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking", f = "CustomPracticeNetworking.kt", i = {0}, l = {16}, m = "getAiSearchHistory", n = {"page"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeNetworking$getAiSearchHistory$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeNetworking$getAiSearchHistory$1(CustomPracticeNetworking customPracticeNetworking, Continuation<? super CustomPracticeNetworking$getAiSearchHistory$1> continuation) {
        super(continuation);
        this.this$0 = customPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAiSearchHistory(0, this);
    }
}
