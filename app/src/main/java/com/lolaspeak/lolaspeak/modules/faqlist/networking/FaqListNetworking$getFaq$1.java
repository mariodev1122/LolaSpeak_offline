package com.lolaspeak.lolaspeak.modules.faqlist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FaqListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworking", f = "FaqListNetworking.kt", i = {}, l = {9}, m = "getFaq", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FaqListNetworking$getFaq$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FaqListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaqListNetworking$getFaq$1(FaqListNetworking faqListNetworking, Continuation<? super FaqListNetworking$getFaq$1> continuation) {
        super(continuation);
        this.this$0 = faqListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getFaq(this);
    }
}
