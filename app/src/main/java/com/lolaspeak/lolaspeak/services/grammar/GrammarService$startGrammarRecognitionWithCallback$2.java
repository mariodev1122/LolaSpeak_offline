package com.lolaspeak.lolaspeak.services.grammar;

import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.grammar.GrammarService$startGrammarRecognitionWithCallback$2", f = "GrammarService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarService$startGrammarRecognitionWithCallback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrammarResult $grammarResponse;
    final /* synthetic */ float $recognitionDurationSeconds;
    final /* synthetic */ String $recognizeResponse;
    int label;
    final /* synthetic */ GrammarService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarService$startGrammarRecognitionWithCallback$2(GrammarService grammarService, String str, GrammarResult grammarResult, float f, Continuation<? super GrammarService$startGrammarRecognitionWithCallback$2> continuation) {
        super(2, continuation);
        this.this$0 = grammarService;
        this.$recognizeResponse = str;
        this.$grammarResponse = grammarResult;
        this.$recognitionDurationSeconds = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarService$startGrammarRecognitionWithCallback$2(this.this$0, this.$recognizeResponse, this.$grammarResponse, this.$recognitionDurationSeconds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarService$startGrammarRecognitionWithCallback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrammarServiceType.GrammarListener grammarListener;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            grammarListener = this.this$0.listener;
            if (grammarListener == null) {
                return null;
            }
            grammarListener.onRecognized(this.$recognizeResponse, this.$grammarResponse, this.$recognitionDurationSeconds);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
