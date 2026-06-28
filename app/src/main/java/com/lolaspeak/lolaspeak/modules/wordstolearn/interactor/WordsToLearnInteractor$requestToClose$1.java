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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1", f = "WordsToLearnInteractor.kt", i = {}, l = {118, 121}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$requestToClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$requestToClose$1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$requestToClose$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsToLearnInteractor$requestToClose$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsToLearnInteractor$requestToClose$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1.AnonymousClass1(r5.this$0, null), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r6.saveSelectedWords(r1, false, r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r6 = r5.this$0
            java.util.List r6 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordSelectionAnswers$p(r6)
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L48
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput r6 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordsToLearnNetworking$p(r6)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r5.this$0
            java.util.List r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordSelectionAnswers$p(r1)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r3
            r3 = 0
            java.lang.Object r6 = r6.saveSelectedWords(r1, r3, r4)
            if (r6 != r0) goto L48
            goto L63
        L48:
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1$1 r1 = new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1$1
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r3 = r5.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r1, r3)
            if (r5 != r0) goto L64
        L63:
            return r0
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsToLearnInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1$1", f = "WordsToLearnInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$requestToClose$1$1, reason: invalid class name */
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
                wordsToLearnPresenterInput.close();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
