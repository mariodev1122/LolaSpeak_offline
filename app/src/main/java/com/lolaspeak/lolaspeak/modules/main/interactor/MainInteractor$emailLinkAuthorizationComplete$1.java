package com.lolaspeak.lolaspeak.modules.main.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor", f = "MainInteractor.kt", i = {0, 1, 2, 3, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7}, l = {281, 285, 286, 291, 293, 304, 309, 312}, m = "emailLinkAuthorizationComplete", n = {"success", "success", "success", "success", "success", "subscriptionData", "successVideoUrl", "success", "isWebOrFamily", "webOrFamilyCongratulationShown", "subscriptionData", "success", "isWebOrFamily", "webOrFamilyCongratulationShown", "success"}, s = {"Z$0", "Z$0", "Z$0", "Z$0", "Z$0", "L$0", "L$1", "Z$0", "I$0", "Z$1", "L$0", "Z$0", "I$0", "Z$1", "Z$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$emailLinkAuthorizationComplete$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$emailLinkAuthorizationComplete$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$emailLinkAuthorizationComplete$1> continuation) {
        super(continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object emailLinkAuthorizationComplete;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        emailLinkAuthorizationComplete = this.this$0.emailLinkAuthorizationComplete(false, this);
        return emailLinkAuthorizationComplete;
    }
}
