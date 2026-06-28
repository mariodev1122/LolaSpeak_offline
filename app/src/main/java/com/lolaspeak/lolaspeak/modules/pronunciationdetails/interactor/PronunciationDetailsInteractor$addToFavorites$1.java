package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor;

import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationDetailsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1", f = "PronunciationDetailsInteractor.kt", i = {0, 1, 2, 2}, l = {294, 298, 305}, m = "invokeSuspend", n = {"word", "word", "word", "result"}, s = {"L$0", "L$0", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationDetailsInteractor$addToFavorites$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WordsCollectionKind $wordsCollectionKind;
    final /* synthetic */ int $wordsUserPackId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PronunciationDetailsInteractor this$0;

    /* compiled from: PronunciationDetailsInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsCollectionKind.values().length];
            try {
                iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationDetailsInteractor$addToFavorites$1(PronunciationDetailsInteractor pronunciationDetailsInteractor, WordsCollectionKind wordsCollectionKind, int i, Continuation<? super PronunciationDetailsInteractor$addToFavorites$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationDetailsInteractor;
        this.$wordsCollectionKind = wordsCollectionKind;
        this.$wordsUserPackId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationDetailsInteractor$addToFavorites$1(this.this$0, this.$wordsCollectionKind, this.$wordsUserPackId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationDetailsInteractor$addToFavorites$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cb, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1.AnonymousClass1(r8.this$0, r1, null), r8) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r9 == r0) goto L34;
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
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L37
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r8.L$1
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r0 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r0
            java.lang.Object r8 = r8.L$0
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem r8 = (com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lce
        L1f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L27:
            java.lang.Object r1 = r8.L$0
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem r1 = (com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7b
        L2f:
            java.lang.Object r1 = r8.L$0
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem r1 = (com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9d
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem r1 = com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor.access$getCurrentWord(r9)
            if (r1 == 0) goto L47
            java.lang.Integer r9 = r1.getWordId()
            goto L48
        L47:
            r9 = r3
        L48:
            if (r9 == 0) goto Lce
            com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r9 = r8.$wordsCollectionKind
            int[] r6 = com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1.WhenMappings.$EnumSwitchMapping$0
            int r9 = r9.ordinal()
            r9 = r6[r9]
            if (r9 == r5) goto L7e
            if (r9 == r4) goto L5a
            r9 = r3
            goto L9f
        L5a:
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor.access$getNetworking$p(r9)
            int r5 = r8.$wordsUserPackId
            java.lang.Integer r6 = r1.getWordId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r6 = r6.intValue()
            r7 = r8
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r9.addWordToCollection(r5, r6, r7)
            if (r9 != r0) goto L7b
            goto Lcd
        L7b:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r9 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r9
            goto L9f
        L7e:
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor.access$getNetworking$p(r9)
            java.lang.Integer r4 = r1.getWordId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.intValue()
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.L$0 = r1
            r8.label = r5
            java.lang.Object r9 = r9.addWordToFavorites(r4, r6)
            if (r9 != r0) goto L9d
            goto Lcd
        L9d:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r9 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r9
        L9f:
            if (r9 == 0) goto Lce
            boolean r4 = r9.getOk()
            if (r4 == 0) goto Lce
            kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1$1 r5 = new com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1$1
            com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor r6 = r8.this$0
            r5.<init>(r6, r1, r3)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r3 = r8
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$0 = r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r9
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r3)
            if (r8 != r0) goto Lce
        Lcd:
            return r0
        Lce:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PronunciationDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1$1", f = "PronunciationDetailsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor$addToFavorites$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PronunciationDetailsItem $word;
        int label;
        final /* synthetic */ PronunciationDetailsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PronunciationDetailsInteractor pronunciationDetailsInteractor, PronunciationDetailsItem pronunciationDetailsItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = pronunciationDetailsInteractor;
            this.$word = pronunciationDetailsItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$word, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PronunciationDetailsPresenterInput pronunciationDetailsPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pronunciationDetailsPresenterInput = this.this$0.presenter;
                pronunciationDetailsPresenterInput.presentWordAddedNotification(this.$word.getWord());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
