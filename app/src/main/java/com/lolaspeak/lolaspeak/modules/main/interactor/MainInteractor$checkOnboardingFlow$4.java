package com.lolaspeak.lolaspeak.modules.main.interactor;

import com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen;
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkOnboardingFlow$4", f = "MainInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$checkOnboardingFlow$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OnboardingStartScreen $onboardingStartScreen;
    int label;
    final /* synthetic */ MainInteractor this$0;

    /* compiled from: MainInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OnboardingStartScreen.values().length];
            try {
                iArr[OnboardingStartScreen.GET_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingStartScreen.LANGUAGES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$checkOnboardingFlow$4(MainInteractor mainInteractor, OnboardingStartScreen onboardingStartScreen, Continuation<? super MainInteractor$checkOnboardingFlow$4> continuation) {
        super(2, continuation);
        this.this$0 = mainInteractor;
        this.$onboardingStartScreen = onboardingStartScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainInteractor$checkOnboardingFlow$4(this.this$0, this.$onboardingStartScreen, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainInteractor$checkOnboardingFlow$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MainPresenterInput mainPresenterInput;
        MainPresenterInput mainPresenterInput2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.stopLoaderAnimation();
        int i = WhenMappings.$EnumSwitchMapping$0[this.$onboardingStartScreen.ordinal()];
        if (i == 1) {
            mainPresenterInput = this.this$0.presenter;
            mainPresenterInput.presentGetStartedActivity();
        } else if (i == 2) {
            mainPresenterInput2 = this.this$0.presenter;
            mainPresenterInput2.presentLanguageActivity();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
