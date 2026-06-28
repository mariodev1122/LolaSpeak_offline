package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$sendFiveStarRateResult$1", f = "WordsInteractor.kt", i = {0}, l = {447}, m = "invokeSuspend", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$sendFiveStarRateResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $result;
    Object L$0;
    int label;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$sendFiveStarRateResult$1(WordsInteractor wordsInteractor, int i, Continuation<? super WordsInteractor$sendFiveStarRateResult$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsInteractor;
        this.$result = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsInteractor$sendFiveStarRateResult$1(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsInteractor$sendFiveStarRateResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        WordsNetworkingInput wordsNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            list = this.this$0.feedbackWords;
            UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData = new UnspeakableItemFeedbackRequestData(null, list, Boxing.boxInt(this.$result), BuildConfig.VERSION_NAME, "Lola Speak", null, 32, null);
            wordsNetworkingInput = this.this$0.wordsNetworking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(unspeakableItemFeedbackRequestData);
            this.label = 1;
            if (wordsNetworkingInput.sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData, this) == coroutine_suspended) {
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
