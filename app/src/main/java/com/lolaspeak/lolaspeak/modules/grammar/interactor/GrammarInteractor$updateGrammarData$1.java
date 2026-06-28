package com.lolaspeak.lolaspeak.modules.grammar.interactor;

import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrammarInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1", f = "GrammarInteractor.kt", i = {}, l = {76, 82}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarInteractor$updateGrammarData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ GrammarInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarInteractor$updateGrammarData$1(GrammarInteractor grammarInteractor, Continuation<? super GrammarInteractor$updateGrammarData$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarInteractor$updateGrammarData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarInteractor$updateGrammarData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r7 == r0) goto L18;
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
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r1 = r6.L$0
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r1 = (com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L39
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.access$getGrammarNetworking$p(r1)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r7.getGrammarProgram(r4)
            if (r7 != r0) goto L39
            goto L6c
        L39:
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse r7 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse) r7
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.access$setGrammarProgram$p(r1, r7)
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r7 = r6.this$0
            boolean r7 = com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.access$isInitialized$p(r7)
            if (r7 != 0) goto L4f
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.access$getMixpanelAnalytics$p(r7)
            r7.GRAMMAR_TAB_OPEN()
        L4f:
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1$1 r1 = new com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1$1
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r4 = r6.this$0
            r5 = 0
            r1.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r5
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r4)
            if (r7 != r0) goto L6d
        L6c:
            return r0
        L6d:
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor r6 = r6.this$0
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.access$setInitialized$p(r6, r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrammarInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1$1", f = "GrammarInteractor.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$updateGrammarData$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GrammarInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GrammarInteractor grammarInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = grammarInteractor;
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
            GrammarHeaderState grammarHeaderState;
            Object checkFirstLoadTooltip;
            GrammarPresenterInput grammarPresenterInput;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                grammarHeaderState = this.this$0.grammarHeaderState;
                if (grammarHeaderState == GrammarHeaderState.SEARCH) {
                    this.this$0.showCurrentSearchResult();
                } else {
                    this.this$0.showGrammarData();
                    this.this$0.checkFeedbackNeeded();
                    this.label = 1;
                    checkFirstLoadTooltip = this.this$0.checkFirstLoadTooltip(this);
                    if (checkFirstLoadTooltip == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            grammarPresenterInput = this.this$0.presenter;
            grammarPresenterInput.presentLoaderState(false);
            return Unit.INSTANCE;
        }
    }
}
