package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsToLearnInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUpdateDataResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1", f = "WordsToLearnInteractor.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WordsUpdateDataResponse>, Object> {
    int label;
    final /* synthetic */ WordsToLearnInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1(WordsToLearnInteractor wordsToLearnInteractor, Continuation<? super WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsToLearnInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WordsUpdateDataResponse> continuation) {
        return ((WordsToLearnInteractor$initialize$1$result$wordsUpdateDataDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordsNetworkingInput wordsNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        wordsNetworkingInput = this.this$0.wordsNetworking;
        this.label = 1;
        Object wordsUpdateData = wordsNetworkingInput.getWordsUpdateData(this);
        return wordsUpdateData == coroutine_suspended ? coroutine_suspended : wordsUpdateData;
    }
}
