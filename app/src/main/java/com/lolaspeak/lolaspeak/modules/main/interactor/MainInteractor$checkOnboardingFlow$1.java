package com.lolaspeak.lolaspeak.modules.main.interactor;

import androidx.media3.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor", f = "MainInteractor.kt", i = {0, 1, 1, 1, 1, 2, 3, 4}, l = {157, 170, 180, PsExtractor.PRIVATE_STREAM_1, 197}, m = "checkOnboardingFlow", n = {"onboardingStartScreen", "onboardingStartScreen", "subscriptionSource", "isSubscribed", "isFamilyMember", "onboardingStartScreen", "onboardingStartScreen", "onboardingStartScreen"}, s = {"L$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$checkOnboardingFlow$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$checkOnboardingFlow$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$checkOnboardingFlow$1> continuation) {
        super(continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkOnboardingFlow;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkOnboardingFlow = this.this$0.checkOnboardingFlow(null, this);
        return checkOnboardingFlow;
    }
}
