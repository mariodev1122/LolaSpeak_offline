package com.lolaspeak.lolaspeak.modules.universalfeedback.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UniversalFeedbackNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking", f = "UniversalFeedbackNetworking.kt", i = {0}, l = {11}, m = "sendFeedback", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class UniversalFeedbackNetworking$sendFeedback$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UniversalFeedbackNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UniversalFeedbackNetworking$sendFeedback$1(UniversalFeedbackNetworking universalFeedbackNetworking, Continuation<? super UniversalFeedbackNetworking$sendFeedback$1> continuation) {
        super(continuation);
        this.this$0 = universalFeedbackNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendFeedback(null, this);
    }
}
