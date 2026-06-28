package com.lolaspeak.lolaspeak.services.analytics.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InternalAnalytics.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics", f = "InternalAnalytics.kt", i = {0}, l = {321}, m = "eventCancelSubscriptionView", n = {"step"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class InternalAnalytics$eventCancelSubscriptionView$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InternalAnalytics this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalAnalytics$eventCancelSubscriptionView$1(InternalAnalytics internalAnalytics, Continuation<? super InternalAnalytics$eventCancelSubscriptionView$1> continuation) {
        super(continuation);
        this.this$0 = internalAnalytics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eventCancelSubscriptionView(0, this);
    }
}
