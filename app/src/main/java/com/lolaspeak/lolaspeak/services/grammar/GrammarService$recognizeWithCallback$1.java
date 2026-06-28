package com.lolaspeak.lolaspeak.services.grammar;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrammarService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.grammar.GrammarService$recognizeWithCallback$1", f = "GrammarService.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarService$recognizeWithCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filepath;
    final /* synthetic */ String $goalText;
    final /* synthetic */ boolean $isNewRecognition;
    final /* synthetic */ String $target;
    final /* synthetic */ boolean $withNativeness;
    int label;
    final /* synthetic */ GrammarService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarService$recognizeWithCallback$1(GrammarService grammarService, String str, String str2, boolean z, String str3, boolean z2, Continuation<? super GrammarService$recognizeWithCallback$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarService;
        this.$filepath = str;
        this.$target = str2;
        this.$withNativeness = z;
        this.$goalText = str3;
        this.$isNewRecognition = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarService$recognizeWithCallback$1(this.this$0, this.$filepath, this.$target, this.$withNativeness, this.$goalText, this.$isNewRecognition, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarService$recognizeWithCallback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startGrammarRecognitionWithCallback;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            startGrammarRecognitionWithCallback = this.this$0.startGrammarRecognitionWithCallback(this.$filepath, this.$target, this.$withNativeness, this.$goalText, this.$isNewRecognition, this);
            if (startGrammarRecognitionWithCallback == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
