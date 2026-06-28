package com.lolaspeak.lolaspeak.modules.feedback.interactor;

import android.os.Build;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FeedbackInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractor$sendFeedback$5", f = "FeedbackInteractor.kt", i = {0, 0}, l = {191}, m = "invokeSuspend", n = {"feedbackData", "rate"}, s = {"L$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FeedbackInteractor$sendFeedback$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $message;
    final /* synthetic */ FeedbackEmoji $selectedReaction;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ FeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackInteractor$sendFeedback$5(FeedbackEmoji feedbackEmoji, FeedbackInteractor feedbackInteractor, String str, Continuation<? super FeedbackInteractor$sendFeedback$5> continuation) {
        super(2, continuation);
        this.$selectedReaction = feedbackEmoji;
        this.this$0 = feedbackInteractor;
        this.$message = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackInteractor$sendFeedback$5(this.$selectedReaction, this.this$0, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeedbackInteractor$sendFeedback$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        UniversalFeedbackNetworkingInput universalFeedbackNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FeedbackEmoji feedbackEmoji = this.$selectedReaction;
            int value = feedbackEmoji != null ? (feedbackEmoji.getValue() * 2) + 1 : 0;
            List emptyList = CollectionsKt.emptyList();
            String str = Build.MANUFACTURER + " " + Build.MODEL;
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            String feedbackKind = FeedbackKind.UNSPEAKABLE.toString();
            num = this.this$0.contentId;
            UniversalFeedbackRequestData universalFeedbackRequestData = new UniversalFeedbackRequestData(emptyList, this.$message, value, num != null ? num.intValue() : 0, null, RELEASE, BuildConfig.VERSION_NAME, str, feedbackKind, null, 512, null);
            universalFeedbackNetworkingInput = this.this$0.universalFeedbackNetworking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(universalFeedbackRequestData);
            this.I$0 = value;
            this.label = 1;
            if (universalFeedbackNetworkingInput.sendFeedback(universalFeedbackRequestData, this) == coroutine_suspended) {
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
