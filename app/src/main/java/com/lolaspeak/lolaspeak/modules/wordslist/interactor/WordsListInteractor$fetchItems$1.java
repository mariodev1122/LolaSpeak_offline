package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import androidx.media3.extractor.ts.PsExtractor;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.UserInput;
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

/* compiled from: WordsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$fetchItems$1", f = "WordsListInteractor.kt", i = {0, 1, 2, 3, 4, 5}, l = {218, 229, PsExtractor.VIDEO_STREAM_MASK, 251, 262, 283}, m = "invokeSuspend", n = {"sortKind", "sortKind", "sortKind", "sortKind", "sortKind", "sortKind"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsListInteractor$fetchItems$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ WordsListInteractor this$0;

    /* compiled from: WordsListInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsCollectionKind.values().length];
            try {
                iArr[WordsCollectionKind.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsCollectionKind.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsCollectionKind.PACKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordsCollectionKind.FAVORITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsListInteractor$fetchItems$1(WordsListInteractor wordsListInteractor, Continuation<? super WordsListInteractor$fetchItems$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsListInteractor$fetchItems$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsListInteractor$fetchItems$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x02c4, code lost:
    
        if (r13 == com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind.USER_PACKS) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x02f5, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$fetchItems$1.AnonymousClass6(r12.this$0, null), r12) != r0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0097, code lost:
    
        if (r13 == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0103, code lost:
    
        if (r13 == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0175, code lost:
    
        if (r13 == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e1, code lost:
    
        if (r13 == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x024c, code lost:
    
        if (r13 == r0) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02bc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$fetchItems$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$fetchItems$1$6", f = "WordsListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$fetchItems$1$6, reason: invalid class name */
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordsListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(WordsListInteractor wordsListInteractor, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.this$0 = wordsListInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsListPresenterInput wordsListPresenterInput;
            WordsListPresenterInput wordsListPresenterInput2;
            WordsCollectionKind wordsCollectionKind;
            String str;
            String str2;
            String str3;
            List<WordListItem> list;
            boolean z;
            long j;
            boolean hasWordsAvailableForPractice;
            WordsListPresenterInput wordsListPresenterInput3;
            WordsCollectionKind wordsCollectionKind2;
            List list2;
            LocalStorageInput localStorageInput;
            UserInput userInput;
            LocalStorageInput localStorageInput2;
            UserInput userInput2;
            WordsListPresenterInput wordsListPresenterInput4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsListPresenterInput = this.this$0.presenter;
                wordsListPresenterInput.presentStop();
                wordsListPresenterInput2 = this.this$0.presenter;
                wordsCollectionKind = this.this$0.wordsCollectionKind;
                str = this.this$0.packTitle;
                str2 = this.this$0.packIcon;
                str3 = this.this$0.packEmoji;
                list = this.this$0.wordsItems;
                z = this.this$0.practiceAvailable;
                j = this.this$0.secondsNextPractice;
                hasWordsAvailableForPractice = this.this$0.getHasWordsAvailableForPractice();
                wordsListPresenterInput2.presentWordItems(wordsCollectionKind, str, str2, str3, list, z, j, hasWordsAvailableForPractice);
                wordsListPresenterInput3 = this.this$0.presenter;
                wordsListPresenterInput3.presentLoaderState(false);
                wordsCollectionKind2 = this.this$0.wordsCollectionKind;
                if (wordsCollectionKind2 == WordsCollectionKind.IN_PROGRESS) {
                    list2 = this.this$0.wordsItems;
                    if (!list2.isEmpty()) {
                        localStorageInput = this.this$0.localStorage;
                        userInput = this.this$0.user;
                        if (!localStorageInput.getWordsListReviewButtonTooltipShown(userInput.getId())) {
                            localStorageInput2 = this.this$0.localStorage;
                            userInput2 = this.this$0.user;
                            localStorageInput2.setWordsListReviewButtonTooltipShown(userInput2.getId(), true);
                            wordsListPresenterInput4 = this.this$0.presenter;
                            wordsListPresenterInput4.presentWordsListReviewButtonTooltip();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
