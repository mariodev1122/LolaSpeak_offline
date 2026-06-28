package com.lolaspeak.lolaspeak.services.leaderboard;

import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LeaderboardMyXpService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$2", f = "LeaderboardMyXpService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardMyXpService$checkXpChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalizedActivity $activity;
    final /* synthetic */ int $newPosition;
    final /* synthetic */ Ref.BooleanRef $notificationResult;
    final /* synthetic */ int $xpDelta;
    int label;
    final /* synthetic */ LeaderboardMyXpService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardMyXpService$checkXpChange$2(LeaderboardMyXpService leaderboardMyXpService, Ref.BooleanRef booleanRef, int i, LocalizedActivity localizedActivity, int i2, Continuation<? super LeaderboardMyXpService$checkXpChange$2> continuation) {
        super(2, continuation);
        this.this$0 = leaderboardMyXpService;
        this.$notificationResult = booleanRef;
        this.$newPosition = i;
        this.$activity = localizedActivity;
        this.$xpDelta = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LeaderboardMyXpService$checkXpChange$2(this.this$0, this.$notificationResult, this.$newPosition, this.$activity, this.$xpDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LeaderboardMyXpService$checkXpChange$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean displayXpNotification$default;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LeaderboardMyXpData myXpData = this.this$0.getMyXpData();
        Intrinsics.checkNotNull(myXpData);
        String image = myXpData.getLeague().getImage();
        if (image == null) {
            image = "";
        }
        String str = image;
        Ref.BooleanRef booleanRef = this.$notificationResult;
        int i = this.$newPosition;
        LeaderboardMyXpData myXpData2 = this.this$0.getMyXpData();
        Intrinsics.checkNotNull(myXpData2);
        if (i < myXpData2.getUserPosition()) {
            displayXpNotification$default = this.$activity.displayXpNotification(str, this.$xpDelta, Boxing.boxInt(this.$newPosition));
        } else {
            displayXpNotification$default = LocalizedActivity.displayXpNotification$default(this.$activity, str, this.$xpDelta, null, 4, null);
        }
        booleanRef.element = displayXpNotification$default;
        return Unit.INSTANCE;
    }
}
