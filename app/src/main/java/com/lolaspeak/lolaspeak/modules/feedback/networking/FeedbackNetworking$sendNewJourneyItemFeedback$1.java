package com.lolaspeak.lolaspeak.modules.feedback.networking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FeedbackNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking", f = "FeedbackNetworking.kt", i = {0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX}, m = "sendNewJourneyItemFeedback", n = {"body"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class FeedbackNetworking$sendNewJourneyItemFeedback$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeedbackNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackNetworking$sendNewJourneyItemFeedback$1(FeedbackNetworking feedbackNetworking, Continuation<? super FeedbackNetworking$sendNewJourneyItemFeedback$1> continuation) {
        super(continuation);
        this.this$0 = feedbackNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendNewJourneyItemFeedback(null, this);
    }
}
