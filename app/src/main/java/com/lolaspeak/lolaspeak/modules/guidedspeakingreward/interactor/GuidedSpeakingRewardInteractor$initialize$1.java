package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor;

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: GuidedSpeakingRewardInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractor$initialize$1", f = "GuidedSpeakingRewardInteractor.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GuidedSpeakingRewardInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GuidedSpeakingRewardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GuidedSpeakingRewardInteractor$initialize$1(GuidedSpeakingRewardInteractor guidedSpeakingRewardInteractor, Continuation<? super GuidedSpeakingRewardInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = guidedSpeakingRewardInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GuidedSpeakingRewardInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GuidedSpeakingRewardInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GuidedSpeakingRewardPresenterInput guidedSpeakingRewardPresenterInput;
        int i;
        int i2;
        int i3;
        int i4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        guidedSpeakingRewardPresenterInput = this.this$0.presenter;
        i = this.this$0.score;
        i2 = this.this$0.phrasesCount;
        i3 = this.this$0.correctMeaning;
        i4 = this.this$0.correctGrammar;
        guidedSpeakingRewardPresenterInput.presentScore(i, i2, i3, i4);
        return Unit.INSTANCE;
    }
}
