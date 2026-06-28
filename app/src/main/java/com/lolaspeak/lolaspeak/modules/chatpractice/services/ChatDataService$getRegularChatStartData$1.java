package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import androidx.media3.container.MdtaMetadataEntry;
import io.sentry.SentryReplayEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatDataService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService", f = "ChatDataService.kt", i = {1, 1, 1}, l = {69, MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, m = "getRegularChatStartData", n = {"chatDetails", "userPhrases", "urls"}, s = {"L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class ChatDataService$getRegularChatStartData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatDataService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatDataService$getRegularChatStartData$1(ChatDataService chatDataService, Continuation<? super ChatDataService$getRegularChatStartData$1> continuation) {
        super(continuation);
        this.this$0 = chatDataService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getRegularChatStartData(this);
    }
}
