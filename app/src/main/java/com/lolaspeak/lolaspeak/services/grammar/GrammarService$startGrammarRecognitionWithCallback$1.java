package com.lolaspeak.lolaspeak.services.grammar;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrammarService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.grammar.GrammarService", f = "GrammarService.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {57, 62, 64, 68}, m = "startGrammarRecognitionWithCallback", n = {"filepath", "target", "goalText", "withNativeness", "isNewRecognition", "startTime", "filepath", "target", "goalText", "recognizeResponse", "withNativeness", "isNewRecognition", "startTime", "end_time", "recognitionDurationSeconds", "filepath", "target", "goalText", "recognizeResponse", "grammarResponse", "withNativeness", "isNewRecognition", "startTime", "end_time", "recognitionDurationSeconds", "filepath", "target", "goalText", "e", "withNativeness", "isNewRecognition"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "J$0", "J$1", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "J$0", "J$1", "F$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"}, v = 1)
/* loaded from: classes5.dex */
final class GrammarService$startGrammarRecognitionWithCallback$1 extends ContinuationImpl {
    float F$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrammarService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarService$startGrammarRecognitionWithCallback$1(GrammarService grammarService, Continuation<? super GrammarService$startGrammarRecognitionWithCallback$1> continuation) {
        super(continuation);
        this.this$0 = grammarService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startGrammarRecognitionWithCallback;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startGrammarRecognitionWithCallback = this.this$0.startGrammarRecognitionWithCallback(null, null, false, null, false, this);
        return startGrammarRecognitionWithCallback;
    }
}
