package com.lolaspeak.lolaspeak.modules.speak.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SpeakNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworking", f = "SpeakNetworking.kt", i = {}, l = {9}, m = "getSpeakData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class SpeakNetworking$getSpeakData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SpeakNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakNetworking$getSpeakData$1(SpeakNetworking speakNetworking, Continuation<? super SpeakNetworking$getSpeakData$1> continuation) {
        super(continuation);
        this.this$0 = speakNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSpeakData(this);
    }
}
