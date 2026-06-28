package com.lolaspeak.lolaspeak.modules.paywall.interactor;

import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaywallInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestClose$1", f = "PaywallInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PaywallInteractor$requestClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PaywallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallInteractor$requestClose$1(PaywallInteractor paywallInteractor, Continuation<? super PaywallInteractor$requestClose$1> continuation) {
        super(2, continuation);
        this.this$0 = paywallInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallInteractor$requestClose$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaywallInteractor$requestClose$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Source source;
        Source source2;
        PaywallPresenterInput paywallPresenterInput;
        PaywallPresenterInput paywallPresenterInput2;
        PaywallPresenterInput paywallPresenterInput3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            source = this.this$0.activitySource;
            if (source == Source.SHORT_ONBOARDING) {
                paywallPresenterInput3 = this.this$0.presenter;
                paywallPresenterInput3.presentLanguagesActivity();
            } else {
                source2 = this.this$0.activitySource;
                if (source2 == Source.FIRST_LAUNCH) {
                    paywallPresenterInput = this.this$0.presenter;
                    paywallPresenterInput.presentFirstPaywallClosedBroadcast();
                }
            }
            paywallPresenterInput2 = this.this$0.presenter;
            paywallPresenterInput2.closeActivity();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
