package com.lolaspeak.lolaspeak.modules.estimatedresults.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EstimatedResultsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractor$trackOnboardingFinishedEvent$1", f = "EstimatedResultsInteractor.kt", i = {0}, l = {58}, m = "invokeSuspend", n = {"onboardingTime"}, s = {"F$0"}, v = 1)
/* loaded from: classes5.dex */
final class EstimatedResultsInteractor$trackOnboardingFinishedEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    int label;
    final /* synthetic */ EstimatedResultsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EstimatedResultsInteractor$trackOnboardingFinishedEvent$1(EstimatedResultsInteractor estimatedResultsInteractor, Continuation<? super EstimatedResultsInteractor$trackOnboardingFinishedEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = estimatedResultsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EstimatedResultsInteractor$trackOnboardingFinishedEvent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EstimatedResultsInteractor$trackOnboardingFinishedEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalStorageInput localStorageInput;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        float f;
        String str;
        Integer num;
        String str2;
        PracticeGoal practiceGoal;
        LocalStorageInput localStorageInput2;
        LocalStorageInput localStorageInput3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long currentTimeMillis = System.currentTimeMillis();
            localStorageInput = this.this$0.localStorage;
            float lastLaunchTimeMillis = (currentTimeMillis - localStorageInput.getLastLaunchTimeMillis()) / 1000.0f;
            internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
            f = this.this$0.engagementRate;
            str = this.this$0.age;
            num = this.this$0.how;
            str2 = this.this$0.userLevel;
            practiceGoal = this.this$0.practiceGoal;
            int minutesPerDay = practiceGoal.getMinutesPerDay();
            localStorageInput2 = this.this$0.localStorage;
            boolean notificationIsEnabled = localStorageInput2.getNotificationIsEnabled();
            localStorageInput3 = this.this$0.localStorage;
            String currentLanguage = localStorageInput3.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            this.F$0 = lastLaunchTimeMillis;
            this.label = 1;
            if (internalAnalyticsV2Input.onboardingFinished(lastLaunchTimeMillis, f, str, num, str2, minutesPerDay, notificationIsEnabled, currentLanguage, this) == coroutine_suspended) {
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
