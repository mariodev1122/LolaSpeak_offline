package com.lolaspeak.lolaspeak.services.pronunciation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.share.internal.ShareInternalUtility;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PronunciationService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService", f = "PronunciationService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {88, 94}, m = "startServerSideRecognition", n = {"preparedFilepath", "target", "staging", "requestBody", "credential", "request", "okHttpClient", "type", "responseResult", "preparedFilepath", "target", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationService$startServerSideRecognition$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PronunciationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationService$startServerSideRecognition$1(PronunciationService pronunciationService, Continuation<? super PronunciationService$startServerSideRecognition$1> continuation) {
        super(continuation);
        this.this$0 = pronunciationService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startServerSideRecognition;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startServerSideRecognition = this.this$0.startServerSideRecognition(null, null, this);
        return startServerSideRecognition;
    }
}
