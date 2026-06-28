package com.lolaspeak.lolaspeak.modules.giftpurchase.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GiftPurchaseNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking", f = "GiftPurchaseNetworking.kt", i = {0, 0}, l = {16}, m = "generateGiftCode", n = {"purchaseId", "params"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class GiftPurchaseNetworking$generateGiftCode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GiftPurchaseNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GiftPurchaseNetworking$generateGiftCode$1(GiftPurchaseNetworking giftPurchaseNetworking, Continuation<? super GiftPurchaseNetworking$generateGiftCode$1> continuation) {
        super(continuation);
        this.this$0 = giftPurchaseNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.generateGiftCode(null, null, this);
    }
}
