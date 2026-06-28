package com.lolaspeak.lolaspeak.modules.paywall.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.revenuecat.purchases.Package;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1", f = "PaywallInteractor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {236, 250, 258, 260, 269}, m = "invokeSuspend", n = {"isFreeTrialAvailable", "isFreeTrialType", "isFreeTrialTypeAndFreeTrialAvailable", "purchaseResult", "isFreeTrialAvailable", "isFreeTrialType", "isFreeTrialTypeAndFreeTrialAvailable", "purchaseResult", "isFreeTrialAvailable", "isFreeTrialType", "isFreeTrialTypeAndFreeTrialAvailable", "purchaseResult", "isFreeTrialAvailable", "isFreeTrialType", "isFreeTrialTypeAndFreeTrialAvailable", "purchaseResult", "isFreeTrialAvailable", "isFreeTrialType", "isFreeTrialTypeAndFreeTrialAvailable"}, s = {"I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "I$2"}, v = 1)
/* loaded from: classes5.dex */
final class PaywallInteractor$requestPayment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ PaywallInfo $currentPaywallInfo;
    final /* synthetic */ PaywallType $paywallType;
    final /* synthetic */ Package $productPackage;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    int label;
    final /* synthetic */ PaywallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallInteractor$requestPayment$1(PaywallInfo paywallInfo, PaywallType paywallType, PaywallInteractor paywallInteractor, Activity activity, Package r5, Continuation<? super PaywallInteractor$requestPayment$1> continuation) {
        super(2, continuation);
        this.$currentPaywallInfo = paywallInfo;
        this.$paywallType = paywallType;
        this.this$0 = paywallInteractor;
        this.$activity = activity;
        this.$productPackage = r5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallInteractor$requestPayment$1(this.$currentPaywallInfo, this.$paywallType, this.this$0, this.$activity, this.$productPackage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaywallInteractor$requestPayment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0146, code lost:
    
        if (r6.eventSubscriptionSuccessful(r7, r9, r15.toString(), r14) != r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0161, code lost:
    
        if (r3 == com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.SHORT_ONBOARDING) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0187, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1.AnonymousClass2(r14.this$0, null), r14) == r0) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010e  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PaywallInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1$1", f = "PaywallInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PaywallInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PaywallInteractor paywallInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = paywallInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PaywallPresenterInput paywallPresenterInput;
            PaywallPresenterInput paywallPresenterInput2;
            RemoteConfigServiceInput remoteConfigServiceInput;
            PaywallPresenterInput paywallPresenterInput3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                paywallPresenterInput = this.this$0.presenter;
                paywallPresenterInput.setActivityResult(-1);
                paywallPresenterInput2 = this.this$0.presenter;
                paywallPresenterInput2.hidePaywallOptions();
                remoteConfigServiceInput = this.this$0.remoteConfigService;
                String paywallCongratulationUrl = remoteConfigServiceInput.getPaywallCongratulationUrl();
                paywallPresenterInput3 = this.this$0.presenter;
                paywallPresenterInput3.presentSuccessScreen(paywallCongratulationUrl);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: PaywallInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1$2", f = "PaywallInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$requestPayment$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PaywallInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PaywallInteractor paywallInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = paywallInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PaywallPresenterInput paywallPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                paywallPresenterInput = this.this$0.presenter;
                paywallPresenterInput.presentNormalCloseButtons();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
