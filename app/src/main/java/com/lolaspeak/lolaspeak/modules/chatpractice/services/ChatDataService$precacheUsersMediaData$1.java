package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import io.sentry.SentryReplayEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatDataService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService", f = "ChatDataService.kt", i = {0, 0, 0, 0, 0, 0}, l = {176}, m = "precacheUsersMediaData", n = {"urls", "$this$forEach$iv", "element$iv", "url", "$i$f$forEach", "$i$a$-forEach-ChatDataService$precacheUsersMediaData$2"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class ChatDataService$precacheUsersMediaData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatDataService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatDataService$precacheUsersMediaData$1(ChatDataService chatDataService, Continuation<? super ChatDataService$precacheUsersMediaData$1> continuation) {
        super(continuation);
        this.this$0 = chatDataService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object precacheUsersMediaData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        precacheUsersMediaData = this.this$0.precacheUsersMediaData(null, this);
        return precacheUsersMediaData;
    }
}
