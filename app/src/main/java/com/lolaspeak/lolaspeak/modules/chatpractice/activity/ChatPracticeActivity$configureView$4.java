package com.lolaspeak.lolaspeak.modules.chatpractice.activity;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPracticeActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final /* synthetic */ class ChatPracticeActivity$configureView$4 extends FunctionReferenceImpl implements Function2<Integer, MessageViewState, Unit> {
    ChatPracticeActivity$configureView$4(Object obj) {
        super(2, obj, ChatPracticeActivity.class, "onAnimationCompleted", "onAnimationCompleted(ILcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, MessageViewState messageViewState) {
        invoke(num.intValue(), messageViewState);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, MessageViewState p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((ChatPracticeActivity) this.receiver).onAnimationCompleted(i, p1);
    }
}
