package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrammarSpeakingProgressResponse>, Object> {
    final /* synthetic */ GrammarSpeakingPhrase $task;
    int label;
    final /* synthetic */ GrammarSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1(GrammarSpeakingInteractor grammarSpeakingInteractor, GrammarSpeakingPhrase grammarSpeakingPhrase, Continuation<? super GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarSpeakingInteractor;
        this.$task = grammarSpeakingPhrase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrammarSpeakingProgressResponse> continuation) {
        return ((GrammarSpeakingInteractor$sendUserAnswer$1$2$progressDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrammarSpeakingNetworkingInput grammarSpeakingNetworkingInput;
        String str;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        grammarSpeakingNetworkingInput = this.this$0.networking;
        int id = this.$task.getId();
        str = this.this$0.recognizedText;
        i = this.this$0.currentQualityFromService;
        this.label = 1;
        Object postGrammarSpeakingProgress = grammarSpeakingNetworkingInput.postGrammarSpeakingProgress(id, new GrammarSpeakingProgressRequest(str, i), this);
        return postGrammarSpeakingProgress == coroutine_suspended ? coroutine_suspended : postGrammarSpeakingProgress;
    }
}
