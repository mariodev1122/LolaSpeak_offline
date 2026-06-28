package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

/* compiled from: WordsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$requestDeleteItem$1$1$1", f = "WordsListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsListInteractor$requestDeleteItem$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ WordsListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsListInteractor$requestDeleteItem$1$1$1(WordsListInteractor wordsListInteractor, int i, Continuation<? super WordsListInteractor$requestDeleteItem$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsListInteractor;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsListInteractor$requestDeleteItem$1$1$1(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsListInteractor$requestDeleteItem$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        List list2;
        WordsListPresenterInput wordsListPresenterInput;
        WordsCollectionKind wordsCollectionKind;
        String str;
        String str2;
        String str3;
        List<WordListItem> list3;
        boolean z;
        long j;
        boolean hasWordsAvailableForPractice;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WordsListInteractor wordsListInteractor = this.this$0;
        list = wordsListInteractor.wordsItems;
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.remove(this.$position);
        List list4 = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(WordListItem.copy$default((WordListItem) it.next(), 0, null, 0, 0, false, null, null, null, false, false, null, false, false, 8191, null));
        }
        wordsListInteractor.wordsItems = arrayList;
        list2 = this.this$0.wordsItems;
        WordListItem wordListItem = (WordListItem) CollectionsKt.firstOrNull(list2);
        if (wordListItem != null) {
            wordListItem.setShowTopLine(true);
        }
        wordsListPresenterInput = this.this$0.presenter;
        wordsCollectionKind = this.this$0.wordsCollectionKind;
        str = this.this$0.packTitle;
        str2 = this.this$0.packIcon;
        str3 = this.this$0.packEmoji;
        list3 = this.this$0.wordsItems;
        z = this.this$0.practiceAvailable;
        j = this.this$0.secondsNextPractice;
        hasWordsAvailableForPractice = this.this$0.getHasWordsAvailableForPractice();
        wordsListPresenterInput.presentWordItems(wordsCollectionKind, str, str2, str3, list3, z, j, hasWordsAvailableForPractice);
        return Unit.INSTANCE;
    }
}
