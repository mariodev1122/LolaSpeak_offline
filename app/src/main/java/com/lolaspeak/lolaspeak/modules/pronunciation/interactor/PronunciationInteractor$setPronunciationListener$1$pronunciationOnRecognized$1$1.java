package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1", f = "PronunciationInteractor.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PronunciationProgressRequestData $it;
    int label;
    final /* synthetic */ PronunciationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1(PronunciationInteractor pronunciationInteractor, PronunciationProgressRequestData pronunciationProgressRequestData, Continuation<? super PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationInteractor;
        this.$it = pronunciationProgressRequestData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InternalAnalyticsInput internalAnalyticsInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            internalAnalyticsInput = this.this$0.internalAnalytics;
            this.label = 1;
            if (internalAnalyticsInput.eventPhraseFinished(this.$it.getQuality(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
