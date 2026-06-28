package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor;

import androidx.media3.container.MdtaMetadataEntry;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: FavoritesAddInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$initialize$1", f = "FavoritesAddInteractor.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {LockFreeTaskQueueCore.FROZEN_SHIFT, 70, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, 144}, m = "invokeSuspend", n = {"sentenceToWordsResponse", "wordsData", "sortKind", "sentenceToWordsResponse", "wordsData", "sortKind", "sentenceToWordsResponse", "wordsData", "sortKind", "addedWordsListItems", "phraseLower", "mutablePhrase", "multiWordPhrases", "singleWords", "wordsToMap", "allRanges", "favoriteWordItems", "favoritesIndex"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FavoritesAddInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ FavoritesAddInteractor this$0;

    /* compiled from: FavoritesAddInteractor.kt */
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
    FavoritesAddInteractor$initialize$1(FavoritesAddInteractor favoritesAddInteractor, Continuation<? super FavoritesAddInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = favoritesAddInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavoritesAddInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FavoritesAddInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x00a6, code lost:
    
        if (r2 == r1) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0425, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$initialize$1.AnonymousClass5(r38.this$0, null), r38) != r1) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b7 A[LOOP:8: B:101:0x01b1->B:103:0x01b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0156 A[LOOP:0: B:19:0x0150->B:21:0x0156, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01ee A[LOOP:1: B:28:0x01e8->B:30:0x01ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03bd A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FavoritesAddInteractor.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"com/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractor$initialize$1$FoundRange", "", "start", "", "end", "item", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "<init>", "(IILcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;)V", "getStart", "()I", "getEnd", "getItem", "()Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "component1", "component2", "component3", "copy", "(IILcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;)Lcom/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractor$initialize$1$FoundRange;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FoundRange {
        private final int end;
        private final SentenceToWordsItem item;
        private final int start;

        public static /* synthetic */ FoundRange copy$default(FoundRange foundRange, int i, int i2, SentenceToWordsItem sentenceToWordsItem, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = foundRange.start;
            }
            if ((i3 & 2) != 0) {
                i2 = foundRange.end;
            }
            if ((i3 & 4) != 0) {
                sentenceToWordsItem = foundRange.item;
            }
            return foundRange.copy(i, i2, sentenceToWordsItem);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* renamed from: component3, reason: from getter */
        public final SentenceToWordsItem getItem() {
            return this.item;
        }

        public final FoundRange copy(int start, int end, SentenceToWordsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new FoundRange(start, end, item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FoundRange)) {
                return false;
            }
            FoundRange foundRange = (FoundRange) other;
            return this.start == foundRange.start && this.end == foundRange.end && Intrinsics.areEqual(this.item, foundRange.item);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + this.item.hashCode();
        }

        public String toString() {
            return "FoundRange(start=" + this.start + ", end=" + this.end + ", item=" + this.item + ")";
        }

        public FoundRange(int i, int i2, SentenceToWordsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.start = i;
            this.end = i2;
            this.item = item;
        }

        public final int getEnd() {
            return this.end;
        }

        public final SentenceToWordsItem getItem() {
            return this.item;
        }

        public final int getStart() {
            return this.start;
        }
    }

    /* compiled from: FavoritesAddInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$initialize$1$5", f = "FavoritesAddInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$initialize$1$5, reason: invalid class name */
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FavoritesAddInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(FavoritesAddInteractor favoritesAddInteractor, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = favoritesAddInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FavoritesAddPresenterInput favoritesAddPresenterInput;
            SentenceToWordsItem currentWordItem;
            FavoritesAddPresenterInput favoritesAddPresenterInput2;
            List<SentenceToWordsItem> list;
            LocalStorageInput localStorageInput;
            FavoritesAddPresenterInput favoritesAddPresenterInput3;
            String str;
            List<SelectableWordItem> list2;
            FavoritesAddPresenterInput favoritesAddPresenterInput4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                favoritesAddPresenterInput = this.this$0.presenter;
                currentWordItem = this.this$0.getCurrentWordItem();
                favoritesAddPresenterInput.presentAddRemoveButtons(currentWordItem != null && currentWordItem.isAdded());
                favoritesAddPresenterInput2 = this.this$0.presenter;
                list = this.this$0.wordItems;
                localStorageInput = this.this$0.localStorage;
                favoritesAddPresenterInput2.presentWords(list, true ^ Intrinsics.areEqual(localStorageInput.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE));
                favoritesAddPresenterInput3 = this.this$0.presenter;
                str = this.this$0.phraseText;
                list2 = this.this$0.selectableWordItems;
                favoritesAddPresenterInput3.presentPhraseText(str, list2);
                favoritesAddPresenterInput4 = this.this$0.presenter;
                favoritesAddPresenterInput4.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
