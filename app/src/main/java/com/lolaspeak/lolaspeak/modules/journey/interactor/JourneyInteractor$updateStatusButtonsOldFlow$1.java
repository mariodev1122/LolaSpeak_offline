package com.lolaspeak.lolaspeak.modules.journey.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneyInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor", f = "JourneyInteractor.kt", i = {1}, l = {509, 512}, m = "updateStatusButtonsOldFlow", n = {"journeyResponse"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$updateStatusButtonsOldFlow$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$updateStatusButtonsOldFlow$1(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$updateStatusButtonsOldFlow$1> continuation) {
        super(continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateStatusButtonsOldFlow;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateStatusButtonsOldFlow = this.this$0.updateStatusButtonsOldFlow(this);
        return updateStatusButtonsOldFlow;
    }
}
