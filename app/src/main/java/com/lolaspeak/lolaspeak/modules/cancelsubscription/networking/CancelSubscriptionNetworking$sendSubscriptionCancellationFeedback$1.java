package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CancelSubscriptionNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworking", f = "CancelSubscriptionNetworking.kt", i = {0}, l = {11}, m = "sendSubscriptionCancellationFeedback", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class CancelSubscriptionNetworking$sendSubscriptionCancellationFeedback$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CancelSubscriptionNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CancelSubscriptionNetworking$sendSubscriptionCancellationFeedback$1(CancelSubscriptionNetworking cancelSubscriptionNetworking, Continuation<? super CancelSubscriptionNetworking$sendSubscriptionCancellationFeedback$1> continuation) {
        super(continuation);
        this.this$0 = cancelSubscriptionNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendSubscriptionCancellationFeedback(null, this);
    }
}
