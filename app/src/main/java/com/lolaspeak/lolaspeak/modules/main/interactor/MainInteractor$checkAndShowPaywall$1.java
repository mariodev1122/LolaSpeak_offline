package com.lolaspeak.lolaspeak.modules.main.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor", f = "MainInteractor.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {327, 330, 346, 352}, m = "checkAndShowPaywall", n = {"source", "source", "showWinbackOffer", "source", "currentPaywallInfo", "showWinbackOffer", "source", "currentPaywallInfo", "showWinbackOffer"}, s = {"L$0", "L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$checkAndShowPaywall$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$checkAndShowPaywall$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$checkAndShowPaywall$1> continuation) {
        super(continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkAndShowPaywall;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkAndShowPaywall = this.this$0.checkAndShowPaywall(null, this);
        return checkAndShowPaywall;
    }
}
