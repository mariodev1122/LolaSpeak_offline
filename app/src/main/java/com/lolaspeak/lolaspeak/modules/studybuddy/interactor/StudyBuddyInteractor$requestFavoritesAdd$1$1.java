package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput;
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

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1", f = "StudyBuddyInteractor.kt", i = {2}, l = {832, 836, 848}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$requestFavoritesAdd$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudyBuddyStep $step;
    final /* synthetic */ WordsCollectionKind $wordsCollectionKind;
    final /* synthetic */ int $wordsUserPackId;
    Object L$0;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* compiled from: StudyBuddyInteractor.kt */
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
    StudyBuddyInteractor$requestFavoritesAdd$1$1(WordsCollectionKind wordsCollectionKind, StudyBuddyInteractor studyBuddyInteractor, StudyBuddyStep studyBuddyStep, int i, Continuation<? super StudyBuddyInteractor$requestFavoritesAdd$1$1> continuation) {
        super(2, continuation);
        this.$wordsCollectionKind = wordsCollectionKind;
        this.this$0 = studyBuddyInteractor;
        this.$step = studyBuddyStep;
        this.$wordsUserPackId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyBuddyInteractor$requestFavoritesAdd$1$1(this.$wordsCollectionKind, this.this$0, this.$step, this.$wordsUserPackId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$requestFavoritesAdd$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ba, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1.AnonymousClass1(r7.this$0, r7.$step, null), r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r8 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r8 == r0) goto L29;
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
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r7 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lbd
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7f
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r8 = r7.$wordsCollectionKind
            int[] r1 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r1[r8]
            if (r8 == r5) goto L61
            if (r8 == r4) goto L3e
            r8 = r2
            goto L81
        L3e:
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getFavoritesAddNetworking$p(r8)
            int r1 = r7.$wordsUserPackId
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r5 = r7.$step
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r5 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r5
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord r5 = r5.getWord()
            int r5 = r5.getId()
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r4
            java.lang.Object r8 = r8.addWordToCollection(r1, r5, r6)
            if (r8 != r0) goto L5e
            goto Lbc
        L5e:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r8 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r8
            goto L81
        L61:
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getFavoritesAddNetworking$p(r8)
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r1 = r7.$step
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r1 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r1
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord r1 = r1.getWord()
            int r1 = r1.getId()
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r5
            java.lang.Object r8 = r8.addWordToFavorites(r1, r4)
            if (r8 != r0) goto L7f
            goto Lbc
        L7f:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r8 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r8
        L81:
            if (r8 == 0) goto Lbd
            boolean r1 = r8.getOk()
            if (r1 == 0) goto Lbd
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r1 = r7.this$0
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r4 = r7.$step
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r4 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r4
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord r4 = r4.getWord()
            java.lang.String r4 = r4.getWord()
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$sendWordAddedEvent(r1, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1$1 r4 = new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1$1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r5 = r7.this$0
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r6 = r7.$step
            r4.<init>(r5, r6, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r2)
            if (r7 != r0) goto Lbd
        Lbc:
            return r0
        Lbd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1$1", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$requestFavoritesAdd$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StudyBuddyStep $step;
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StudyBuddyInteractor studyBuddyInteractor, StudyBuddyStep studyBuddyStep, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = studyBuddyInteractor;
            this.$step = studyBuddyStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$step, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StudyBuddyPresenterInput studyBuddyPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                studyBuddyPresenterInput = this.this$0.presenter;
                studyBuddyPresenterInput.presentWordAddedNotification(((StudyBuddyWordStep) this.$step).getWord().getWord());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
