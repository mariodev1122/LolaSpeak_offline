package com.lolaspeak.lolaspeak.modules.faqlist.interactor;

import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FaqListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1", f = "FaqListInteractor.kt", i = {1, 2}, l = {31, 34, 39}, m = "invokeSuspend", n = {"faqResponse", "faqResponse"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class FaqListInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ FaqListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaqListInteractor$initialize$1(FaqListInteractor faqListInteractor, Continuation<? super FaqListInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = faqListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FaqListInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FaqListInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007e, code lost:
    
        if (r8.faqListOpen(r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1.AnonymousClass1(r7.this$0, r1, null), r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse r7 = (com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L86
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L21:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse r1 = (com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L42
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor.access$getFaqListNetworking$p(r8)
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r4
            java.lang.Object r8 = r8.getFaq(r1)
            if (r8 != r0) goto L42
            goto L80
        L42:
            r1 = r8
            com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse r1 = (com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse) r1
            if (r1 == 0) goto L81
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1$1 r4 = new com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor r5 = r7.this$0
            r6 = 0
            r4.<init>(r5, r1, r6)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r6
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r4, r5)
            if (r8 != r0) goto L69
            goto L80
        L69:
            com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r8 = com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor.access$getInternalAnalyticsV2$p(r8)
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r7 = r8.faqListOpen(r3)
            if (r7 != r0) goto L86
        L80:
            return r0
        L81:
            com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor r7 = r7.this$0
            r7.close()
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FaqListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1$1", f = "FaqListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FaqResponse $faqResponse;
        int label;
        final /* synthetic */ FaqListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FaqListInteractor faqListInteractor, FaqResponse faqResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = faqListInteractor;
            this.$faqResponse = faqResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$faqResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FaqListPresenterInput faqListPresenterInput;
            FaqListPresenterInput faqListPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                faqListPresenterInput = this.this$0.presenter;
                faqListPresenterInput.presentFaqItems(this.$faqResponse.getData());
                faqListPresenterInput2 = this.this$0.presenter;
                faqListPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
