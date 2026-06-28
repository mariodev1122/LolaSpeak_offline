package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1", f = "StudyBuddyInteractor.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 4}, l = {450, 455, 464, 487, 492}, m = "invokeSuspend", n = {"wavData", "wavData", "cleanedRecognizedText", "wavData", "cleanedRecognizedText", "grammarResult", "wavData", "cleanedRecognizedText", "<unused var>"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$checkPhraseStep$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudyBuddyPhraseStep $phraseStep;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$checkPhraseStep$1(StudyBuddyInteractor studyBuddyInteractor, StudyBuddyPhraseStep studyBuddyPhraseStep, Continuation<? super StudyBuddyInteractor$checkPhraseStep$1> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
        this.$phraseStep = studyBuddyPhraseStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyBuddyInteractor$checkPhraseStep$1(this.this$0, this.$phraseStep, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$checkPhraseStep$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x014d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1.AnonymousClass2(r17.this$0, r17.$phraseStep, null), r17) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0173, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1.AnonymousClass4(r17.this$0, null), r17) != r2) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0121  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$1", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrammarResult $grammarResult;
        final /* synthetic */ StudyBuddyPhraseStep $phraseStep;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GrammarResult grammarResult, StudyBuddyInteractor studyBuddyInteractor, StudyBuddyPhraseStep studyBuddyPhraseStep, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$grammarResult = grammarResult;
            this.this$0 = studyBuddyInteractor;
            this.$phraseStep = studyBuddyPhraseStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$grammarResult, this.this$0, this.$phraseStep, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StudyBuddyConfig studyBuddyConfig;
            String str;
            StudyBuddyPresenterInput studyBuddyPresenterInput;
            String str2;
            Job launch$default;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            float similarity = this.$grammarResult.getSimilarity();
            studyBuddyConfig = this.this$0.studyBuddyConfig;
            boolean z = similarity >= studyBuddyConfig.getSimilaritySensitivity();
            boolean isCorrectGrammar = this.$grammarResult.isCorrectGrammar();
            if (!z || !isCorrectGrammar) {
                this.this$0.handleIncorrectPhraseAnswer(this.$phraseStep);
            } else {
                this.$phraseStep.setCorrect(true);
                StudyBuddyPhraseStep studyBuddyPhraseStep = this.$phraseStep;
                str = this.this$0.lastRecognizedText;
                studyBuddyPhraseStep.setAnswerText(str);
                studyBuddyPresenterInput = this.this$0.presenter;
                str2 = this.this$0.lastRecognizedText;
                studyBuddyPresenterInput.presentAnswerIsCorrect(str2);
                StudyBuddyInteractor studyBuddyInteractor = this.this$0;
                launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C00331(this.this$0, null), 2, null);
                studyBuddyInteractor.nextActionJob = launch$default;
            }
            return Unit.INSTANCE;
        }

        /* compiled from: StudyBuddyInteractor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$1$1", f = "StudyBuddyInteractor.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ StudyBuddyInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00331(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super C00331> continuation) {
                super(2, continuation);
                this.this$0 = studyBuddyInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00331(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.goToNexStep();
                return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$2", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StudyBuddyPhraseStep $phraseStep;
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(StudyBuddyInteractor studyBuddyInteractor, StudyBuddyPhraseStep studyBuddyPhraseStep, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = studyBuddyInteractor;
            this.$phraseStep = studyBuddyPhraseStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$phraseStep, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.handleIncorrectPhraseAnswer(this.$phraseStep);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$4", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkPhraseStep$1$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = studyBuddyInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StudyBuddyInteractor.startCurrentStep$default(this.this$0, false, 1, null);
            return Unit.INSTANCE;
        }
    }
}
