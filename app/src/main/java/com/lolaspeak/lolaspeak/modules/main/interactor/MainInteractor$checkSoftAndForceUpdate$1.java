package com.lolaspeak.lolaspeak.modules.main.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor", f = "MainInteractor.kt", i = {}, l = {115, 120}, m = "checkSoftAndForceUpdate", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$checkSoftAndForceUpdate$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$checkSoftAndForceUpdate$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$checkSoftAndForceUpdate$1> continuation) {
        super(continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkSoftAndForceUpdate;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkSoftAndForceUpdate = this.this$0.checkSoftAndForceUpdate(this);
        return checkSoftAndForceUpdate;
    }
}
