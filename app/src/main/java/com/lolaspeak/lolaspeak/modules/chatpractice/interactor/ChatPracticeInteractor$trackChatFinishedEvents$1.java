package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor", f = "ChatPracticeInteractor.kt", i = {}, l = {1223, 1227, 1229}, m = "trackChatFinishedEvents", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$trackChatFinishedEvents$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$trackChatFinishedEvents$1(ChatPracticeInteractor chatPracticeInteractor, Continuation<? super ChatPracticeInteractor$trackChatFinishedEvents$1> continuation) {
        super(continuation);
        this.this$0 = chatPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object trackChatFinishedEvents;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        trackChatFinishedEvents = this.this$0.trackChatFinishedEvents(this);
        return trackChatFinishedEvents;
    }
}
