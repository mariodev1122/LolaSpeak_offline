package com.lolaspeak.lolaspeak.modules.familyplanadd.interactor;

import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FamilyPlanAddInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractor$requestAddAccount$1", f = "FamilyPlanAddInteractor.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FamilyPlanAddInteractor$requestAddAccount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ FamilyPlanAddInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FamilyPlanAddInteractor$requestAddAccount$1(FamilyPlanAddInteractor familyPlanAddInteractor, String str, Continuation<? super FamilyPlanAddInteractor$requestAddAccount$1> continuation) {
        super(2, continuation);
        this.this$0 = familyPlanAddInteractor;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyPlanAddInteractor$requestAddAccount$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyPlanAddInteractor$requestAddAccount$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        FamilyPlanAddNetworkingInput familyPlanAddNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            atomicBoolean = this.this$0.requestInProgress;
            atomicBoolean.set(true);
            familyPlanAddNetworkingInput = this.this$0.networking;
            this.label = 1;
            if (familyPlanAddNetworkingInput.addFamilyPlanAccount(new FamilyPlanAccountRequest(this.$email), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.close();
        return Unit.INSTANCE;
    }
}
