package com.lolaspeak.lolaspeak.modules.main.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$2", f = "MainInteractor.kt", i = {0, 0}, l = {128}, m = "invokeSuspend", n = {"updateStatus", "currentVersion"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$checkSoftAndForceUpdate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$checkSoftAndForceUpdate$2(MainInteractor mainInteractor, Continuation<? super MainInteractor$checkSoftAndForceUpdate$2> continuation) {
        super(2, continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainInteractor$checkSoftAndForceUpdate$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainInteractor$checkSoftAndForceUpdate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RemoteConfigServiceInput remoteConfigServiceInput;
        Object updateStatusChecked;
        MainPresenterInput mainPresenterInput;
        MainPresenterInput mainPresenterInput2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            remoteConfigServiceInput = this.this$0.remoteConfigService;
            UpdateStatus updateStatus = remoteConfigServiceInput.getUpdateStatus();
            if (updateStatus.getMinimalVersion() > UpdateStatus.INSTANCE.getAppVersionFromString(BuildConfig.VERSION_NAME)) {
                mainPresenterInput2 = this.this$0.presenter;
                mainPresenterInput2.presentMinimalVersionAlert();
            } else if (updateStatus.getNewestVersion() > UpdateStatus.INSTANCE.getAppVersionFromString(BuildConfig.VERSION_NAME)) {
                mainPresenterInput = this.this$0.presenter;
                mainPresenterInput.presentNewestVersionAlert();
            } else {
                this.L$0 = SpillingKt.nullOutSpilledVariable(updateStatus);
                this.L$1 = SpillingKt.nullOutSpilledVariable(BuildConfig.VERSION_NAME);
                this.label = 1;
                updateStatusChecked = this.this$0.updateStatusChecked(this);
                if (updateStatusChecked == coroutine_suspended) {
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
