package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsToLearnInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1", f = "WordsToLearnInteractor.kt", i = {0, 0, 0, 1, 1, 1, 2, 3, 3, 4, 5, 6, 6}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE, 56, 58, 63, 72, 74, 84}, m = "invokeSuspend", n = {"$this$launch", "resultDeferred", "wordsUpdateDataDeferred", "$this$launch", "resultDeferred", "wordsUpdateDataDeferred", "$this$launch", "$this$launch", "result", "$this$launch", "$this$launch", "$this$launch", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$0", "L$0", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$initialize$1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WordsToLearnInteractor$initialize$1 wordsToLearnInteractor$initialize$1 = new WordsToLearnInteractor$initialize$1(this.this$0, continuation);
        wordsToLearnInteractor$initialize$1.L$0 = obj;
        return wordsToLearnInteractor$initialize$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsToLearnInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0214, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1.AnonymousClass2(r12.this$0, null), r12) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013e, code lost:
    
        if (r13 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
    
        if (r13 != r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fb, code lost:
    
        if (r13 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0178, code lost:
    
        if (r13 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019b, code lost:
    
        if (r13 == r0) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsToLearnInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1$2", f = "WordsToLearnInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordsToLearnInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = wordsToLearnInteractor;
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
            WordsToLearnPresenterInput wordsToLearnPresenterInput;
            int i;
            WordsToLearnPresenterInput wordsToLearnPresenterInput2;
            List list;
            WordsToLearnPresenterInput wordsToLearnPresenterInput3;
            List<WordsToLearnItem> list2;
            LocalStorageInput localStorageInput;
            UserInput userInput;
            LocalStorageInput localStorageInput2;
            UserInput userInput2;
            LocalStorageInput localStorageInput3;
            WordsToLearnPresenterInput wordsToLearnPresenterInput4;
            WordsToLearnPresenterInput wordsToLearnPresenterInput5;
            int i2;
            WordsToLearnPresenterInput wordsToLearnPresenterInput6;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsToLearnPresenterInput = this.this$0.presenter;
                i = this.this$0.desiredWordsCount;
                wordsToLearnPresenterInput.presentTotalWordsCount(i);
                wordsToLearnPresenterInput2 = this.this$0.presenter;
                wordsToLearnPresenterInput2.presentSelectedWordsCount(0);
                list = this.this$0.wordsToLearn;
                if (list.isEmpty()) {
                    i2 = this.this$0.aiContentId;
                    if (i2 == 0) {
                        wordsToLearnPresenterInput6 = this.this$0.presenter;
                        wordsToLearnPresenterInput6.presentNoMoreWordsModal();
                    } else {
                        this.this$0.requestToClose();
                    }
                } else {
                    wordsToLearnPresenterInput3 = this.this$0.presenter;
                    list2 = this.this$0.wordsToLearn;
                    wordsToLearnPresenterInput3.presentWordsToLearn(list2);
                    localStorageInput = this.this$0.localStorage;
                    userInput = this.this$0.user;
                    if (!localStorageInput.getWordsToLearnTooltipsShown(userInput.getId())) {
                        localStorageInput2 = this.this$0.localStorage;
                        userInput2 = this.this$0.user;
                        localStorageInput2.setWordsToLearnTooltipsShown(userInput2.getId(), true);
                        localStorageInput3 = this.this$0.localStorage;
                        boolean z = !Intrinsics.areEqual(localStorageInput3.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
                        wordsToLearnPresenterInput4 = this.this$0.presenter;
                        wordsToLearnPresenterInput4.presentWordsToLearnTooltips(z);
                    }
                }
                wordsToLearnPresenterInput5 = this.this$0.presenter;
                wordsToLearnPresenterInput5.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
