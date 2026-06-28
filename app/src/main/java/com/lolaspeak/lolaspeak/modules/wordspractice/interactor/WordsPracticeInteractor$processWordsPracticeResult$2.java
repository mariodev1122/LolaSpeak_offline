package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2", f = "WordsPracticeInteractor.kt", i = {0, 1}, l = {529, 534, 540}, m = "invokeSuspend", n = {"request", "request"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$processWordsPracticeResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WordsPracticeItemResult $result;
    Object L$0;
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$processWordsPracticeResult$2(WordsPracticeInteractor wordsPracticeInteractor, WordsPracticeItemResult wordsPracticeItemResult, Continuation<? super WordsPracticeInteractor$processWordsPracticeResult$2> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
        this.$result = wordsPracticeItemResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$processWordsPracticeResult$2(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$processWordsPracticeResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ca, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2.AnonymousClass1(r7.this$0, null), r7) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cc, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r1.postGrammarTopicProgress(r8, r7) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        if (r1.saveWordsPracticeResult(r8, r7) == r0) goto L33;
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
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L24
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lcd
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest r1 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest) r1
            goto L28
        L24:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest r1 = (com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest) r1
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9a
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r8 = r7.this$0
            int r8 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getGrammarTopicId$p(r8)
            if (r8 == 0) goto L69
            com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest r8 = new com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
            com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult r1 = r7.$result
            int r1 = r1.getItemId()
            com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult r3 = r7.$result
            boolean r3 = r3.isCorrect()
            if (r3 == 0) goto L4a
            r3 = r4
            goto L4e
        L4a:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
        L4e:
            r8.<init>(r1, r5, r3)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r1 = r7.this$0
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput r1 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getWordsPracticeNetworking$p(r1)
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r6
            r7.label = r5
            java.lang.Object r8 = r1.postGrammarTopicProgress(r8, r3)
            if (r8 != r0) goto L9a
            goto Lcc
        L69:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest r8 = new com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
            com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult r1 = r7.$result
            int r1 = r1.getWordId()
            com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult r6 = r7.$result
            boolean r6 = r6.isCorrect()
            if (r6 == 0) goto L7b
            r6 = r4
            goto L7f
        L7b:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
        L7f:
            r8.<init>(r1, r5, r6)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r1 = r7.this$0
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput r1 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getWordsPracticeNetworking$p(r1)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r6
            r7.label = r3
            java.lang.Object r8 = r1.saveWordsPracticeResult(r8, r5)
            if (r8 != r0) goto L9a
            goto Lcc
        L9a:
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r8 = r7.this$0
            java.util.concurrent.atomic.AtomicBoolean r8 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getNetworkRequestInProgress$p(r8)
            r1 = 0
            r8.set(r1)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r8 = r7.this$0
            java.util.concurrent.atomic.AtomicBoolean r8 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getCloseModuleRequested$p(r8)
            boolean r8 = r8.get()
            if (r8 == 0) goto Lcd
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2$1 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2$1
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r3 = r7.this$0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r3)
            if (r7 != r0) goto Lcd
        Lcc:
            return r0
        Lcd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2$1", f = "WordsPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$processWordsPracticeResult$2$1, reason: invalid class name */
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
            WordsPracticePresenterInput wordsPracticePresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsPracticePresenterInput = this.this$0.presenter;
                wordsPracticePresenterInput.close();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
