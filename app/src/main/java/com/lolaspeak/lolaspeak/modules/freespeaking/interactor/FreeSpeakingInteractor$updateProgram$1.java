package com.lolaspeak.lolaspeak.modules.freespeaking.interactor;

import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FreeSpeakingInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor", f = "FreeSpeakingInteractor.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, 117, 169}, m = "updateProgram", n = {"responseDeferred", "subscriptionDataDeferred", "responseDeferred", "subscriptionDataDeferred", "type", "responseDeferred", "subscriptionDataDeferred", "type", "subscriptionData", "flatItems", "currentItem", "scrollingParams", "currentItemIndex"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FreeSpeakingInteractor$updateProgram$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FreeSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeSpeakingInteractor$updateProgram$1(FreeSpeakingInteractor freeSpeakingInteractor, Continuation<? super FreeSpeakingInteractor$updateProgram$1> continuation) {
        super(continuation);
        this.this$0 = freeSpeakingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateProgram;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateProgram = this.this$0.updateProgram(this);
        return updateProgram;
    }
}
