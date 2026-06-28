package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput;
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

/* compiled from: CustomPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1", f = "CustomPracticeInteractor.kt", i = {1, 1}, l = {94, 107}, m = "invokeSuspend", n = {"type", "pageIndex"}, s = {"L$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeInteractor$fetchAiHistoryPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pageToLoad;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ CustomPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeInteractor$fetchAiHistoryPage$1(CustomPracticeInteractor customPracticeInteractor, int i, Continuation<? super CustomPracticeInteractor$fetchAiHistoryPage$1> continuation) {
        super(2, continuation);
        this.this$0 = customPracticeInteractor;
        this.$pageToLoad = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomPracticeInteractor$fetchAiHistoryPage$1(this.this$0, this.$pageToLoad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CustomPracticeInteractor$fetchAiHistoryPage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1.AnonymousClass1(r7.this$0, null), r7) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0094, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0037, code lost:
    
        if (r8 == r0) goto L23;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r0 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse r0 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L95
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3a
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getSearchHistoryNetworking$p(r8)
            int r1 = r7.$pageToLoad
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = r8.getAiSearchHistory(r1, r4)
            if (r8 != r0) goto L3a
            goto L94
        L3a:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse r8 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse) r8
            if (r8 == 0) goto L95
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r1 = r7.this$0
            int r4 = r8.getTotalItems()
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$setTotalHistoryItemCount$p(r1, r4)
            int r1 = r7.$pageToLoad
            int r1 = r1 - r3
            if (r1 < 0) goto L64
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r3 = r7.this$0
            java.util.List r3 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getHistoryPages$p(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            if (r1 >= r3) goto L64
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r3 = r7.this$0
            java.util.List r3 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getHistoryPages$p(r3)
            r3.set(r1, r8)
            goto L71
        L64:
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r3 = r7.this$0
            java.util.List r3 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getHistoryPages$p(r3)
            boolean r3 = r3.add(r8)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
        L71:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1$1 r4 = new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1$1
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r5 = r7.this$0
            r6 = 0
            r4.<init>(r5, r6)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.I$0 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r5)
            if (r8 != r0) goto L95
        L94:
            return r0
        L95:
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r7 = r7.this$0
            java.util.concurrent.atomic.AtomicBoolean r7 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$isLoadingHistory$p(r7)
            r8 = 0
            r7.set(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: CustomPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1$1", f = "CustomPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$fetchAiHistoryPage$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CustomPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CustomPracticeInteractor customPracticeInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = customPracticeInteractor;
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
            CustomPracticePresenterInput customPracticePresenterInput;
            boolean z;
            boolean z2;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.presentFilteredHistoryItems();
                customPracticePresenterInput = this.this$0.presenter;
                z = this.this$0.isHistoryMode;
                if (!z) {
                    i = this.this$0.totalHistoryItemCount;
                    if (i > 0) {
                        z2 = true;
                        customPracticePresenterInput.presentHistoryButtonVisibility(z2);
                        return Unit.INSTANCE;
                    }
                }
                z2 = false;
                customPracticePresenterInput.presentHistoryButtonVisibility(z2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
