package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput;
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

/* compiled from: WordsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor$sendFiveStarRateResult$1", f = "WordsListInteractor.kt", i = {0}, l = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, m = "invokeSuspend", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsListInteractor$sendFiveStarRateResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $result;
    Object L$0;
    int label;
    final /* synthetic */ WordsListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsListInteractor$sendFiveStarRateResult$1(WordsListInteractor wordsListInteractor, int i, Continuation<? super WordsListInteractor$sendFiveStarRateResult$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsListInteractor;
        this.$result = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsListInteractor$sendFiveStarRateResult$1(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsListInteractor$sendFiveStarRateResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        List list;
        WordsListNetworkingInput wordsListNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            num = this.this$0.feedbackPackId;
            list = this.this$0.feedbackWords;
            UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData = new UnspeakableItemFeedbackRequestData(num, list, Boxing.boxInt(this.$result), BuildConfig.VERSION_NAME, "Lola Speak", null, 32, null);
            wordsListNetworkingInput = this.this$0.networking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(unspeakableItemFeedbackRequestData);
            this.label = 1;
            if (wordsListNetworkingInput.sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData, this) == coroutine_suspended) {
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
