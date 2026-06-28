package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ChatMessageGenericViewHolder.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final class ChatMessageGenericViewHolder$bind$1$3$1$1 implements Function0<Unit> {
    final /* synthetic */ ChatMessageGenericViewHolder this$0;

    ChatMessageGenericViewHolder$bind$1$3$1$1(ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        this.this$0 = chatMessageGenericViewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ChatMessageAdapter chatMessageAdapter;
        this.this$0.playItemVideo();
        chatMessageAdapter = this.this$0.adapter;
        chatMessageAdapter.getOnAutoplayItemStarted().invoke();
    }
}
