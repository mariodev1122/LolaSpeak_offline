package com.lolaspeak.lolaspeak.modules.chatpractice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking", f = "ChatPracticeNetworking.kt", i = {0, 0}, l = {327}, m = "freeSpeakingHint", n = {"request", "isUserGenerated"}, s = {"L$0", "Z$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeNetworking$freeSpeakingHint$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeNetworking$freeSpeakingHint$1(ChatPracticeNetworking chatPracticeNetworking, Continuation<? super ChatPracticeNetworking$freeSpeakingHint$1> continuation) {
        super(continuation);
        this.this$0 = chatPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.freeSpeakingHint(null, false, this);
    }
}
