package com.lolaspeak.lolaspeak.modules.main.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$playLoaderMessageAnimation$1", f = "MainInteractor.kt", i = {1}, l = {220, 224}, m = "invokeSuspend", n = {"message"}, s = {"L$1"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$playLoaderMessageAnimation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$playLoaderMessageAnimation$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$playLoaderMessageAnimation$1> continuation) {
        super(2, continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainInteractor$playLoaderMessageAnimation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainInteractor$playLoaderMessageAnimation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0034, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(500, r6) == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r6.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r6.L$0
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L1a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L37
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r3
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r7)
            if (r7 != r0) goto L37
            goto L6c
        L37:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$Companion r7 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.INSTANCE
            java.util.List r7 = r7.getLoaderMessages()
            java.util.Iterator r7 = r7.iterator()
            r1 = r7
        L42:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r1.next()
            java.lang.String r7 = (java.lang.String) r7
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r3 = r6.this$0
            com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput r3 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.access$getPresenter$p(r3)
            r3.presentLoaderMessage(r7)
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.L$0 = r1
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$1 = r7
            r6.label = r2
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r3)
            if (r7 != r0) goto L42
        L6c:
            return r0
        L6d:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r6 = r6.this$0
            com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput r6 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.access$getPresenter$p(r6)
            java.lang.String r7 = ""
            r6.presentLoaderMessage(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$playLoaderMessageAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
