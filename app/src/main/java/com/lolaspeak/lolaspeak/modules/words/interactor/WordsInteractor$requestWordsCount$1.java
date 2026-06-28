package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$requestWordsCount$1", f = "WordsInteractor.kt", i = {}, l = {283, 284}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$requestWordsCount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WordsCountItem $selectedWordsCount;
    int label;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$requestWordsCount$1(WordsInteractor wordsInteractor, WordsCountItem wordsCountItem, Continuation<? super WordsInteractor$requestWordsCount$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsInteractor;
        this.$selectedWordsCount = wordsCountItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsInteractor$requestWordsCount$1(this.this$0, this.$selectedWordsCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsInteractor$requestWordsCount$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r6 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r6 == r0) goto L17;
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
            goto L4f
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L39
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput r6 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.access$getWordsNetworking$p(r6)
            com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem r1 = r5.$selectedWordsCount
            int r1 = r1.getCount()
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r3
            java.lang.Object r6 = r6.saveDailyWordsCount(r1, r4)
            if (r6 != r0) goto L39
            goto L4e
        L39:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L64
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor r6 = r5.this$0
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r6 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.access$updateWordsProgress(r6, r1)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r6 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.access$getMixpanelAnalytics$p(r6)
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor r0 = r5.this$0
            java.lang.String r0 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.access$getDifficultyForAnalytics(r0)
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor r5 = r5.this$0
            int r5 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.access$getUnspeakableWordsCount$p(r5)
            r6.WORDS_CHANGE_DAILY(r0, r5)
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$requestWordsCount$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
