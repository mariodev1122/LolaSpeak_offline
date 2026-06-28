package com.lolaspeak.lolaspeak.modules.firstlaunch.networking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FirstLaunchNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking", f = "FirstLaunchNetworking.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "getStruggles", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchNetworking$getStruggles$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FirstLaunchNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchNetworking$getStruggles$1(FirstLaunchNetworking firstLaunchNetworking, Continuation<? super FirstLaunchNetworking$getStruggles$1> continuation) {
        super(continuation);
        this.this$0 = firstLaunchNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getStruggles(this);
    }
}
