package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatDataService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService", f = "ChatDataService.kt", i = {0}, l = {480}, m = "cacheFreeSpeakingHint", n = {"request"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatDataService$cacheFreeSpeakingHint$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatDataService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatDataService$cacheFreeSpeakingHint$1(ChatDataService chatDataService, Continuation<? super ChatDataService$cacheFreeSpeakingHint$1> continuation) {
        super(continuation);
        this.this$0 = chatDataService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cacheFreeSpeakingHint(null, this);
    }
}
