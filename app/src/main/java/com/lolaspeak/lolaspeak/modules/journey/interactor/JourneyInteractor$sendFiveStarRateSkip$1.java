package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$sendFiveStarRateSkip$1", f = "JourneyInteractor.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$sendFiveStarRateSkip$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$sendFiveStarRateSkip$1(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$sendFiveStarRateSkip$1> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$sendFiveStarRateSkip$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$sendFiveStarRateSkip$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JourneyItem journeyItem;
        JourneyItem journeyItem2;
        JourneyItem journeyItem3;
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
            int itemId = journeyItem2.getItemId();
            journeyItem3 = this.this$0.lastOpenedJourneyItem;
            Intrinsics.checkNotNull(journeyItem3);
            NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData = new NewJourneyItemFeedbackRequestData(unitId, itemId, null, null, -1, journeyItem3.getType() == JourneyItemType.TIPS, true, BuildConfig.VERSION_NAME, "Lola Speak", null, 512, null);
            journeyNetworkingInput = this.this$0.journeyNetworking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(newJourneyItemFeedbackRequestData);
            this.label = 1;
            if (journeyNetworkingInput.sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData, this) == coroutine_suspended) {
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
