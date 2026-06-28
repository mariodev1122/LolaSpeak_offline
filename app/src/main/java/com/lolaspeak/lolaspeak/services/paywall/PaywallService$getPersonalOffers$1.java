package com.lolaspeak.lolaspeak.services.paywall;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PaywallService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.paywall.PaywallService", f = "PaywallService.kt", i = {}, l = {82}, m = "getPersonalOffers", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PaywallService$getPersonalOffers$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaywallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallService$getPersonalOffers$1(PaywallService paywallService, Continuation<? super PaywallService$getPersonalOffers$1> continuation) {
        super(continuation);
        this.this$0 = paywallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object personalOffers;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        personalOffers = this.this$0.getPersonalOffers(this);
        return personalOffers;
    }
}
