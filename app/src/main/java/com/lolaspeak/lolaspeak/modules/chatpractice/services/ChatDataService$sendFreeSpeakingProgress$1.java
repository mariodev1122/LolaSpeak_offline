package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatDataService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService", f = "ChatDataService.kt", i = {0, 1, 1, 1, 1, 1}, l = {411, 452}, m = "sendFreeSpeakingProgress", n = {"progressParams", "progressParams", "type", "messages", "message", "$i$a$-let-ChatDataService$sendFreeSpeakingProgress$3"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatDataService$sendFreeSpeakingProgress$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatDataService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatDataService$sendFreeSpeakingProgress$1(ChatDataService chatDataService, Continuation<? super ChatDataService$sendFreeSpeakingProgress$1> continuation) {
        super(continuation);
        this.this$0 = chatDataService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendFreeSpeakingProgress(null, this);
    }
}
