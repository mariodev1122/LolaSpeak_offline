package com.lolaspeak.lolaspeak.modules.chatpractice.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking", f = "ChatPracticeNetworking.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {163}, m = "saveChatPhraseProgress", n = {"requestParams", "audioPart", "videoPart", "previewPart", "intonationPart", "mediaTypeTextPlain", "gson", "paramsMap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeNetworking$saveChatPhraseProgress$1 extends ContinuationImpl {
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
    final /* synthetic */ ChatPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeNetworking$saveChatPhraseProgress$1(ChatPracticeNetworking chatPracticeNetworking, Continuation<? super ChatPracticeNetworking$saveChatPhraseProgress$1> continuation) {
        super(continuation);
        this.this$0 = chatPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveChatPhraseProgress(null, this);
    }
}
