package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrammarSpeakingInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startPractice$1", f = "GrammarSpeakingInteractor.kt", i = {3}, l = {164, 166, 174, 182}, m = "invokeSuspend", n = {"grammarSpeakingResponse"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class GrammarSpeakingInteractor$startPractice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ GrammarSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarSpeakingInteractor$startPractice$1(GrammarSpeakingInteractor grammarSpeakingInteractor, Continuation<? super GrammarSpeakingInteractor$startPractice$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarSpeakingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarSpeakingInteractor$startPractice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarSpeakingInteractor$startPractice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00f4, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startPractice$1.AnonymousClass1(r8.this$0, r9, null), r8) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if (r9.postGrammarHistory(new com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest(r5, r6, com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType.SPEAKING), r8) == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startPractice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrammarSpeakingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startPractice$1$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startPractice$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrammarSpeakingResponse $grammarSpeakingResponse;
        int label;
        final /* synthetic */ GrammarSpeakingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GrammarSpeakingInteractor grammarSpeakingInteractor, GrammarSpeakingResponse grammarSpeakingResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = grammarSpeakingInteractor;
            this.$grammarSpeakingResponse = grammarSpeakingResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$grammarSpeakingResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
            GrammarSpeakingPhrase grammarSpeakingPhrase;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput2;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput3;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput4;
            List list;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput5;
            List list2;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput6;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput7;
            Integer num;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput8;
            GrammarSpeakingPhrase grammarSpeakingPhrase2;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput9;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput10;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput11;
            GrammarSpeakingPhrase grammarSpeakingPhrase3;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput12;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                grammarSpeakingPresenterInput = this.this$0.presenter;
                grammarSpeakingPresenterInput.presentProgressBarTotal(this.$grammarSpeakingResponse.getTotalPhrasesCount());
                GrammarSpeakingInteractor grammarSpeakingInteractor = this.this$0;
                List<GrammarSpeakingPhrase> phrases = this.$grammarSpeakingResponse.getPhrases();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(phrases, 10));
                Iterator<T> it = phrases.iterator();
                while (it.hasNext()) {
                    arrayList.add(new GrammarSpeakingTaskItem((GrammarSpeakingPhrase) it.next()));
                }
                grammarSpeakingInteractor.taskItems = CollectionsKt.toMutableList((Collection) arrayList);
                grammarSpeakingPhrase = this.this$0.currentTask;
                if (grammarSpeakingPhrase != null) {
                    grammarSpeakingPresenterInput11 = this.this$0.presenter;
                    grammarSpeakingPhrase3 = this.this$0.currentTask;
                    Intrinsics.checkNotNull(grammarSpeakingPhrase3);
                    grammarSpeakingPresenterInput11.presentCurrentTask(grammarSpeakingPhrase3);
                    grammarSpeakingPresenterInput12 = this.this$0.presenter;
                    grammarSpeakingPresenterInput12.presentHintButtonState(true);
                } else {
                    grammarSpeakingPresenterInput2 = this.this$0.presenter;
                    grammarSpeakingPresenterInput2.presentHintButtonState(false);
                }
                grammarSpeakingPresenterInput3 = this.this$0.presenter;
                grammarSpeakingPresenterInput3.presentEmptyResult();
                grammarSpeakingPresenterInput4 = this.this$0.presenter;
                list = this.this$0.taskItems;
                grammarSpeakingPresenterInput4.presentTaskItems(CollectionsKt.asReversedMutable(list));
                grammarSpeakingPresenterInput5 = this.this$0.presenter;
                list2 = this.this$0.taskItems;
                grammarSpeakingPresenterInput5.presentProgressBarProgress(list2.size() + 1);
                if (this.$grammarSpeakingResponse.getStarted()) {
                    grammarSpeakingPhrase2 = this.this$0.currentTask;
                    if (grammarSpeakingPhrase2 == null) {
                        grammarSpeakingPresenterInput10 = this.this$0.presenter;
                        grammarSpeakingPresenterInput10.presentTryAgainView();
                    } else {
                        grammarSpeakingPresenterInput9 = this.this$0.presenter;
                        grammarSpeakingPresenterInput9.presentStartOverView();
                    }
                } else {
                    grammarSpeakingPresenterInput6 = this.this$0.presenter;
                    grammarSpeakingPresenterInput6.presentUserInputControlsView();
                }
                grammarSpeakingPresenterInput7 = this.this$0.presenter;
                num = this.this$0.theoryId;
                grammarSpeakingPresenterInput7.presentTheoryButtonState(num != null);
                grammarSpeakingPresenterInput8 = this.this$0.presenter;
                grammarSpeakingPresenterInput8.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
