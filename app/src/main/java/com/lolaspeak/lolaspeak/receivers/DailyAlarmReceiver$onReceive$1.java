package com.lolaspeak.lolaspeak.receivers;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DailyAlarmReceiver.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.receivers.DailyAlarmReceiver$onReceive$1", f = "DailyAlarmReceiver.kt", i = {0, 1, 2}, l = {17, 20, 23}, m = "invokeSuspend", n = {"alarmType", "alarmType", "alarmType"}, s = {"I$0", "I$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class DailyAlarmReceiver$onReceive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Intent $intent;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailyAlarmReceiver$onReceive$1(Intent intent, Context context, Continuation<? super DailyAlarmReceiver$onReceive$1> continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyAlarmReceiver$onReceive$1(this.$intent, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DailyAlarmReceiver$onReceive$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0085  */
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            int r0 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L69
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            int r0 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L25:
            int r0 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L80
        L2b:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.Intent r7 = r6.$intent
            java.lang.String r1 = "alarm_type"
            r5 = 0
            int r7 = r7.getIntExtra(r1, r5)
            switch(r7) {
                case 100: goto L6c;
                case 101: goto L55;
                case 102: goto L3e;
                default: goto L3a;
            }
        L3a:
            r0 = 0
            r2 = r7
            r7 = r0
            goto L83
        L3e:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper r1 = com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.INSTANCE
            android.content.Context r2 = r6.$context
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.I$0 = r7
            r6.label = r3
            java.lang.Object r1 = r1.getFreezeNotificationContent(r2, r4)
            if (r1 != r0) goto L50
            goto L7d
        L50:
            r0 = r7
            r7 = r1
        L52:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent r7 = (com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent) r7
            goto L82
        L55:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper r1 = com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.INSTANCE
            android.content.Context r3 = r6.$context
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.I$0 = r7
            r6.label = r2
            java.lang.Object r1 = r1.getStreakNotificationContent(r3, r4)
            if (r1 != r0) goto L67
            goto L7d
        L67:
            r0 = r7
            r7 = r1
        L69:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent r7 = (com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent) r7
            goto L82
        L6c:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper r1 = com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.INSTANCE
            android.content.Context r2 = r6.$context
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.I$0 = r7
            r6.label = r4
            java.lang.Object r1 = r1.getPracticeNotificationContent(r2, r3)
            if (r1 != r0) goto L7e
        L7d:
            return r0
        L7e:
            r0 = r7
            r7 = r1
        L80:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent r7 = (com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent) r7
        L82:
            r2 = r0
        L83:
            if (r7 == 0) goto L96
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper r0 = com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper.INSTANCE
            android.content.Context r1 = r6.$context
            java.lang.String r3 = r7.getTitle()
            java.lang.String r4 = r7.getText()
            java.lang.String r5 = "lola.lola.local"
            r0.sendNotification(r1, r2, r3, r4, r5)
        L96:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.receivers.DailyAlarmReceiver$onReceive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
