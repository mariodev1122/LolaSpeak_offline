package com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor;

import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FreeSpeakingRewardInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1", f = "FreeSpeakingRewardInteractor.kt", i = {1}, l = {38, 40}, m = "invokeSuspend", n = {"subscriptionData"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class FreeSpeakingRewardInteractor$requestToRepeat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ FreeSpeakingRewardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeSpeakingRewardInteractor$requestToRepeat$1(FreeSpeakingRewardInteractor freeSpeakingRewardInteractor, Continuation<? super FreeSpeakingRewardInteractor$requestToRepeat$1> continuation) {
        super(2, continuation);
        this.this$0 = freeSpeakingRewardInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeSpeakingRewardInteractor$requestToRepeat$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FreeSpeakingRewardInteractor$requestToRepeat$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1.AnonymousClass1(r7, r6.this$0, null), r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r6 = r6.L$0
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData r6 = (com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5b
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L37
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput r7 = com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor.access$getPaywallService$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.Object r7 = r7.getSubscriptionData(r1)
            if (r7 != r0) goto L37
            goto L5a
        L37:
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData r7 = (com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData) r7
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1$1 r3 = new com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1$1
            com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor r4 = r6.this$0
            r5 = 0
            r3.<init>(r7, r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r6 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FreeSpeakingRewardInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1$1", f = "FreeSpeakingRewardInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor$requestToRepeat$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SubscriptionData $subscriptionData;
        int label;
        final /* synthetic */ FreeSpeakingRewardInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SubscriptionData subscriptionData, FreeSpeakingRewardInteractor freeSpeakingRewardInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$subscriptionData = subscriptionData;
            this.this$0 = freeSpeakingRewardInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$subscriptionData, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FreeSpeakingRewardPresenterInput freeSpeakingRewardPresenterInput;
            boolean z;
            PaywallServiceInput paywallServiceInput;
            FreeSpeakingRewardPresenterInput freeSpeakingRewardPresenterInput2;
            FreeSpeakingRewardPresenterInput freeSpeakingRewardPresenterInput3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$subscriptionData.isSubscribed()) {
                z = this.this$0.available;
                if (!z) {
                    paywallServiceInput = this.this$0.paywallService;
                    PaywallInfo currentPaywallInfo = paywallServiceInput.getCurrentPaywallInfo();
                    PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
                    if (paywallType != null && paywallType != PaywallType.NONE) {
                        if (paywallType == PaywallType.WINBACK_OFFER) {
                            freeSpeakingRewardPresenterInput3 = this.this$0.presenter;
                            freeSpeakingRewardPresenterInput3.presentWinbackOffer();
                        } else {
                            freeSpeakingRewardPresenterInput2 = this.this$0.presenter;
                            freeSpeakingRewardPresenterInput2.presentPaywall();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            freeSpeakingRewardPresenterInput = this.this$0.presenter;
            freeSpeakingRewardPresenterInput.presentTryAgain();
            return Unit.INSTANCE;
        }
    }
}
