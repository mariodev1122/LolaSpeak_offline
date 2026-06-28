package com.lolaspeak.lolaspeak.notifications;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ScheduledNotificationContentHelper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper", f = "ScheduledNotificationContentHelper.kt", i = {0, 0, 0, 0}, l = {104}, m = "getPracticeNotificationContent", n = {"context", "localStorage", "localizedContext", "daysAfterLastActivity"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class ScheduledNotificationContentHelper$getPracticeNotificationContent$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScheduledNotificationContentHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledNotificationContentHelper$getPracticeNotificationContent$1(ScheduledNotificationContentHelper scheduledNotificationContentHelper, Continuation<? super ScheduledNotificationContentHelper$getPracticeNotificationContent$1> continuation) {
        super(continuation);
        this.this$0 = scheduledNotificationContentHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPracticeNotificationContent(null, this);
    }
}
