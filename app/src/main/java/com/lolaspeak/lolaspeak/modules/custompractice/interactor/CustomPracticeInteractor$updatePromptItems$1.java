package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CustomPracticeInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor", f = "CustomPracticeInteractor.kt", i = {1}, l = {TypedValues.CycleType.TYPE_WAVE_OFFSET, 429}, m = "updatePromptItems", n = {"promptItemsData"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeInteractor$updatePromptItems$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeInteractor$updatePromptItems$1(CustomPracticeInteractor customPracticeInteractor, Continuation<? super CustomPracticeInteractor$updatePromptItems$1> continuation) {
        super(continuation);
        this.this$0 = customPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updatePromptItems;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updatePromptItems = this.this$0.updatePromptItems(this);
        return updatePromptItems;
    }
}
