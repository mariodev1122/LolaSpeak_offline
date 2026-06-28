package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: TaskCompletedNotificationView.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView$addNotifications$1", f = "TaskCompletedNotificationView.kt", i = {0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE}, m = "invokeSuspend", n = {"task"}, s = {"L$1"}, v = 1)
/* loaded from: classes5.dex */
final class TaskCompletedNotificationView$addNotifications$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ List<FreeSpeakingTask> $tasks;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TaskCompletedNotificationView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCompletedNotificationView$addNotifications$1(List<FreeSpeakingTask> list, TaskCompletedNotificationView taskCompletedNotificationView, long j, Continuation<? super TaskCompletedNotificationView$addNotifications$1> continuation) {
        super(2, continuation);
        this.$tasks = list;
        this.this$0 = taskCompletedNotificationView;
        this.$delayMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCompletedNotificationView$addNotifications$1(this.$tasks, this.this$0, this.$delayMillis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCompletedNotificationView$addNotifications$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator<FreeSpeakingTask> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.$tasks.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            FreeSpeakingTask next = it.next();
            this.this$0.addNotification(next);
            this.L$0 = it;
            this.L$1 = SpillingKt.nullOutSpilledVariable(next);
            this.label = 1;
            if (DelayKt.delay(this.$delayMillis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
