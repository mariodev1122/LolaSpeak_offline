package com.lolaspeak.lolaspeak.modules.getstarted.interactor;

import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GetStartedInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchEventResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1", f = "GetStartedInteractor.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InternalAnalytics.FirstLaunchEventResult>, Object> {
    int label;
    final /* synthetic */ GetStartedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1(GetStartedInteractor getStartedInteractor, Continuation<? super GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = getStartedInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InternalAnalytics.FirstLaunchEventResult> continuation) {
        return ((GetStartedInteractor$initialize$1$firstLaunchEventResultDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InternalAnalyticsInput internalAnalyticsInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        internalAnalyticsInput = this.this$0.internalAnalytics;
        this.label = 1;
        Object eventFirstLaunch = internalAnalyticsInput.eventFirstLaunch(this);
        return eventFirstLaunch == coroutine_suspended ? coroutine_suspended : eventFirstLaunch;
    }
}
