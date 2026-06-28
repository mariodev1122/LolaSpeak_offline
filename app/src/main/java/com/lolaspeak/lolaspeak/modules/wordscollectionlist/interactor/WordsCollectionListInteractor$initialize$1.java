package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor;

import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput;
import io.sentry.protocol.Response;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WordsCollectionListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1", f = "WordsCollectionListInteractor.kt", i = {1, 1}, l = {34, LockFreeTaskQueueCore.FROZEN_SHIFT}, m = "invokeSuspend", n = {"type", "wordsCollections"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class WordsCollectionListInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WordsCollectionListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCollectionListInteractor$initialize$1(WordsCollectionListInteractor wordsCollectionListInteractor, Continuation<? super WordsCollectionListInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsCollectionListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsCollectionListInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsCollectionListInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d9, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1.AnonymousClass2(r20.this$0, r4, null), r20) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00db, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003d, code lost:
    
        if (r2 == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2b
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r1 = r0.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse r0 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse) r0
            kotlin.ResultKt.throwOnFailure(r21)
            goto Le1
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L25:
            kotlin.ResultKt.throwOnFailure(r21)
            r2 = r21
            goto L41
        L2b:
            kotlin.ResultKt.throwOnFailure(r21)
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor r2 = r0.this$0
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworkingInput r2 = com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor.access$getNetworking$p(r2)
            r5 = r0
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r0.label = r4
            java.lang.Object r2 = r2.getWordsCollectionsData(r5)
            if (r2 != r1) goto L41
            goto Ldb
        L41:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse r2 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse) r2
            if (r2 == 0) goto Ldc
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem[] r5 = new com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem[r3]
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem r6 = new com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
            kotlin.random.Random$Default r7 = kotlin.random.Random.INSTANCE
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = 0
            int r7 = r7.nextInt(r12, r13)
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem$Type r10 = com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem.Type.NEW_ITEM
            r11 = 0
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            r6.<init>(r7, r8, r9, r10, r11)
            r5[r13] = r6
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem r14 = new com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
            kotlin.random.Random$Default r6 = kotlin.random.Random.INSTANCE
            int r15 = r6.nextInt(r12, r13)
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem$Type r18 = com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem.Type.FAVORITES
            r19 = 1
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            r14.<init>(r15, r16, r17, r18, r19)
            r5[r4] = r14
            java.util.List r4 = kotlin.collections.CollectionsKt.mutableListOf(r5)
            java.util.List r5 = r2.getUserPacks()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r7 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r7)
            r6.<init>(r7)
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r5 = r5.iterator()
        L8e:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Lad
            java.lang.Object r7 = r5.next()
            int r8 = r13 + 1
            if (r13 >= 0) goto L9f
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L9f:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack r7 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack) r7
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem r9 = new com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
            int r13 = r13 + 2
            r9.<init>(r7, r13)
            r6.add(r9)
            r13 = r8
            goto L8e
        Lad:
            java.util.List r6 = (java.util.List) r6
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1$2 r6 = new com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1$2
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor r7 = r0.this$0
            r8 = 0
            r6.<init>(r7, r4, r8)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = r0
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r0 != r1) goto Le1
        Ldb:
            return r1
        Ldc:
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor r0 = r0.this$0
            r0.close()
        Le1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsCollectionListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1$2", f = "WordsCollectionListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<WordsCollectionListItem> $wordsCollections;
        int label;
        final /* synthetic */ WordsCollectionListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WordsCollectionListInteractor wordsCollectionListInteractor, List<WordsCollectionListItem> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = wordsCollectionListInteractor;
            this.$wordsCollections = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$wordsCollections, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsCollectionListPresenterInput wordsCollectionListPresenterInput;
            WordsCollectionListPresenterInput wordsCollectionListPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsCollectionListPresenterInput = this.this$0.presenter;
                wordsCollectionListPresenterInput.presentWordsCollectionsList(this.$wordsCollections);
                wordsCollectionListPresenterInput2 = this.this$0.presenter;
                wordsCollectionListPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
