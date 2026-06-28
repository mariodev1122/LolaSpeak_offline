package com.lolaspeak.lolaspeak.services.texttospeech;

import com.facebook.share.internal.ShareInternalUtility;
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: TextToSpeechService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion", f = "TextToSpeechService.kt", i = {0, 0, 0, 0, 0}, l = {38}, m = "getAudioFile", n = {"context", "voice", "text", "fileName", "staging"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
/* loaded from: classes5.dex */
final class TextToSpeechService$Companion$getAudioFile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TextToSpeechService.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextToSpeechService$Companion$getAudioFile$1(TextToSpeechService.Companion companion, Continuation<? super TextToSpeechService$Companion$getAudioFile$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAudioFile(null, null, null, this);
    }
}
