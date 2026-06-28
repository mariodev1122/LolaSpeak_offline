package com.lolaspeak.lolaspeak.modules.feedback.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FeedbackInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractor$sendFeedback$3", f = "FeedbackInteractor.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FeedbackInteractor$sendFeedback$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $message;
    final /* synthetic */ FeedbackEmoji $selectedReaction;
    int label;
    final /* synthetic */ FeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackInteractor$sendFeedback$3(FeedbackInteractor feedbackInteractor, String str, FeedbackEmoji feedbackEmoji, Continuation<? super FeedbackInteractor$sendFeedback$3> continuation) {
        super(2, continuation);
        this.this$0 = feedbackInteractor;
        this.$message = str;
        this.$selectedReaction = feedbackEmoji;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackInteractor$sendFeedback$3(this.this$0, this.$message, this.$selectedReaction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeedbackInteractor$sendFeedback$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FeedbackNetworkingInput feedbackNetworkingInput;
        Integer num;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            feedbackNetworkingInput = this.this$0.feedbackNetworking;
            num = this.this$0.chatId;
            int intValue = num.intValue();
            String str2 = this.$message;
            FeedbackEmoji feedbackEmoji = this.$selectedReaction;
            Integer boxInt = feedbackEmoji != null ? Boxing.boxInt(feedbackEmoji.getValue()) : null;
            str = this.this$0.englishLevel;
            this.label = 1;
            if (feedbackNetworkingInput.sendChatFeedback(new ChatFeedbackRequestData(intValue, str2, boxInt, str, BuildConfig.VERSION_NAME, "Lola Speak", null, 64, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
