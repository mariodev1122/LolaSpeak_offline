package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyData;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateAllJourneyItems$8", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$updateAllJourneyItems$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JourneyData $journeyData;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$updateAllJourneyItems$8(JourneyData journeyData, JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$updateAllJourneyItems$8> continuation) {
        super(2, continuation);
        this.$journeyData = journeyData;
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$updateAllJourneyItems$8(this.$journeyData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$updateAllJourneyItems$8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        JourneyPresenterInput journeyPresenterInput;
        JourneyPresenterInput journeyPresenterInput2;
        String str;
        JourneyPresenterInput journeyPresenterInput3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$journeyData.getCongratulationNeeded()) {
            this.this$0.showUnitCompletedCongratulation(this.$journeyData.getUnitsPassedCount(), false, 0, "", "", 0);
        } else {
            z = this.this$0.isJourneyScreenVisible;
            if (z) {
                this.this$0.checkNewAchievements();
            }
        }
        journeyPresenterInput = this.this$0.presenter;
        journeyPresenterInput.presentStreakButton(this.$journeyData.getStreaksCount(), this.$journeyData.getStreakActivated());
        journeyPresenterInput2 = this.this$0.presenter;
        str = this.this$0.currentSectionName;
        journeyPresenterInput2.presentCurrentSectionName(str);
        this.this$0.showJourneyItems();
        journeyPresenterInput3 = this.this$0.presenter;
        journeyPresenterInput3.presentLoaderState(false);
        return Unit.INSTANCE;
    }
}
