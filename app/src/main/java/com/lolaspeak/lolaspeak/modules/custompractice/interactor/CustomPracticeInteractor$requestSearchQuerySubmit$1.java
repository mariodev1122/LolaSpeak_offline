package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1", f = "CustomPracticeInteractor.kt", i = {1}, l = {377, 389}, m = "invokeSuspend", n = {"type"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeInteractor$requestSearchQuerySubmit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $searchTerm;
    Object L$0;
    int label;
    final /* synthetic */ CustomPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeInteractor$requestSearchQuerySubmit$1(CustomPracticeInteractor customPracticeInteractor, String str, Continuation<? super CustomPracticeInteractor$requestSearchQuerySubmit$1> continuation) {
        super(2, continuation);
        this.this$0 = customPracticeInteractor;
        this.$searchTerm = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomPracticeInteractor$requestSearchQuerySubmit$1(this.this$0, this.$searchTerm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CustomPracticeInteractor$requestSearchQuerySubmit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1.AnonymousClass1(r7.this$0, r7.$searchTerm, null), r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse r7 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L40
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getSearchHistoryNetworking$p(r8)
            java.lang.String r1 = r7.$searchTerm
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r4 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType r4 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getSelectedTabItem$p(r4)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r3
            java.lang.Object r8 = r8.generateAiContent(r1, r4, r5)
            if (r8 != r0) goto L40
            goto L91
        L40:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse r8 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse) r8
            if (r8 == 0) goto L63
            boolean r1 = r8.getOk()
            if (r1 != r3) goto L63
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$loadHeaderData(r8)
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r8 = r7.this$0
            java.util.List r8 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$getHistoryPages$p(r8)
            r8.clear()
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$fetchAiHistoryPage(r8, r3)
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r7 = r7.this$0
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$schedulePromptItemsUpdate(r7)
            goto L92
        L63:
            if (r8 == 0) goto L6e
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r1 = r7.this$0
            boolean r3 = r8.getExceededLimit()
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.access$setGenerationLimitExceeded$p(r1, r3)
        L6e:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1$1 r3 = new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1$1
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor r4 = r7.this$0
            java.lang.String r5 = r7.$searchTerm
            r6 = 0
            r3.<init>(r4, r5, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r7 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: CustomPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1$1", f = "CustomPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$requestSearchQuerySubmit$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $searchTerm;
        int label;
        final /* synthetic */ CustomPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CustomPracticeInteractor customPracticeInteractor, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = customPracticeInteractor;
            this.$searchTerm = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$searchTerm, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            AiTabLayoutItemType aiTabLayoutItemType;
            boolean z;
            CustomPracticePresenterInput customPracticePresenterInput;
            CustomPracticePresenterInput customPracticePresenterInput2;
            CustomPracticePresenterInput customPracticePresenterInput3;
            CustomPracticePresenterInput customPracticePresenterInput4;
            String str;
            CustomPracticePresenterInput customPracticePresenterInput5;
            CustomPracticePresenterInput customPracticePresenterInput6;
            CustomPracticePresenterInput customPracticePresenterInput7;
            CustomPracticePresenterInput customPracticePresenterInput8;
            CustomPracticePresenterInput customPracticePresenterInput9;
            CustomPracticePresenterInput customPracticePresenterInput10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                aiTabLayoutItemType = this.this$0.selectedTabItem;
                mixpanelAnalyticsInput.SPEAK_SEARCH_RETURN_RESULT("Not Found", aiTabLayoutItemType.getAiContentType().getTypeForAnalytics());
                z = this.this$0.isHistoryMode;
                if (z) {
                    this.this$0.isHistoryMode = false;
                    customPracticePresenterInput = this.this$0.presenter;
                    customPracticePresenterInput.presentSkeletonVisibility(false);
                    customPracticePresenterInput2 = this.this$0.presenter;
                    customPracticePresenterInput2.presentSearchErrorState(true);
                    customPracticePresenterInput3 = this.this$0.presenter;
                    customPracticePresenterInput3.presentSearchNotFoundText(this.$searchTerm);
                    customPracticePresenterInput4 = this.this$0.presenter;
                    str = this.this$0.currentSearchText;
                    customPracticePresenterInput4.presentSendButtonVisibility(str.length() >= 3);
                    customPracticePresenterInput5 = this.this$0.presenter;
                    customPracticePresenterInput5.presentClearButtonVisibility(false);
                    customPracticePresenterInput6 = this.this$0.presenter;
                    customPracticePresenterInput6.presentGeneratedAiContentVisibility(false, false);
                    customPracticePresenterInput7 = this.this$0.presenter;
                    customPracticePresenterInput7.presentHistoryItemsVisibility(false);
                    customPracticePresenterInput8 = this.this$0.presenter;
                    customPracticePresenterInput8.presentTopPromptsVisibility(false);
                    customPracticePresenterInput9 = this.this$0.presenter;
                    customPracticePresenterInput9.presentBottomPromptsVisibility(true);
                    customPracticePresenterInput10 = this.this$0.presenter;
                    customPracticePresenterInput10.presentSearchTypeVisibility(true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
