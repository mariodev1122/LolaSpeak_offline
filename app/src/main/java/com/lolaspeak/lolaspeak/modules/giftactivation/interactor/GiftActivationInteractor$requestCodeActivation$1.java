package com.lolaspeak.lolaspeak.modules.giftactivation.interactor;

import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GiftActivationInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1", f = "GiftActivationInteractor.kt", i = {1}, l = {34, 36}, m = "invokeSuspend", n = {"type"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class GiftActivationInteractor$requestCodeActivation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    Object L$0;
    int label;
    final /* synthetic */ GiftActivationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GiftActivationInteractor$requestCodeActivation$1(GiftActivationInteractor giftActivationInteractor, String str, Continuation<? super GiftActivationInteractor$requestCodeActivation$1> continuation) {
        super(2, continuation);
        this.this$0 = giftActivationInteractor;
        this.$code = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GiftActivationInteractor$requestCodeActivation$1(this.this$0, this.$code, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GiftActivationInteractor$requestCodeActivation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1.AnonymousClass1(r7, r6.this$0, null), r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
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
            java.lang.Object r0 = r6.L$0
            com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse r0 = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5d
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L39
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor.access$getNetworking$p(r7)
            java.lang.String r1 = r6.$code
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.activateGiftCode(r1, r4)
            if (r7 != r0) goto L39
            goto L5c
        L39:
            com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse r7 = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse) r7
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1$1 r3 = new com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1$1
            com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor r4 = r6.this$0
            r5 = 0
            r3.<init>(r7, r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r7 != r0) goto L5d
        L5c:
            return r0
        L5d:
            com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor r6 = r6.this$0
            java.util.concurrent.atomic.AtomicBoolean r6 = com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor.access$isLoading$p(r6)
            r7 = 0
            r6.set(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GiftActivationInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1$1", f = "GiftActivationInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor$requestCodeActivation$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GiftCodeActivationResponse $response;
        int label;
        final /* synthetic */ GiftActivationInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GiftCodeActivationResponse giftCodeActivationResponse, GiftActivationInteractor giftActivationInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = giftCodeActivationResponse;
            this.this$0 = giftActivationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GiftActivationPresenterInput giftActivationPresenterInput;
            GiftActivationPresenterInput giftActivationPresenterInput2;
            GiftActivationPresenterInput giftActivationPresenterInput3;
            GiftActivationPresenterInput giftActivationPresenterInput4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GiftCodeActivationResponse giftCodeActivationResponse = this.$response;
            if (giftCodeActivationResponse == null) {
                giftActivationPresenterInput = this.this$0.presenter;
                giftActivationPresenterInput.presentFailedDialog();
            } else if (giftCodeActivationResponse.getResult()) {
                giftActivationPresenterInput4 = this.this$0.presenter;
                giftActivationPresenterInput4.presentSuccessDialog(this.$response.getTotalMonths());
            } else {
                giftActivationPresenterInput3 = this.this$0.presenter;
                giftActivationPresenterInput3.presentFailedDialog();
            }
            giftActivationPresenterInput2 = this.this$0.presenter;
            giftActivationPresenterInput2.presentApplyButtonState(false);
            return Unit.INSTANCE;
        }
    }
}
