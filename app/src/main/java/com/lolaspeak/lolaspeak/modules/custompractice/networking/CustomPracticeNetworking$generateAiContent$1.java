package com.lolaspeak.lolaspeak.modules.custompractice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CustomPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking", f = "CustomPracticeNetworking.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {28, 32, 36, 40}, m = "generateAiContent", n = {"topic", "type", "topic", "type", "topic", "type", "topic", "type"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeNetworking$generateAiContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeNetworking$generateAiContent$1(CustomPracticeNetworking customPracticeNetworking, Continuation<? super CustomPracticeNetworking$generateAiContent$1> continuation) {
        super(continuation);
        this.this$0 = customPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.generateAiContent(null, null, this);
    }
}
