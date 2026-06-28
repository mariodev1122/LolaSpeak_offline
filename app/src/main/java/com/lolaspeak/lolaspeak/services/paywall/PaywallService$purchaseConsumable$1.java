package com.lolaspeak.lolaspeak.services.paywall;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PaywallService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.paywall.PaywallService", f = "PaywallService.kt", i = {0, 0}, l = {254}, m = "purchaseConsumable", n = {"activity", "aPackage"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class PaywallService$purchaseConsumable$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaywallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallService$purchaseConsumable$1(PaywallService paywallService, Continuation<? super PaywallService$purchaseConsumable$1> continuation) {
        super(continuation);
        this.this$0 = paywallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.purchaseConsumable(null, null, this);
    }
}
