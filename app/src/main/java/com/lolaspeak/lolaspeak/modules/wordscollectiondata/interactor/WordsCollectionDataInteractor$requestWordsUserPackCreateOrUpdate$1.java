package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor;

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import io.sentry.protocol.Response;
import java.util.concurrent.atomic.AtomicBoolean;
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

/* compiled from: WordsCollectionDataInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1", f = "WordsCollectionDataInteractor.kt", i = {2, 3}, l = {56, 58, LockFreeTaskQueueCore.CLOSED_SHIFT, 74}, m = "invokeSuspend", n = {"type", "type"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $emoji;
    final /* synthetic */ String $title;
    Object L$0;
    int label;
    final /* synthetic */ WordsCollectionDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1(WordsCollectionDataInteractor wordsCollectionDataInteractor, String str, String str2, Continuation<? super WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsCollectionDataInteractor;
        this.$emoji = str;
        this.$title = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1(this.this$0, this.$emoji, this.$title, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d1, code lost:
    
        if (r13.wordsCreateCollection(r1.getCategoryId(), r12) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        if (r13 == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (r13 == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L36
            if (r1 == r5) goto L32
            if (r1 == r4) goto L2e
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r12 = r12.L$0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r12 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto Ld4
        L1d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L25:
            java.lang.Object r1 = r12.L$0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r1 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto La8
        L2e:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L82
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L63
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r13 = r12.this$0
            int r13 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getPackId$p(r13)
            if (r13 == 0) goto L67
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r13 = r12.this$0
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput r13 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getNetworking$p(r13)
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r1 = r12.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getPackId$p(r1)
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r4 = new com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
            java.lang.String r6 = r12.$emoji
            java.lang.String r7 = r12.$title
            r4.<init>(r6, r7)
            r6 = r12
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r12.label = r5
            java.lang.Object r13 = r13.updateWordsUserPack(r1, r4, r6)
            if (r13 != r0) goto L63
            goto Ld3
        L63:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r13 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r13
        L65:
            r7 = r13
            goto L85
        L67:
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r13 = r12.this$0
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput r13 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getNetworking$p(r13)
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r1 = new com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
            java.lang.String r6 = r12.$emoji
            java.lang.String r7 = r12.$title
            r1.<init>(r6, r7)
            r6 = r12
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r12.label = r4
            java.lang.Object r13 = r13.createWordsUserPack(r1, r6)
            if (r13 != r0) goto L82
            goto Ld3
        L82:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r13 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r13
            goto L65
        L85:
            kotlinx.coroutines.MainCoroutineDispatcher r13 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r13 = (kotlin.coroutines.CoroutineContext) r13
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1$1 r6 = new com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1$1
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r8 = r12.this$0
            java.lang.String r9 = r12.$title
            java.lang.String r10 = r12.$emoji
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r1 = r12
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r12.L$0 = r7
            r12.label = r3
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r6, r1)
            if (r13 != r0) goto La7
            goto Ld3
        La7:
            r1 = r7
        La8:
            if (r1 == 0) goto Ld4
            boolean r13 = r1.getOk()
            if (r13 != r5) goto Ld4
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r13 = r12.this$0
            int r13 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getPackId$p(r13)
            if (r13 != 0) goto Ld4
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor r13 = r12.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r13 = com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor.access$getInternalAnalyticsV2$p(r13)
            int r3 = r1.getCategoryId()
            r4 = r12
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r12.L$0 = r1
            r12.label = r2
            java.lang.Object r12 = r13.wordsCreateCollection(r3, r4)
            if (r12 != r0) goto Ld4
        Ld3:
            return r0
        Ld4:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsCollectionDataInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1$1", f = "WordsCollectionDataInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $emoji;
        final /* synthetic */ WordsUserPackDataResponse $response;
        final /* synthetic */ String $title;
        int label;
        final /* synthetic */ WordsCollectionDataInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WordsUserPackDataResponse wordsUserPackDataResponse, WordsCollectionDataInteractor wordsCollectionDataInteractor, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = wordsUserPackDataResponse;
            this.this$0 = wordsCollectionDataInteractor;
            this.$title = str;
            this.$emoji = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.this$0, this.$title, this.$emoji, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AtomicBoolean atomicBoolean;
            WordsCollectionDataPresenterInput wordsCollectionDataPresenterInput;
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            WordsCollectionDataPresenterInput wordsCollectionDataPresenterInput2;
            WordsCollectionDataPresenterInput wordsCollectionDataPresenterInput3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WordsUserPackDataResponse wordsUserPackDataResponse = this.$response;
            if (wordsUserPackDataResponse == null || !wordsUserPackDataResponse.getOk()) {
                atomicBoolean = this.this$0.isLoading;
                atomicBoolean.set(false);
            } else {
                mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                mixpanelAnalyticsInput.WORDS_COLLECTIONS_SAVE_COLLECTION();
                wordsCollectionDataPresenterInput2 = this.this$0.presenter;
                wordsCollectionDataPresenterInput2.presentActivityResult(this.$response.getCategoryId(), this.$title, this.$emoji);
                wordsCollectionDataPresenterInput3 = this.this$0.presenter;
                wordsCollectionDataPresenterInput3.close();
            }
            wordsCollectionDataPresenterInput = this.this$0.presenter;
            wordsCollectionDataPresenterInput.presentSaveButtonLoadingState(false);
            return Unit.INSTANCE;
        }
    }
}
