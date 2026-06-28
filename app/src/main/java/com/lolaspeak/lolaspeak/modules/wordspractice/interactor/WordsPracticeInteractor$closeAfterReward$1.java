package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$closeAfterReward$1", f = "WordsPracticeInteractor.kt", i = {0}, l = {567}, m = "invokeSuspend", n = {"quality"}, s = {"F$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$closeAfterReward$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Integer> $completedIds;
    float F$0;
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$closeAfterReward$1(WordsPracticeInteractor wordsPracticeInteractor, List<Integer> list, Continuation<? super WordsPracticeInteractor$closeAfterReward$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
        this.$completedIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$closeAfterReward$1(this.this$0, this.$completedIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$closeAfterReward$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set;
        List list;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            set = this.this$0.correctAnswerIds;
            float size = set.size();
            list = this.this$0.practiceItems;
            float size2 = size / list.size();
            internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
            str = this.this$0.practiceSessionId;
            this.F$0 = size2;
            this.label = 1;
            if (internalAnalyticsV2Input.wordsFinish(str, size2, this.$completedIds, this) == coroutine_suspended) {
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
