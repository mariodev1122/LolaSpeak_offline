package com.lolaspeak.lolaspeak.modules.custompractice.networking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CustomPracticeNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking", f = "CustomPracticeNetworking.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "getLastGeneratedAiContent", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeNetworking$getLastGeneratedAiContent$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomPracticeNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeNetworking$getLastGeneratedAiContent$1(CustomPracticeNetworking customPracticeNetworking, Continuation<? super CustomPracticeNetworking$getLastGeneratedAiContent$1> continuation) {
        super(continuation);
        this.this$0 = customPracticeNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getLastGeneratedAiContent(this);
    }
}
