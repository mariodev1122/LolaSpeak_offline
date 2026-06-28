package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import androidx.media3.extractor.ts.TsExtractor;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrammarSpeakingInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1", f = "GrammarSpeakingInteractor.kt", i = {2, 3}, l = {125, 127, TsExtractor.TS_STREAM_TYPE_E_AC3, 146}, m = "invokeSuspend", n = {"compareResult", "<unused var>"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class GrammarSpeakingInteractor$startServiceForContentType$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrammarSpeakingPhrase $task;
    Object L$0;
    int label;
    final /* synthetic */ GrammarSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarSpeakingInteractor$startServiceForContentType$1(GrammarSpeakingInteractor grammarSpeakingInteractor, GrammarSpeakingPhrase grammarSpeakingPhrase, Continuation<? super GrammarSpeakingInteractor$startServiceForContentType$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarSpeakingInteractor;
        this.$task = grammarSpeakingPhrase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarSpeakingInteractor$startServiceForContentType$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarSpeakingInteractor$startServiceForContentType$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bc, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1.AnonymousClass1(r10.this$0, null), r10) != r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dd, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1.AnonymousClass3(r10.this$0, null), r10) != r0) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrammarSpeakingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GrammarSpeakingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GrammarSpeakingInteractor grammarSpeakingInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = grammarSpeakingInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
            String str;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput2;
            String str2;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                i = this.this$0.currentQualityFromService;
                boolean z = i == 100;
                if (z) {
                    grammarSpeakingPresenterInput3 = this.this$0.presenter;
                    grammarSpeakingPresenterInput3.presentCongratulation();
                }
                grammarSpeakingPresenterInput = this.this$0.presenter;
                str = this.this$0.recognizedText;
                grammarSpeakingPresenterInput.presentTaskResult(str, z);
                grammarSpeakingPresenterInput2 = this.this$0.presenter;
                str2 = this.this$0.recordedAudioPath;
                grammarSpeakingPresenterInput2.presentUserAudioPreview(str2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: GrammarSpeakingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1$3", f = "GrammarSpeakingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startServiceForContentType$1$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GrammarSpeakingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(GrammarSpeakingInteractor grammarSpeakingInteractor, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = grammarSpeakingInteractor;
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
            RecognizerInput recognizerInput;
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                recognizerInput = this.this$0.recognizer;
                recognizerInput.cancel();
                grammarSpeakingPresenterInput = this.this$0.presenter;
                grammarSpeakingPresenterInput.presentRecognitionError();
                this.this$0.cancelUserAnswer();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
