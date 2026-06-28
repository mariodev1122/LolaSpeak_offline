package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor;

import android.app.Activity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.media3.extractor.ts.TsExtractor;
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput;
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

/* compiled from: GiftPurchaseInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1", f = "GiftPurchaseInteractor.kt", i = {1, 1, 2, 2, 2, 3}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 114, 123, TsExtractor.TS_STREAM_TYPE_E_AC3}, m = "invokeSuspend", n = {"purchaseResult", "promoId", "purchaseResult", "promoId", "giftCodeResponse", "purchaseResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class GiftPurchaseInteractor$requestPayment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Package $productPackage;
    final /* synthetic */ Integer $totalMonths;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GiftPurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GiftPurchaseInteractor$requestPayment$1(GiftPurchaseInteractor giftPurchaseInteractor, Activity activity, Package r3, Integer num, Continuation<? super GiftPurchaseInteractor$requestPayment$1> continuation) {
        super(2, continuation);
        this.this$0 = giftPurchaseInteractor;
        this.$activity = activity;
        this.$productPackage = r3;
        this.$totalMonths = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GiftPurchaseInteractor$requestPayment$1(this.this$0, this.$activity, this.$productPackage, this.$totalMonths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GiftPurchaseInteractor$requestPayment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0166, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1.AnonymousClass2(r12.this$0, null), r12) == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0121, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1.AnonymousClass1(r12.this$0, null), r12) != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0061, code lost:
    
        if (r13 == r0) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GiftPurchaseInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1$1", f = "GiftPurchaseInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GiftPurchaseInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GiftPurchaseInteractor giftPurchaseInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = giftPurchaseInteractor;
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
            GiftPurchasePresenterInput giftPurchasePresenterInput;
            int i;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                giftPurchasePresenterInput = this.this$0.presenter;
                i = this.this$0.purchasedDuration;
                str = this.this$0.generatedGiftCode;
                giftPurchasePresenterInput.presentPurchaseCompleted(i, str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: GiftPurchaseInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1$2", f = "GiftPurchaseInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractor$requestPayment$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GiftPurchaseInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GiftPurchaseInteractor giftPurchaseInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = giftPurchaseInteractor;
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
            GiftPurchasePresenterInput giftPurchasePresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                giftPurchasePresenterInput = this.this$0.presenter;
                giftPurchasePresenterInput.presentContinueButtonState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
