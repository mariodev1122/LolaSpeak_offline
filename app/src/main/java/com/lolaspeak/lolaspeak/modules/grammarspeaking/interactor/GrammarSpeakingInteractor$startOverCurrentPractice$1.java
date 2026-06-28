package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$startOverCurrentPractice$1", f = "GrammarSpeakingInteractor.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarSpeakingInteractor$startOverCurrentPractice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GrammarSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarSpeakingInteractor$startOverCurrentPractice$1(GrammarSpeakingInteractor grammarSpeakingInteractor, Continuation<? super GrammarSpeakingInteractor$startOverCurrentPractice$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarSpeakingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarSpeakingInteractor$startOverCurrentPractice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarSpeakingInteractor$startOverCurrentPractice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrammarSpeakingNetworkingInput grammarSpeakingNetworkingInput;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            grammarSpeakingNetworkingInput = this.this$0.networking;
            i = this.this$0.grammarSpeakingId;
            this.label = 1;
            if (grammarSpeakingNetworkingInput.deleteGrammarSpeaking(i, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.startPractice();
        return Unit.INSTANCE;
    }
}
