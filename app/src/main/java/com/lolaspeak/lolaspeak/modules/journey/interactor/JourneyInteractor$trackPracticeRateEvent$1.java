package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$trackPracticeRateEvent$1", f = "JourneyInteractor.kt", i = {}, l = {735}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$trackPracticeRateEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $rate;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$trackPracticeRateEvent$1(JourneyInteractor journeyInteractor, Integer num, Continuation<? super JourneyInteractor$trackPracticeRateEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
        this.$rate = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$trackPracticeRateEvent$1(this.this$0, this.$rate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$trackPracticeRateEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JourneyItem journeyItem;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        JourneyItem journeyItem2;
        JourneyItem journeyItem3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            journeyItem = this.this$0.lastOpenedJourneyItem;
            if (journeyItem != null) {
                internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
                PracticeRateSource practiceRateSource = PracticeRateSource.JOURNEY;
                Integer num = this.$rate;
                journeyItem2 = this.this$0.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem2);
                Integer boxInt = Boxing.boxInt(journeyItem2.getItemId());
                journeyItem3 = this.this$0.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem3);
                this.label = 1;
                if (internalAnalyticsV2Input.practiceRate(practiceRateSource, num, boxInt, journeyItem3.getType().name(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
