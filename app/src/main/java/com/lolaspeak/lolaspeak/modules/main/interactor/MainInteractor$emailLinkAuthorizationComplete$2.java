package com.lolaspeak.lolaspeak.modules.main.interactor;

import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput;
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

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$emailLinkAuthorizationComplete$2", f = "MainInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$emailLinkAuthorizationComplete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$emailLinkAuthorizationComplete$2(MainInteractor mainInteractor, Continuation<? super MainInteractor$emailLinkAuthorizationComplete$2> continuation) {
        super(2, continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainInteractor$emailLinkAuthorizationComplete$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainInteractor$emailLinkAuthorizationComplete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MainPresenterInput mainPresenterInput;
        LocalStorageInput localStorageInput;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mainPresenterInput = this.this$0.presenter;
            localStorageInput = this.this$0.localStorage;
            String emailLinkAuthorization = localStorageInput.getEmailLinkAuthorization();
            Intrinsics.checkNotNullExpressionValue(emailLinkAuthorization, "getEmailLinkAuthorization(...)");
            mainPresenterInput.presentAuthorizedWithLink(emailLinkAuthorization);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
