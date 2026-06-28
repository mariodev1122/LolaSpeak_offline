package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$requestNextStep$4", f = "FirstLaunchInteractor.kt", i = {}, l = {TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchInteractor$requestNextStep$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FirstLaunchPageType $currentScreen;
    int label;
    final /* synthetic */ FirstLaunchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchInteractor$requestNextStep$4(FirstLaunchInteractor firstLaunchInteractor, FirstLaunchPageType firstLaunchPageType, Continuation<? super FirstLaunchInteractor$requestNextStep$4> continuation) {
        super(2, continuation);
        this.this$0 = firstLaunchInteractor;
        this.$currentScreen = firstLaunchPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirstLaunchInteractor$requestNextStep$4(this.this$0, this.$currentScreen, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirstLaunchInteractor$requestNextStep$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set;
        Set set2;
        int i;
        Set set3;
        FirstLaunchNetworkingInput firstLaunchNetworkingInput;
        int i2;
        List list;
        Object obj2;
        MixpanelAnalyticsInput mixpanelAnalyticsInput;
        int i3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            set = this.this$0.skippableSteps;
            set.add(this.$currentScreen);
            set2 = this.this$0.skippableStepsAnswered;
            set2.remove(this.$currentScreen);
            i = this.this$0.ageId;
            if (i != -1) {
                set3 = this.this$0.skippableStepsAnswered;
                set3.add(this.$currentScreen);
                firstLaunchNetworkingInput = this.this$0.networking;
                i2 = this.this$0.ageId;
                this.label = 1;
                if (firstLaunchNetworkingInput.saveAge(i2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        list = this.this$0.ageItems;
        FirstLaunchInteractor firstLaunchInteractor = this.this$0;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            int id = ((HowDidYouFindAndAgeResponse.Item) obj2).getId();
            i3 = firstLaunchInteractor.ageId;
            if (id == i3) {
                break;
            }
        }
        HowDidYouFindAndAgeResponse.Item item = (HowDidYouFindAndAgeResponse.Item) obj2;
        if (item != null) {
            mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
            mixpanelAnalyticsInput.FIRST_LAUNCH_AGE_SELECTED(item.getId(), item.getTitle());
        }
        return Unit.INSTANCE;
    }
}
