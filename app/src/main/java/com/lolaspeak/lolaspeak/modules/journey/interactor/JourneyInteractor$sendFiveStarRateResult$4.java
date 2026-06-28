package com.lolaspeak.lolaspeak.modules.journey.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$sendFiveStarRateResult$4", f = "JourneyInteractor.kt", i = {0}, l = {TypedValues.TransitionType.TYPE_DURATION}, m = "invokeSuspend", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$sendFiveStarRateResult$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $result;
    Object L$0;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$sendFiveStarRateResult$4(JourneyInteractor journeyInteractor, int i, Continuation<? super JourneyInteractor$sendFiveStarRateResult$4> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
        this.$result = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$sendFiveStarRateResult$4(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$sendFiveStarRateResult$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JourneyItem journeyItem;
        JourneyItem journeyItem2;
        JourneyNetworkingInput journeyNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            journeyItem = this.this$0.lastOpenedJourneyItem;
            Intrinsics.checkNotNull(journeyItem);
            int unitId = journeyItem.getUnitId();
            journeyItem2 = this.this$0.lastOpenedJourneyItem;
            Intrinsics.checkNotNull(journeyItem2);
            JourneyItemFeedbackRequestData journeyItemFeedbackRequestData = new JourneyItemFeedbackRequestData(unitId, journeyItem2.getType().getAnalyticsValue(), this.$result, BuildConfig.VERSION_NAME, "Lola Speak", null, 32, null);
            journeyNetworkingInput = this.this$0.journeyNetworking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(journeyItemFeedbackRequestData);
            this.label = 1;
            if (journeyNetworkingInput.sendJourneyItemFeedback(journeyItemFeedbackRequestData, this) == coroutine_suspended) {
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
