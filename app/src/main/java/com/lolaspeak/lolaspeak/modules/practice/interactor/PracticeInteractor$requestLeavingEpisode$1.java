package com.lolaspeak.lolaspeak.modules.practice.interactor;

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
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

/* compiled from: PracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$requestLeavingEpisode$1", f = "PracticeInteractor.kt", i = {0, 0, 0}, l = {463}, m = "invokeSuspend", n = {"it", "$i$a$-let-PracticeInteractor$requestLeavingEpisode$1$1", "completionRate"}, s = {"L$0", "I$0", "F$0"}, v = 1)
/* loaded from: classes5.dex */
final class PracticeInteractor$requestLeavingEpisode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ PracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PracticeInteractor$requestLeavingEpisode$1(PracticeInteractor practiceInteractor, Continuation<? super PracticeInteractor$requestLeavingEpisode$1> continuation) {
        super(2, continuation);
        this.this$0 = practiceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PracticeInteractor$requestLeavingEpisode$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PracticeInteractor$requestLeavingEpisode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EpisodeData episodeData;
        int i;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            episodeData = this.this$0.episode;
            if (episodeData != null) {
                PracticeInteractor practiceInteractor = this.this$0;
                i = practiceInteractor.progress;
                float duration = (i / 1000.0f) / episodeData.getDuration();
                internalAnalyticsV2Input = practiceInteractor.internalAnalyticsV2;
                str = practiceInteractor.practiceSessionId;
                this.L$0 = SpillingKt.nullOutSpilledVariable(episodeData);
                this.I$0 = 0;
                this.F$0 = duration;
                this.label = 1;
                if (internalAnalyticsV2Input.episodeClose(str, duration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
