package com.lolaspeak.lolaspeak.services.linking;

import com.facebook.share.internal.ShareInternalUtility;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LinkingService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.linking.LinkingService", f = "LinkingService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {73, 77}, m = "startLinkingRecognition", n = {"preparedFilepath", "staging", "requestBody", "credential", "request", "okHttpClient", "type", "responseResult", "preparedFilepath", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class LinkingService$startLinkingRecognition$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LinkingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LinkingService$startLinkingRecognition$1(LinkingService linkingService, Continuation<? super LinkingService$startLinkingRecognition$1> continuation) {
        super(continuation);
        this.this$0 = linkingService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startLinkingRecognition;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startLinkingRecognition = this.this$0.startLinkingRecognition(null, this);
        return startLinkingRecognition;
    }
}
