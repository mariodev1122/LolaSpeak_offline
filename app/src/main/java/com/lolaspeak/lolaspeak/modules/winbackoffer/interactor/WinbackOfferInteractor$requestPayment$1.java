package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor;

import android.app.Activity;
import androidx.media3.extractor.ts.TsExtractor;
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput;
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

/* compiled from: WinbackOfferInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1", f = "WinbackOfferInteractor.kt", i = {1, 2, 3, 4}, l = {TsExtractor.TS_STREAM_TYPE_AC4, 181, 185, 187, 193}, m = "invokeSuspend", n = {"purchaseResult", "purchaseResult", "purchaseResult", "purchaseResult"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WinbackOfferInteractor$requestPayment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Package $winbackOfferPackage;
    Object L$0;
    int label;
    final /* synthetic */ WinbackOfferInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WinbackOfferInteractor$requestPayment$1(WinbackOfferInteractor winbackOfferInteractor, Activity activity, Package r3, Continuation<? super WinbackOfferInteractor$requestPayment$1> continuation) {
        super(2, continuation);
        this.this$0 = winbackOfferInteractor;
        this.$activity = activity;
        this.$winbackOfferPackage = r3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WinbackOfferInteractor$requestPayment$1(this.this$0, this.$activity, this.$winbackOfferPackage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WinbackOfferInteractor$requestPayment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0112, code lost:
    
        if (r4.eventSubscriptionSuccessful(r5, r7, r15.toString(), r14) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0114, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00df, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1.AnonymousClass2(r14.this$0, null), r14) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00be, code lost:
    
        if (r15.notifyWasSubscribed(r14) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1.AnonymousClass1(r14.this$0, null), r14) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if (r15 == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WinbackOfferInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1$1", f = "WinbackOfferInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WinbackOfferInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WinbackOfferInteractor winbackOfferInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = winbackOfferInteractor;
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
            WinbackOfferPresenterInput winbackOfferPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                winbackOfferPresenterInput = this.this$0.presenter;
                winbackOfferPresenterInput.presentLoaderState(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: WinbackOfferInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1$2", f = "WinbackOfferInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestPayment$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WinbackOfferInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WinbackOfferInteractor winbackOfferInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = winbackOfferInteractor;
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
            RemoteConfigServiceInput remoteConfigServiceInput;
            WinbackOfferPresenterInput winbackOfferPresenterInput;
            WinbackOfferPresenterInput winbackOfferPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                remoteConfigServiceInput = this.this$0.remoteConfigService;
                String paywallCongratulationUrl = remoteConfigServiceInput.getPaywallCongratulationUrl();
                winbackOfferPresenterInput = this.this$0.presenter;
                winbackOfferPresenterInput.presentSuccessScreen(paywallCongratulationUrl);
                winbackOfferPresenterInput2 = this.this$0.presenter;
                winbackOfferPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
