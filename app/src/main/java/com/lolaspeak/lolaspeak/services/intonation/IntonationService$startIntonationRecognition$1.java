package com.lolaspeak.lolaspeak.services.intonation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.share.internal.ShareInternalUtility;
import com.google.zxing.pdf417.PDF417Common;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: IntonationService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.intonation.IntonationService", f = "IntonationService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {81, 85, PDF417Common.MAX_ROWS_IN_BARCODE}, m = "startIntonationRecognition", n = {"preparedFilepath", "target", "staging", "requestBody", "credential", "request", "okHttpClient", "type", "resultFile", "sink", "preparedFilepath", "target", "staging", "requestBody", "credential", "request", "okHttpClient", "type", "preparedFilepath", "target", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class IntonationService$startIntonationRecognition$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IntonationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IntonationService$startIntonationRecognition$1(IntonationService intonationService, Continuation<? super IntonationService$startIntonationRecognition$1> continuation) {
        super(continuation);
        this.this$0 = intonationService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startIntonationRecognition;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startIntonationRecognition = this.this$0.startIntonationRecognition(null, null, this);
        return startIntonationRecognition;
    }
}
