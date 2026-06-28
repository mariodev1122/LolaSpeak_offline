package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {TypedValues.AttributesType.TYPE_PATH_ROTATE, 331}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarSpeakingInteractor$sendUserAnswer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrammarSpeakingPhrase $task;
    int label;
    final /* synthetic */ GrammarSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarSpeakingInteractor$sendUserAnswer$1(GrammarSpeakingInteractor grammarSpeakingInteractor, GrammarSpeakingPhrase grammarSpeakingPhrase, Continuation<? super GrammarSpeakingInteractor$sendUserAnswer$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarSpeakingInteractor;
        this.$task = grammarSpeakingPhrase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarSpeakingInteractor$sendUserAnswer$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarSpeakingInteractor$sendUserAnswer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e2, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1.AnonymousClass2(r18.this$0, r18.$task, null), r18) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e4, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002f, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r18) == r1) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrammarSpeakingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1$2", f = "GrammarSpeakingInteractor.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {343, 344, 346}, m = "invokeSuspend", n = {"$this$withContext", "delayDeferred", "progressDeferred", "$this$withContext", "delayDeferred", "progressDeferred", "$this$withContext", "delayDeferred", "progressDeferred", "progressResponse"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrammarSpeakingPhrase $task;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ GrammarSpeakingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GrammarSpeakingInteractor grammarSpeakingInteractor, GrammarSpeakingPhrase grammarSpeakingPhrase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = grammarSpeakingInteractor;
            this.$task = grammarSpeakingPhrase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$task, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x00d8, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1.AnonymousClass2.AnonymousClass1(r12, r11.this$0, null), r11) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00a3, code lost:
        
            if (r12 == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 222
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* compiled from: GrammarSpeakingInteractor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1$2$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        /* renamed from: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ GrammarSpeakingProgressResponse $progressResponse;
            int label;
            final /* synthetic */ GrammarSpeakingInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(GrammarSpeakingProgressResponse grammarSpeakingProgressResponse, GrammarSpeakingInteractor grammarSpeakingInteractor, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$progressResponse = grammarSpeakingProgressResponse;
                this.this$0 = grammarSpeakingInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$progressResponse, this.this$0, continuation);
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
                GrammarSpeakingPhrase grammarSpeakingPhrase2;
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput6;
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput7;
                List list2;
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput8;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GrammarSpeakingProgressResponse grammarSpeakingProgressResponse = this.$progressResponse;
                if (grammarSpeakingProgressResponse != null) {
                    this.this$0.currentTask = grammarSpeakingProgressResponse.getNextAnswer();
                    if (this.$progressResponse.getCompleted()) {
                        grammarSpeakingPresenterInput8 = this.this$0.presenter;
                        grammarSpeakingPresenterInput8.presentFinishView();
                    } else {
                        GrammarSpeakingInteractor grammarSpeakingInteractor = this.this$0;
                        List<GrammarSpeakingPhrase> nextPhrases = this.$progressResponse.getNextPhrases();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(nextPhrases, 10));
                        Iterator<T> it = nextPhrases.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new GrammarSpeakingTaskItem((GrammarSpeakingPhrase) it.next()));
                        }
                        grammarSpeakingInteractor.taskItems = CollectionsKt.toMutableList((Collection) arrayList);
                        grammarSpeakingPhrase = this.this$0.currentTask;
                        if (grammarSpeakingPhrase != null) {
                            grammarSpeakingPresenterInput5 = this.this$0.presenter;
                            grammarSpeakingPhrase2 = this.this$0.currentTask;
                            Intrinsics.checkNotNull(grammarSpeakingPhrase2);
                            grammarSpeakingPresenterInput5.presentCurrentTask(grammarSpeakingPhrase2);
                            grammarSpeakingPresenterInput6 = this.this$0.presenter;
                            grammarSpeakingPresenterInput6.presentHintButtonState(true);
                        } else {
                            grammarSpeakingPresenterInput2 = this.this$0.presenter;
                            grammarSpeakingPresenterInput2.presentHintButtonState(false);
                        }
                        grammarSpeakingPresenterInput3 = this.this$0.presenter;
                        grammarSpeakingPresenterInput3.presentEmptyResult();
                        grammarSpeakingPresenterInput4 = this.this$0.presenter;
                        list = this.this$0.taskItems;
                        grammarSpeakingPresenterInput4.presentTaskItems(CollectionsKt.asReversedMutable(list));
                    }
                    grammarSpeakingPresenterInput7 = this.this$0.presenter;
                    list2 = this.this$0.taskItems;
                    grammarSpeakingPresenterInput7.presentProgressBarProgress(list2.size() + 1);
                }
                grammarSpeakingPresenterInput = this.this$0.presenter;
                grammarSpeakingPresenterInput.presentChatComponentReset();
                return Unit.INSTANCE;
            }
        }
    }
}
