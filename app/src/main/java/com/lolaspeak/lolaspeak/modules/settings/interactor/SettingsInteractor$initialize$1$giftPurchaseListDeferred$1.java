package com.lolaspeak.lolaspeak.modules.settings.interactor;

import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchaseListResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$initialize$1$giftPurchaseListDeferred$1", f = "SettingsInteractor.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class SettingsInteractor$initialize$1$giftPurchaseListDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GiftPurchaseListResponse>, Object> {
    int label;
    final /* synthetic */ SettingsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsInteractor$initialize$1$giftPurchaseListDeferred$1(SettingsInteractor settingsInteractor, Continuation<? super SettingsInteractor$initialize$1$giftPurchaseListDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsInteractor$initialize$1$giftPurchaseListDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GiftPurchaseListResponse> continuation) {
        return ((SettingsInteractor$initialize$1$giftPurchaseListDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GiftPurchaseListNetworkingInput giftPurchaseListNetworkingInput;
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
        giftPurchaseListNetworkingInput = this.this$0.giftPurchaseListNetworking;
        this.label = 1;
        Object giftPurchaseList = giftPurchaseListNetworkingInput.getGiftPurchaseList(this);
        return giftPurchaseList == coroutine_suspended ? coroutine_suspended : giftPurchaseList;
    }
}
