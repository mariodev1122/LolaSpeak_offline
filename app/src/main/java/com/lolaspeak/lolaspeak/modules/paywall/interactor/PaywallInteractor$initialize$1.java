package com.lolaspeak.lolaspeak.modules.paywall.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$initialize$1", f = "PaywallInteractor.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PaywallInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PaywallType $paywallType;
    int label;
    final /* synthetic */ PaywallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallInteractor$initialize$1(PaywallInteractor paywallInteractor, PaywallType paywallType, Continuation<? super PaywallInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = paywallInteractor;
        this.$paywallType = paywallType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallInteractor$initialize$1(this.this$0, this.$paywallType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaywallInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MixpanelAnalyticsInput mixpanelAnalyticsInput;
        Source source;
        String str;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
            source = this.this$0.activitySource;
            String analyticsName = this.$paywallType.getAnalyticsName();
            str = this.this$0.episodeName;
            mixpanelAnalyticsInput.PAYWALL_VIEW(source, analyticsName, str);
            internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
            str2 = this.this$0.paywallSessionId;
            this.label = 1;
            if (internalAnalyticsV2Input.paywallOpen(str2, this.$paywallType.getAnalyticsName(), this) == coroutine_suspended) {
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
