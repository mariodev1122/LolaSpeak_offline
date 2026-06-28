package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1", f = "WordsPracticeInteractor.kt", i = {1, 2}, l = {350, 354, 358}, m = "invokeSuspend", n = {"recognizedText", "<unused var>"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$preformExtraRecognition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filepath;
    Object L$0;
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$preformExtraRecognition$1(WordsPracticeInteractor wordsPracticeInteractor, String str, Continuation<? super WordsPracticeInteractor$preformExtraRecognition$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
        this.$filepath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$preformExtraRecognition$1(this.this$0, this.$filepath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$preformExtraRecognition$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1.AnonymousClass1(r7.this$0, r8, null), r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1.AnonymousClass3(r7.this$0, null), r7) != r0) goto L26;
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
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L31
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r7 = r7.L$0
            java.lang.Exception r7 = (java.lang.Exception) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            java.lang.Object r1 = r7.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f
            goto L92
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f
            goto L49
        L2f:
            r8 = move-exception
            goto L71
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r8 = r7.this$0     // Catch: java.lang.Exception -> L2f
            com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType r8 = com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$getGrammarService$p(r8)     // Catch: java.lang.Exception -> L2f
            java.lang.String r1 = r7.$filepath     // Catch: java.lang.Exception -> L2f
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L2f
            r7.label = r5     // Catch: java.lang.Exception -> L2f
            r5 = 0
            java.lang.Object r8 = r8.recognizeText(r1, r5, r6)     // Catch: java.lang.Exception -> L2f
            if (r8 != r0) goto L49
            goto L91
        L49:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L2f
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r1 = r7.this$0     // Catch: java.lang.Exception -> L2f
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor.access$setLastRecognizedText$p(r1, r8)     // Catch: java.lang.Exception -> L2f
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L2f
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1     // Catch: java.lang.Exception -> L2f
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$1 r5 = new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$1     // Catch: java.lang.Exception -> L2f
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r6 = r7.this$0     // Catch: java.lang.Exception -> L2f
            r5.<init>(r6, r8, r2)     // Catch: java.lang.Exception -> L2f
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.lang.Exception -> L2f
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L2f
            r7.L$0 = r8     // Catch: java.lang.Exception -> L2f
            r7.label = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r6)     // Catch: java.lang.Exception -> L2f
            if (r7 != r0) goto L92
            goto L91
        L71:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$3 r4 = new com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$3
            com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor r5 = r7.this$0
            r4.<init>(r5, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r2)
            if (r7 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$1", f = "WordsPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $recognizedText;
        int label;
        final /* synthetic */ WordsPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WordsPracticeInteractor wordsPracticeInteractor, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = wordsPracticeInteractor;
            this.$recognizedText = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$recognizedText, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsPracticePresenterInput wordsPracticePresenterInput;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsPracticePresenterInput = this.this$0.presenter;
                i = this.this$0.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentExtraRecognitionText(i, this.$recognizedText);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: WordsPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$3", f = "WordsPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$preformExtraRecognition$1$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordsPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(WordsPracticeInteractor wordsPracticeInteractor, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = wordsPracticeInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsPracticePresenterInput wordsPracticePresenterInput;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsPracticePresenterInput = this.this$0.presenter;
                i = this.this$0.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentRecognitionError(i);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
