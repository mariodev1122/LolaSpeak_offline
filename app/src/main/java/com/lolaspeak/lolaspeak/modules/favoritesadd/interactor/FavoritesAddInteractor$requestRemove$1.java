package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FavoritesAddInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1", f = "FavoritesAddInteractor.kt", i = {0, 1, 2, 2, 2, 3, 3, 3}, l = {289, 293, 307, TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {"itemToRemove", "itemToRemove", "itemToRemove", "result", "success", "itemToRemove", "result", "success"}, s = {"L$0", "L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FavoritesAddInteractor$requestRemove$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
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
    FavoritesAddInteractor$requestRemove$1(FavoritesAddInteractor favoritesAddInteractor, Continuation<? super FavoritesAddInteractor$requestRemove$1> continuation) {
        super(2, continuation);
        this.this$0 = favoritesAddInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavoritesAddInteractor$requestRemove$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FavoritesAddInteractor$requestRemove$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0113, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1.AnonymousClass2(r10.this$0, null), r10) == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        if (r11 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r11 == r0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FavoritesAddInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1$1", f = "FavoritesAddInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SentenceToWordsItem $itemToRemove;
        int label;
        final /* synthetic */ FavoritesAddInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FavoritesAddInteractor favoritesAddInteractor, SentenceToWordsItem sentenceToWordsItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = favoritesAddInteractor;
            this.$itemToRemove = sentenceToWordsItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$itemToRemove, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            FavoritesAddPresenterInput favoritesAddPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                list = this.this$0.wordItems;
                SentenceToWordsItem sentenceToWordsItem = this.$itemToRemove;
                FavoritesAddInteractor favoritesAddInteractor = this.this$0;
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SentenceToWordsItem sentenceToWordsItem2 = (SentenceToWordsItem) obj2;
                    if (sentenceToWordsItem2.getId() == sentenceToWordsItem.getId()) {
                        sentenceToWordsItem2.setAdded(false);
                        favoritesAddPresenterInput = favoritesAddInteractor.presenter;
                        favoritesAddPresenterInput.presentWordCard(i, false);
                    }
                    i = i2;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: FavoritesAddInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1$2", f = "FavoritesAddInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$requestRemove$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FavoritesAddInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FavoritesAddInteractor favoritesAddInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = favoritesAddInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FavoritesAddPresenterInput favoritesAddPresenterInput;
            SentenceToWordsItem currentWordItem;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                favoritesAddPresenterInput = this.this$0.presenter;
                currentWordItem = this.this$0.getCurrentWordItem();
                boolean z = false;
                if (currentWordItem != null && currentWordItem.isAdded()) {
                    z = true;
                }
                favoritesAddPresenterInput.presentAddRemoveButtons(z);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
