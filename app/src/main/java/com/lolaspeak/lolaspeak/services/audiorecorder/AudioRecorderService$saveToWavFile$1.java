package com.lolaspeak.lolaspeak.services.audiorecorder;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AudioRecorderService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService", f = "AudioRecorderService.kt", i = {}, l = {193}, m = "saveToWavFile", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class AudioRecorderService$saveToWavFile$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AudioRecorderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AudioRecorderService$saveToWavFile$1(AudioRecorderService audioRecorderService, Continuation<? super AudioRecorderService$saveToWavFile$1> continuation) {
        super(continuation);
        this.this$0 = audioRecorderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveToWavFile(this);
    }
}
