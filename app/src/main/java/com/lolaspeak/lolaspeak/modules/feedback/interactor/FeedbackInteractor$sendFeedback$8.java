package com.lolaspeak.lolaspeak.modules.feedback.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FeedbackInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractor$sendFeedback$8", f = "FeedbackInteractor.kt", i = {0}, l = {263}, m = "invokeSuspend", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class FeedbackInteractor$sendFeedback$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $message;
    Object L$0;
    int label;
    final /* synthetic */ FeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackInteractor$sendFeedback$8(FeedbackInteractor feedbackInteractor, String str, Continuation<? super FeedbackInteractor$sendFeedback$8> continuation) {
        super(2, continuation);
        this.this$0 = feedbackInteractor;
        this.$message = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackInteractor$sendFeedback$8(this.this$0, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeedbackInteractor$sendFeedback$8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NewJourneyItemFeedback newJourneyItemFeedback;
        NewJourneyItemFeedback newJourneyItemFeedback2;
        NewJourneyItemFeedback newJourneyItemFeedback3;
        NewJourneyItemFeedback newJourneyItemFeedback4;
        NewJourneyItemFeedback newJourneyItemFeedback5;
        FeedbackNetworkingInput feedbackNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            newJourneyItemFeedback = this.this$0.newJourneyItemFeedback;
            int unitId = newJourneyItemFeedback.getUnitId();
            newJourneyItemFeedback2 = this.this$0.newJourneyItemFeedback;
            int itemId = newJourneyItemFeedback2.getItemId();
            String str = this.$message;
            if (str.length() == 0) {
                str = null;
            }
            String str2 = str;
            newJourneyItemFeedback3 = this.this$0.newJourneyItemFeedback;
            Integer boxInt = Boxing.boxInt(newJourneyItemFeedback3.getRate());
            newJourneyItemFeedback4 = this.this$0.newJourneyItemFeedback;
            int currentGlobalPosition = newJourneyItemFeedback4.getCurrentGlobalPosition();
            newJourneyItemFeedback5 = this.this$0.newJourneyItemFeedback;
            NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData = new NewJourneyItemFeedbackRequestData(unitId, itemId, str2, boxInt, currentGlobalPosition, newJourneyItemFeedback5.getEpisodeTips(), false, BuildConfig.VERSION_NAME, "Lola Speak", null, 512, null);
            feedbackNetworkingInput = this.this$0.feedbackNetworking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(newJourneyItemFeedbackRequestData);
            this.label = 1;
            if (feedbackNetworkingInput.sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData, this) == coroutine_suspended) {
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
