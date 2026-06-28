package com.lolaspeak.lolaspeak.services.paywall;

import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaywallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.paywall.PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1", f = "PaywallService.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PersonalOffersData>, Object> {
    int label;
    final /* synthetic */ PaywallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1(PaywallService paywallService, Continuation<? super PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = paywallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PersonalOffersData> continuation) {
        return ((PaywallService$fetchCurrentPaywallInfo$2$currentOfferDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object personalOffers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        personalOffers = this.this$0.getPersonalOffers(this);
        return personalOffers == coroutine_suspended ? coroutine_suspended : personalOffers;
    }
}
