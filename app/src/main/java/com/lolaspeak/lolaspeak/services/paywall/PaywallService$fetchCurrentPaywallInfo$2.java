package com.lolaspeak.lolaspeak.services.paywall;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaywallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.paywall.PaywallService$fetchCurrentPaywallInfo$2", f = "PaywallService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {43, 44, 45}, m = "invokeSuspend", n = {"$this$coroutineScope", "currentOfferDeferred", "productsDeferred", "giftPromoListDeferred", "$this$coroutineScope", "currentOfferDeferred", "productsDeferred", "giftPromoListDeferred", "currentOffer", "$this$coroutineScope", "currentOfferDeferred", "productsDeferred", "giftPromoListDeferred", "currentOffer", "products"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
/* loaded from: classes5.dex */
final class PaywallService$fetchCurrentPaywallInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PaywallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallService$fetchCurrentPaywallInfo$2(PaywallService paywallService, Continuation<? super PaywallService$fetchCurrentPaywallInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = paywallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PaywallService$fetchCurrentPaywallInfo$2 paywallService$fetchCurrentPaywallInfo$2 = new PaywallService$fetchCurrentPaywallInfo$2(this.this$0, continuation);
        paywallService$fetchCurrentPaywallInfo$2.L$0 = obj;
        return paywallService$fetchCurrentPaywallInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaywallService$fetchCurrentPaywallInfo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0116 A[Catch: Exception -> 0x0146, TRY_LEAVE, TryCatch #0 {Exception -> 0x0146, blocks: (B:8:0x002b, B:10:0x0111, B:12:0x0116, B:21:0x0049, B:22:0x00e3, B:27:0x005a, B:30:0x00bc, B:35:0x0066), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService$fetchCurrentPaywallInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
