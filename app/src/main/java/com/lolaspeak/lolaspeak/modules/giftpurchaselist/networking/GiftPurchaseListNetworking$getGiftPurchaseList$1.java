package com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GiftPurchaseListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking", f = "GiftPurchaseListNetworking.kt", i = {}, l = {11}, m = "getGiftPurchaseList", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GiftPurchaseListNetworking$getGiftPurchaseList$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GiftPurchaseListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GiftPurchaseListNetworking$getGiftPurchaseList$1(GiftPurchaseListNetworking giftPurchaseListNetworking, Continuation<? super GiftPurchaseListNetworking$getGiftPurchaseList$1> continuation) {
        super(continuation);
        this.this$0 = giftPurchaseListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getGiftPurchaseList(this);
    }
}
