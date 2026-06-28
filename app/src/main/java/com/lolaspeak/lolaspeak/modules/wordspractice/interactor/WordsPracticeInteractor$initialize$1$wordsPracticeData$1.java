package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$initialize$1$wordsPracticeData$1", f = "WordsPracticeInteractor.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$initialize$1$wordsPracticeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$initialize$1$wordsPracticeData$1(WordsPracticeInteractor wordsPracticeInteractor, Continuation<? super WordsPracticeInteractor$initialize$1$wordsPracticeData$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$initialize$1$wordsPracticeData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$initialize$1$wordsPracticeData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordsPracticeNetworkingInput wordsPracticeNetworkingInput;
        int i;
        WordsPracticeInteractor wordsPracticeInteractor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            WordsPracticeInteractor wordsPracticeInteractor2 = this.this$0;
            wordsPracticeNetworkingInput = wordsPracticeInteractor2.wordsPracticeNetworking;
            i = this.this$0.grammarTopicId;
            this.L$0 = wordsPracticeInteractor2;
            this.label = 1;
            Object generateAiGrammarSpeaking = wordsPracticeNetworkingInput.generateAiGrammarSpeaking(i, this);
            if (generateAiGrammarSpeaking == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = generateAiGrammarSpeaking;
            wordsPracticeInteractor = wordsPracticeInteractor2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wordsPracticeInteractor = (WordsPracticeInteractor) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        AiGenerateGrammarSpeakingResponse aiGenerateGrammarSpeakingResponse = (AiGenerateGrammarSpeakingResponse) obj;
        wordsPracticeInteractor.nextPractice = aiGenerateGrammarSpeakingResponse != null ? aiGenerateGrammarSpeakingResponse.getData() : null;
        return Unit.INSTANCE;
    }
}
