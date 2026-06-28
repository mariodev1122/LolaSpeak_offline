package com.lolaspeak.lolaspeak.modules.wordsreward.interactor;

import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsRewardInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1", f = "WordsRewardInteractor.kt", i = {1, 1, 1}, l = {36, 43}, m = "invokeSuspend", n = {"statisticsData", "newLearned", "newInProgress"}, s = {"L$0", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class WordsRewardInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ WordsRewardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsRewardInteractor$initialize$1(WordsRewardInteractor wordsRewardInteractor, Continuation<? super WordsRewardInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsRewardInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsRewardInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsRewardInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0082, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1.AnonymousClass1(r9.this$0, r5, r6, r7, null), r9) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0084, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r10 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r9 = r9.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse r9 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L85
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L42
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor r10 = r9.this$0
            com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworkingInput r10 = com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor.access$getNetworking$p(r10)
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest r1 = new com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor r4 = r9.this$0
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor.access$getWords$p(r4)
            r1.<init>(r4)
            r4 = r9
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r9.label = r3
            java.lang.Object r10 = r10.retrieveWordsPracticeStatistics(r1, r4)
            if (r10 != r0) goto L42
            goto L84
        L42:
            r5 = r10
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse r5 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse) r5
            if (r5 == 0) goto L85
            int r10 = r5.getWordsLearnedTotal()
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor r1 = r9.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor.access$getWordsLearnedBeforePractice$p(r1)
            int r6 = r10 - r1
            int r10 = r5.getWordsInProgressTotal()
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor r1 = r9.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor.access$getWordsInProgressBeforePractice$p(r1)
            int r7 = r10 - r1
            kotlinx.coroutines.MainCoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1$1 r3 = new com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor r4 = r9.this$0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$0 = r4
            r9.I$0 = r6
            r9.I$1 = r7
            r9.label = r2
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r3, r1)
            if (r9 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsRewardInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1$1", f = "WordsRewardInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $newInProgress;
        final /* synthetic */ int $newLearned;
        final /* synthetic */ WordsPracticeStatisticsResponse $statisticsData;
        int label;
        final /* synthetic */ WordsRewardInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WordsRewardInteractor wordsRewardInteractor, WordsPracticeStatisticsResponse wordsPracticeStatisticsResponse, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = wordsRewardInteractor;
            this.$statisticsData = wordsPracticeStatisticsResponse;
            this.$newLearned = i;
            this.$newInProgress = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$statisticsData, this.$newLearned, this.$newInProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsRewardPresenterInput wordsRewardPresenterInput;
            WordsRewardPresenterInput wordsRewardPresenterInput2;
            WordsRewardPresenterInput wordsRewardPresenterInput3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsRewardPresenterInput = this.this$0.presenter;
                List<WordsProgressPackItem> completed = this.$statisticsData.getCompleted();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(completed, 10));
                Iterator<T> it = completed.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boxing.boxInt(((WordsProgressPackItem) it.next()).getId()));
                }
                wordsRewardPresenterInput.presentActivityResult(arrayList);
                wordsRewardPresenterInput2 = this.this$0.presenter;
                wordsRewardPresenterInput2.presentCompletedWords(this.$newLearned, this.$statisticsData.getCompleted());
                wordsRewardPresenterInput3 = this.this$0.presenter;
                wordsRewardPresenterInput3.presentInProgressWords(this.$newInProgress, this.$statisticsData.getInProgress());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
