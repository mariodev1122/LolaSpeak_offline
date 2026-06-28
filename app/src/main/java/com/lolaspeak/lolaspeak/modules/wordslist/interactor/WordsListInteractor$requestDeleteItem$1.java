package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$requestDeleteItem$1", f = "WordsListInteractor.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, 120, 127}, m = "invokeSuspend", n = {"itemToDelete", "$i$a$-let-WordsListInteractor$requestDeleteItem$1$1", "idToDelete", "itemToDelete", "$i$a$-let-WordsListInteractor$requestDeleteItem$1$1", "idToDelete", "itemToDelete", "result", "$i$a$-let-WordsListInteractor$requestDeleteItem$1$1", "idToDelete"}, s = {"L$1", "I$1", "I$2", "L$1", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class WordsListInteractor$requestDeleteItem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WordsListInteractor this$0;

    /* compiled from: WordsListInteractor.kt */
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
    WordsListInteractor$requestDeleteItem$1(WordsListInteractor wordsListInteractor, int i, Continuation<? super WordsListInteractor$requestDeleteItem$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsListInteractor;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsListInteractor$requestDeleteItem$1(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsListInteractor$requestDeleteItem$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f7, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r8, r11) != r0) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$requestDeleteItem$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
