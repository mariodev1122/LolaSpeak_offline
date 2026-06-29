package com.lolaspeak.lolaspeak;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Application.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.Application$initializeFCM$1", f = "Application.kt", i = {1}, l = {65, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT}, m = "invokeSuspend", n = {"token"}, s = {"L$0"}, v = 1)
/* loaded from: classes3.dex */
final class Application$initializeFCM$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    Application$initializeFCM$1(Continuation<? super Application$initializeFCM$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Application$initializeFCM$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Application$initializeFCM$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r1.registerFcmToken(new com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData(r6, null, 2, null), r5) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L22
            if (r1 == r2) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r5 = r5.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L61
            goto L61
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L61
            goto L3e
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.firebase.messaging.FirebaseMessaging r6 = com.google.firebase.messaging.FirebaseMessaging.getInstance()     // Catch: java.lang.Exception -> L61
            com.google.android.gms.tasks.Task r6 = r6.getToken()     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = "getToken(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)     // Catch: java.lang.Exception -> L61
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L61
            r5.label = r2     // Catch: java.lang.Exception -> L61
            java.lang.Object r6 = kotlinx.coroutines.tasks.TasksKt.await(r6, r1)     // Catch: java.lang.Exception -> L61
            if (r6 != r0) goto L3e
            goto L60
        L3e:
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.networking.NetworkApi r1 = com.lolaspeak.lolaspeak.networking.NetworkApi.INSTANCE     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.networking.NetworkApiService r1 = r1.getService()     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData r2 = new com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData     // Catch: java.lang.Exception -> L61
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Exception -> L61
            r4 = 0
            r2.<init>(r6, r4, r3, r4)     // Catch: java.lang.Exception -> L61
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L61
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L61
            r5.L$0 = r6     // Catch: java.lang.Exception -> L61
            r5.label = r3     // Catch: java.lang.Exception -> L61
            java.lang.Object r5 = r1.registerFcmToken(r2, r4)     // Catch: java.lang.Exception -> L61
            if (r5 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.Application$initializeFCM$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
