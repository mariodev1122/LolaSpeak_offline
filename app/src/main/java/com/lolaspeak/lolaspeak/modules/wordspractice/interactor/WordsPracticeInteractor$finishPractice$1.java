package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1", f = "WordsPracticeInteractor.kt", i = {}, l = {450, 460}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$finishPractice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$finishPractice$1(WordsPracticeInteractor wordsPracticeInteractor, Continuation<? super WordsPracticeInteractor$finishPractice$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$finishPractice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$finishPractice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1.AnonymousClass1(r8.this$0, null), r8) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r9.saveJourneyWordsState(r1, new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest(r6, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest.ACTION_COMPLETED, null), r8) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r9 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getSource$p(r9)
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r1 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.JOURNEY
            if (r9 != r1) goto L59
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r9 = r8.this$0
            int r9 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getJourneyItemId$p(r9)
            if (r9 == 0) goto L59
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getWordsPracticeNetworking$p(r9)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r1 = r8.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getJourneyItemId$p(r1)
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r5 = new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r6 = r8.this$0
            java.lang.String r6 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getJourneyWordsType$p(r6)
            java.lang.String r7 = "completed"
            r5.<init>(r6, r7, r2)
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.label = r4
            java.lang.Object r9 = r9.saveJourneyWordsState(r1, r5, r6)
            if (r9 != r0) goto L59
            goto L73
        L59:
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1$1 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1$1
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r4 = r8.this$0
            r1.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r2)
            if (r8 != r0) goto L74
        L73:
            return r0
        L74:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1$1", f = "WordsPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$finishPractice$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordsPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WordsPracticeInteractor wordsPracticeInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = wordsPracticeInteractor;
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.showRewardScreen();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
