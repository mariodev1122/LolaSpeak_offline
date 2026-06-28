package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FirstLaunchInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$notificationPermissionCompleted$1", f = "FirstLaunchInteractor.kt", i = {}, l = {560, 561}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchInteractor$notificationPermissionCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $granted;
    int label;
    final /* synthetic */ FirstLaunchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchInteractor$notificationPermissionCompleted$1(FirstLaunchInteractor firstLaunchInteractor, boolean z, Continuation<? super FirstLaunchInteractor$notificationPermissionCompleted$1> continuation) {
        super(2, continuation);
        this.this$0 = firstLaunchInteractor;
        this.$granted = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirstLaunchInteractor$notificationPermissionCompleted$1(this.this$0, this.$granted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirstLaunchInteractor$notificationPermissionCompleted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (r7.eventNotificationEnabled(r6.$granted, r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r7.saveNotifications(r1, r4.getDailyNotificationTime().toString(), r6) == r0) goto L15;
     */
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor.access$getNetworking$p(r7)
            boolean r1 = r6.$granted
            com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r4 = com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor.access$getLocalStorage$p(r4)
            com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime r4 = r4.getDailyNotificationTime()
            java.lang.String r4 = r4.toString()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r3
            java.lang.Object r7 = r7.saveNotifications(r1, r4, r5)
            if (r7 != r0) goto L43
            goto L56
        L43:
            com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor.access$getInternalAnalytics$p(r7)
            boolean r1 = r6.$granted
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r6 = r7.eventNotificationEnabled(r1, r3)
            if (r6 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$notificationPermissionCompleted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
