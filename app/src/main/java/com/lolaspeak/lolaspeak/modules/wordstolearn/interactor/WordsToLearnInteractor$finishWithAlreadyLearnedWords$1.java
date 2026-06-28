package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsToLearnInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1", f = "WordsToLearnInteractor.kt", i = {}, l = {220, 229}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$finishWithAlreadyLearnedWords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$finishWithAlreadyLearnedWords$1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$finishWithAlreadyLearnedWords$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsToLearnInteractor$finishWithAlreadyLearnedWords$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsToLearnInteractor$finishWithAlreadyLearnedWords$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1.AnonymousClass1(r8.this$0, null), r8) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r9.saveJourneyWordsState(r1, new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest(com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest.TYPE_WORDS, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest.ACTION_COMPLETED, null), r8) == r0) goto L17;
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
            goto L66
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r9 = r8.this$0
            int r9 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getJourneyItemId$p(r9)
            if (r9 == 0) goto L4b
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordsToLearnNetworking$p(r9)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r8.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getJourneyItemId$p(r1)
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r5 = new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
            java.lang.String r6 = "WORDS"
            java.lang.String r7 = "completed"
            r5.<init>(r6, r7, r2)
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.label = r4
            java.lang.Object r9 = r9.saveJourneyWordsState(r1, r5, r6)
            if (r9 != r0) goto L4b
            goto L65
        L4b:
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1$1 r1 = new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1$1
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r4 = r8.this$0
            r1.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r2)
            if (r8 != r0) goto L66
        L65:
            return r0
        L66:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsToLearnInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1$1", f = "WordsToLearnInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithAlreadyLearnedWords$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordsToLearnInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = wordsToLearnInteractor;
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
            WordsToLearnPresenterInput wordsToLearnPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsToLearnPresenterInput = this.this$0.presenter;
                wordsToLearnPresenterInput.presentAlreadyLearnedWordsResult();
                this.this$0.requestToClose();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
