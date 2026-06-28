package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor;

import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WinbackOfferInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$close$1", f = "WinbackOfferInteractor.kt", i = {0}, l = {215}, m = "invokeSuspend", n = {"timeInSeconds"}, s = {"F$0"}, v = 1)
/* loaded from: classes5.dex */
final class WinbackOfferInteractor$close$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    int label;
    final /* synthetic */ WinbackOfferInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WinbackOfferInteractor$close$1(WinbackOfferInteractor winbackOfferInteractor, Continuation<? super WinbackOfferInteractor$close$1> continuation) {
        super(2, continuation);
        this.this$0 = winbackOfferInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WinbackOfferInteractor$close$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WinbackOfferInteractor$close$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long currentTimeMillis = System.currentTimeMillis();
            j = this.this$0.startTimeMillis;
            float f = (currentTimeMillis - j) / 1000.0f;
            internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
            str = this.this$0.paywallSessionId;
            this.F$0 = f;
            this.label = 1;
            if (internalAnalyticsV2Input.paywallClose(str, f, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
