package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ChatMessageGenericViewHolder.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final /* synthetic */ class ChatMessageGenericViewHolder$bind$1$4 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    ChatMessageGenericViewHolder$bind$1$4(Object obj) {
        super(1, obj, ChatMessageGenericViewHolder.class, "onPositionChanged", "onPositionChanged(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((ChatMessageGenericViewHolder) this.receiver).onPositionChanged(f);
    }
}
