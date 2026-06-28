package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsToLearnInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$1", f = "WordsToLearnInteractor.kt", i = {1, 1}, l = {165, TsExtractor.TS_STREAM_TYPE_AC4}, m = "invokeSuspend", n = {"totalWordsShown", "skipRate"}, s = {"I$0", "F$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$finishWithSelectedWords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    int I$0;
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$finishWithSelectedWords$1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$finishWithSelectedWords$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsToLearnInteractor$finishWithSelectedWords$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsToLearnInteractor$finishWithSelectedWords$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008d, code lost:
    
        if (r3.wordAlgoTest(r4, r1, r6) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r7.wordsAddToPractice(kotlin.collections.CollectionsKt.toList(r1), r6) == r0) goto L21;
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
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L90
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r7 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getInternalAnalyticsV2$p(r7)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r6.this$0
            java.util.Set r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getSelectedWords$p(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.wordsAddToPractice(r1, r4)
            if (r7 != r0) goto L40
            goto L8f
        L40:
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r7 = r6.this$0
            int r7 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getJourneyItemId$p(r7)
            if (r7 != 0) goto L90
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r7 = r6.this$0
            boolean r7 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getUseWordFromWidget$p(r7)
            if (r7 != 0) goto L90
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r7 = r6.this$0
            java.util.Set r7 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getSkippedWords$p(r7)
            int r7 = r7.size()
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r6.this$0
            java.util.Set r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getSelectedWords$p(r1)
            int r1 = r1.size()
            int r7 = r7 + r1
            if (r7 <= 0) goto L90
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r1 = r6.this$0
            java.util.Set r1 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getSkippedWords$p(r1)
            int r1 = r1.size()
            float r1 = (float) r1
            float r3 = (float) r7
            float r1 = r1 / r3
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r3 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r3 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getInternalAnalyticsV2$p(r3)
            com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant r4 = com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor.access$getWordAlgoModel$p(r4)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.I$0 = r7
            r6.F$0 = r1
            r6.label = r2
            java.lang.Object r6 = r3.wordAlgoTest(r4, r1, r5)
            if (r6 != r0) goto L90
        L8f:
            return r0
        L90:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$finishWithSelectedWords$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
