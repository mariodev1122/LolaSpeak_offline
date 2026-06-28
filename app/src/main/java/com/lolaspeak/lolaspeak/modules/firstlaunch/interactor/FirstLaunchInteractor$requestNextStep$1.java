package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FirstLaunchInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$requestNextStep$1", f = "FirstLaunchInteractor.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchInteractor$requestNextStep$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FirstLaunchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchInteractor$requestNextStep$1(FirstLaunchInteractor firstLaunchInteractor, Continuation<? super FirstLaunchInteractor$requestNextStep$1> continuation) {
        super(2, continuation);
        this.this$0 = firstLaunchInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirstLaunchInteractor$requestNextStep$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirstLaunchInteractor$requestNextStep$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InternalAnalyticsInput internalAnalyticsInput;
        long j;
        List list;
        List list2;
        int i;
        String str;
        List<Integer> list3;
        List<Integer> list4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            internalAnalyticsInput = this.this$0.internalAnalytics;
            long currentTimeMillis = System.currentTimeMillis();
            j = this.this$0.startTimeMillis;
            long j2 = currentTimeMillis - j;
            list = this.this$0.selectedTopics;
            int size = list.size();
            list2 = this.this$0.selectedStruggles;
            int size2 = list2.size();
            i = this.this$0.completedStrugglesCount;
            str = this.this$0.username;
            list3 = this.this$0.selectedHows;
            list4 = this.this$0.selectedWhys;
            this.label = 1;
            if (internalAnalyticsInput.eventOnboardingFlowFinished(j2, size, size2, i, str, list3, list4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
