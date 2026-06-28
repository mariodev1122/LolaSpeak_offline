package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddySynonym;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1", f = "StudyBuddyInteractor.kt", i = {0, 1, 2}, l = {388, 391, 438}, m = "invokeSuspend", n = {"wavData", "wavData", "<unused var>"}, s = {"L$0", "L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$checkWordStepWhisper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudyBuddyWordStep $wordStep;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$checkWordStepWhisper$1(StudyBuddyInteractor studyBuddyInteractor, StudyBuddyWordStep studyBuddyWordStep, Continuation<? super StudyBuddyInteractor$checkWordStepWhisper$1> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
        this.$wordStep = studyBuddyWordStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyBuddyInteractor$checkWordStepWhisper$1(this.this$0, this.$wordStep, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$checkWordStepWhisper$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1.AnonymousClass1(r10.$wordStep, r10.this$0, null), r10) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1.AnonymousClass3(r10.this$0, null), r10) != r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L38
            if (r1 == r4) goto L2c
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r10 = r10.L$0
            java.lang.Exception r10 = (java.lang.Exception) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lc7
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L23:
            java.lang.Object r1 = r10.L$0
            byte[] r1 = (byte[]) r1
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> La3
            goto Lc7
        L2c:
            java.lang.Object r1 = r10.L$1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r1 = (com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor) r1
            java.lang.Object r4 = r10.L$0
            byte[] r4 = (byte[]) r4
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> La3
            goto L62
        L38:
            kotlin.ResultKt.throwOnFailure(r11)
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r11 = r10.this$0     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType r11 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getAudioRecorderService$p(r11)     // Catch: java.lang.Exception -> La3
            byte[] r11 = r11.getWavData()     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r1 = r10.this$0     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType r6 = com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$getGrammarService$p(r1)     // Catch: java.lang.Exception -> La3
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Exception -> La3
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Exception -> La3
            r10.L$0 = r8     // Catch: java.lang.Exception -> La3
            r10.L$1 = r1     // Catch: java.lang.Exception -> La3
            r10.label = r4     // Catch: java.lang.Exception -> La3
            java.lang.Object r4 = r6.recognizeText(r11, r7)     // Catch: java.lang.Exception -> La3
            if (r4 != r0) goto L5f
            goto Lc6
        L5f:
            r9 = r4
            r4 = r11
            r11 = r9
        L62:
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = com.lolaspeak.lolaspeak.extensions.StringExtKt.getCleaned(r11)     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = com.lolaspeak.lolaspeak.extensions.StringExtKt.getNoPunctuation(r11)     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = com.lolaspeak.lolaspeak.extensions.StringExtKt.getNoLeadingArticles(r11)     // Catch: java.lang.Exception -> La3
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = r11.toLowerCase(r6)     // Catch: java.lang.Exception -> La3
            java.lang.String r6 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r6)     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.access$setLastRecognizedText$p(r1, r11)     // Catch: java.lang.Exception -> La3
            kotlinx.coroutines.MainCoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> La3
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1 r1 = new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r6 = r10.$wordStep     // Catch: java.lang.Exception -> La3
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r7 = r10.this$0     // Catch: java.lang.Exception -> La3
            r1.<init>(r6, r7, r5)     // Catch: java.lang.Exception -> La3
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Exception -> La3
            r6 = r10
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> La3
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Exception -> La3
            r10.L$0 = r4     // Catch: java.lang.Exception -> La3
            r10.L$1 = r5     // Catch: java.lang.Exception -> La3
            r10.label = r3     // Catch: java.lang.Exception -> La3
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r11, r1, r6)     // Catch: java.lang.Exception -> La3
            if (r10 != r0) goto Lc7
            goto Lc6
        La3:
            r11 = move-exception
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$3 r3 = new com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$3
            com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor r4 = r10.this$0
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.L$1 = r5
            r10.label = r2
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r10 != r0) goto Lc7
        Lc6:
            return r0
        Lc7:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StudyBuddyWordStep $wordStep;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StudyBuddyWordStep studyBuddyWordStep, StudyBuddyInteractor studyBuddyInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$wordStep = studyBuddyWordStep;
            this.this$0 = studyBuddyInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$wordStep, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object obj2;
            StudyBuddyPresenterInput studyBuddyPresenterInput;
            Job launch$default;
            String str2;
            StudyBuddyPresenterInput studyBuddyPresenterInput2;
            String str3;
            Job launch$default2;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String lowerCase = StringExtKt.getNoPunctuation(StringExtKt.getCleaned(this.$wordStep.getWord().getWord())).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = this.this$0.lastRecognizedText;
            if (Intrinsics.areEqual(lowerCase, str)) {
                this.$wordStep.setCorrect(true);
                StudyBuddyWordStep studyBuddyWordStep = this.$wordStep;
                studyBuddyWordStep.setAnswerText(studyBuddyWordStep.getWord().getWord());
                StudyBuddyWordStep studyBuddyWordStep2 = this.$wordStep;
                studyBuddyWordStep2.setAnswerId(studyBuddyWordStep2.getWord().getId());
            } else {
                List<StudyBuddySynonym> synonyms = this.$wordStep.getWord().getSynonyms();
                StudyBuddyInteractor studyBuddyInteractor = this.this$0;
                Iterator<T> it = synonyms.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    String lowerCase2 = StringExtKt.getNoPunctuation(StringExtKt.getCleaned(((StudyBuddySynonym) obj2).getWord())).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    str2 = studyBuddyInteractor.lastRecognizedText;
                    if (Intrinsics.areEqual(lowerCase2, str2)) {
                        break;
                    }
                }
                StudyBuddySynonym studyBuddySynonym = (StudyBuddySynonym) obj2;
                if (studyBuddySynonym != null) {
                    this.$wordStep.setCorrect(true);
                    this.$wordStep.setAnswerText(studyBuddySynonym.getWord());
                    this.$wordStep.setAnswerId(studyBuddySynonym.getId());
                } else {
                    this.$wordStep.setCorrect(false);
                    StudyBuddyWordStep studyBuddyWordStep3 = this.$wordStep;
                    studyBuddyWordStep3.setAnswerText(studyBuddyWordStep3.getWord().getWord());
                    StudyBuddyWordStep studyBuddyWordStep4 = this.$wordStep;
                    studyBuddyWordStep4.setAnswerId(studyBuddyWordStep4.getWord().getId());
                    studyBuddyPresenterInput = this.this$0.presenter;
                    studyBuddyPresenterInput.presentAnswerIsIncorrect("", false);
                    StudyBuddyInteractor studyBuddyInteractor2 = this.this$0;
                    launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.$wordStep, this.this$0, null), 2, null);
                    studyBuddyInteractor2.nextActionJob = launch$default;
                    return Unit.INSTANCE;
                }
            }
            studyBuddyPresenterInput2 = this.this$0.presenter;
            str3 = this.this$0.lastRecognizedText;
            studyBuddyPresenterInput2.presentAnswerIsCorrect(str3);
            StudyBuddyInteractor studyBuddyInteractor3 = this.this$0;
            launch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C00341(this.this$0, null), 2, null);
            studyBuddyInteractor3.nextActionJob = launch$default2;
            return Unit.INSTANCE;
        }

        /* compiled from: StudyBuddyInteractor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1$1", f = "StudyBuddyInteractor.kt", i = {}, l = {TypedValues.CycleType.TYPE_EASING}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ StudyBuddyInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.this$0 = studyBuddyInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00341(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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

        /* compiled from: StudyBuddyInteractor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1$2", f = "StudyBuddyInteractor.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$1$2, reason: invalid class name */
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ StudyBuddyWordStep $wordStep;
            int label;
            final /* synthetic */ StudyBuddyInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(StudyBuddyWordStep studyBuddyWordStep, StudyBuddyInteractor studyBuddyInteractor, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$wordStep = studyBuddyWordStep;
                this.this$0 = studyBuddyInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$wordStep, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StudyBuddyPresenterInput studyBuddyPresenterInput;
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
                if (this.$wordStep.getRepeatAfterError() < 1) {
                    studyBuddyPresenterInput = this.this$0.presenter;
                    studyBuddyPresenterInput.presentCorrectedWordAnswer(this.$wordStep);
                } else {
                    this.this$0.goToNexStep();
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: StudyBuddyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$3", f = "StudyBuddyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$checkWordStepWhisper$1$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ StudyBuddyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = studyBuddyInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
