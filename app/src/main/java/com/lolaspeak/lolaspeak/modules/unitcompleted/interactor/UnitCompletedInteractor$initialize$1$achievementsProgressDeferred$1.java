package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor;

import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UnitCompletedInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1", f = "UnitCompletedInteractor.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AchievementsProgressData>, Object> {
    int label;
    final /* synthetic */ UnitCompletedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1(UnitCompletedInteractor unitCompletedInteractor, Continuation<? super UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = unitCompletedInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AchievementsProgressData> continuation) {
        return ((UnitCompletedInteractor$initialize$1$achievementsProgressDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProfileNetworkingInput profileNetworkingInput;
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
        profileNetworkingInput = this.this$0.profileNetworking;
        this.label = 1;
        Object achievementsProgress = profileNetworkingInput.getAchievementsProgress(this);
        return achievementsProgress == coroutine_suspended ? coroutine_suspended : achievementsProgress;
    }
}
