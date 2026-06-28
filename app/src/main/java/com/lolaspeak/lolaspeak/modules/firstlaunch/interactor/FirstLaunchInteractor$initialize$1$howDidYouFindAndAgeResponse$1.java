package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindAndAgeResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1", f = "FirstLaunchInteractor.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HowDidYouFindAndAgeResponse>, Object> {
    int label;
    final /* synthetic */ FirstLaunchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1(FirstLaunchInteractor firstLaunchInteractor, Continuation<? super FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = firstLaunchInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HowDidYouFindAndAgeResponse> continuation) {
        return ((FirstLaunchInteractor$initialize$1$howDidYouFindAndAgeResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FirstLaunchNetworkingInput firstLaunchNetworkingInput;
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
        firstLaunchNetworkingInput = this.this$0.networking;
        this.label = 1;
        Object howDidYouFindAndAge = firstLaunchNetworkingInput.getHowDidYouFindAndAge(this);
        return howDidYouFindAndAge == coroutine_suspended ? coroutine_suspended : howDidYouFindAndAge;
    }
}
