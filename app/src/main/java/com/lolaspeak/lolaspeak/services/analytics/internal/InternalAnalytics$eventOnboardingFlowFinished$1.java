package com.lolaspeak.lolaspeak.services.analytics.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InternalAnalytics.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics", f = "InternalAnalytics.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {279}, m = "eventOnboardingFlowFinished", n = {"name", "how", "why", "onboardingFlowTime", "topicsCount", "strugglesCount", "strugglesVideosCount"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "I$2"}, v = 1)
/* loaded from: classes5.dex */
final class InternalAnalytics$eventOnboardingFlowFinished$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InternalAnalytics this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalAnalytics$eventOnboardingFlowFinished$1(InternalAnalytics internalAnalytics, Continuation<? super InternalAnalytics$eventOnboardingFlowFinished$1> continuation) {
        super(continuation);
        this.this$0 = internalAnalytics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eventOnboardingFlowFinished(0L, 0, 0, 0, null, null, null, this);
    }
}
