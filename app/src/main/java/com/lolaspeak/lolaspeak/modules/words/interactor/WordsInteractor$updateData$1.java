package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput;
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

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateData$1", f = "WordsInteractor.kt", i = {1, 1, 1, 1, 1}, l = {113, 149}, m = "invokeSuspend", n = {"wordsData", "achievements", "categories", "userPacks", "isSubscribed"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$updateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$updateData$1(WordsInteractor wordsInteractor, Continuation<? super WordsInteractor$updateData$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsInteractor$updateData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsInteractor$updateData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateData$1.AnonymousClass2(r26.this$0, r14, r15, r16, null), r26) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01d3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0045, code lost:
    
        if (r2 == r1) goto L47;
     */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WordsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateData$1$2", f = "WordsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateData$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AchievementItem> $achievements;
        final /* synthetic */ List<WordsCategory> $categories;
        final /* synthetic */ List<WordsPack> $userPacks;
        int label;
        final /* synthetic */ WordsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WordsInteractor wordsInteractor, List<AchievementItem> list, List<WordsPack> list2, List<WordsCategory> list3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = wordsInteractor;
            this.$achievements = list;
            this.$userPacks = list2;
            this.$categories = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$achievements, this.$userPacks, this.$categories, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WordsPresenterInput wordsPresenterInput;
            WordsPresenterInput wordsPresenterInput2;
            WordsPresenterInput wordsPresenterInput3;
            boolean z;
            WordsPresenterInput wordsPresenterInput4;
            LocalStorageInput localStorageInput;
            UserInput userInput;
            WordsPresenterInput wordsPresenterInput5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wordsPresenterInput = this.this$0.presenter;
                wordsPresenterInput.presentAchievements(this.$achievements);
                this.this$0.presentMyWordsScreen();
                wordsPresenterInput2 = this.this$0.presenter;
                wordsPresenterInput2.presentUserPacks(this.$userPacks);
                wordsPresenterInput3 = this.this$0.presenter;
                wordsPresenterInput3.presentWordsCategories(this.$categories);
                z = this.this$0.isVocabularyTestCompleted;
                if (!z) {
                    localStorageInput = this.this$0.localStorage;
                    userInput = this.this$0.user;
                    if (!localStorageInput.getIsVocabularyTestStarted(userInput.getId())) {
                        wordsPresenterInput5 = this.this$0.presenter;
                        wordsPresenterInput5.presentVocabularyTestInvitation(true);
                        wordsPresenterInput4 = this.this$0.presenter;
                        wordsPresenterInput4.presentLoaderState(false);
                        return Unit.INSTANCE;
                    }
                }
                this.this$0.showTooltips();
                wordsPresenterInput4 = this.this$0.presenter;
                wordsPresenterInput4.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
