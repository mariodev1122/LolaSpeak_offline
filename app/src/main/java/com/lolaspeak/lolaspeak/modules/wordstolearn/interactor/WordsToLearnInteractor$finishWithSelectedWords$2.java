package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import androidx.media3.extractor.ts.TsExtractor;
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput;
import java.util.Set;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2", f = "WordsToLearnInteractor.kt", i = {}, l = {179, TsExtractor.TS_PACKET_SIZE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$finishWithSelectedWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$finishWithSelectedWords$2(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$finishWithSelectedWords$2> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsToLearnInteractor$finishWithSelectedWords$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsToLearnInteractor$finishWithSelectedWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2.AnonymousClass1(r8.this$0, null), r8) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r9.saveJourneyWordsState(r1, new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest(com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest.TYPE_WORDS, "started", kotlin.collections.CollectionsKt.toList(r5)), r8) == r0) goto L17;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r9)
            goto L72
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L56
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r9 = r8.this$0
            int r9 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getJourneyItemId$p(r9)
            if (r9 == 0) goto L56
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordsToLearnNetworking$p(r9)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r8.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getJourneyItemId$p(r1)
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r4 = new com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r5 = r8.this$0
            java.util.Set r5 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getSelectedWords$p(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.toList(r5)
            java.lang.String r6 = "WORDS"
            java.lang.String r7 = "started"
            r4.<init>(r6, r7, r5)
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.label = r3
            java.lang.Object r9 = r9.saveJourneyWordsState(r1, r4, r5)
            if (r9 != r0) goto L56
            goto L71
        L56:
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2$1 r1 = new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2$1
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r3 = r8.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r8
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r3)
            if (r8 != r0) goto L72
        L71:
            return r0
        L72:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsToLearnInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2$1", f = "WordsToLearnInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$2$1, reason: invalid class name */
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
            Set<Integer> set;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsToLearnPresenterInput = this.this$0.presenter;
                set = this.this$0.selectedWords;
                z = this.this$0.useWordFromWidget;
                wordsToLearnPresenterInput.presentSelectedWordsResult(set, z);
                this.this$0.requestToClose();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
