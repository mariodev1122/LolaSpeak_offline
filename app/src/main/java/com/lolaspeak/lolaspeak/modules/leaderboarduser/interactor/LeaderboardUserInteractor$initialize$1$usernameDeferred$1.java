package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor;

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LeaderboardUserInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUsernameResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor$initialize$1$usernameDeferred$1", f = "LeaderboardUserInteractor.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardUserInteractor$initialize$1$usernameDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LeaderboardUsernameResponse>, Object> {
    int label;
    final /* synthetic */ LeaderboardUserInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardUserInteractor$initialize$1$usernameDeferred$1(LeaderboardUserInteractor leaderboardUserInteractor, Continuation<? super LeaderboardUserInteractor$initialize$1$usernameDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = leaderboardUserInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LeaderboardUserInteractor$initialize$1$usernameDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LeaderboardUsernameResponse> continuation) {
        return ((LeaderboardUserInteractor$initialize$1$usernameDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LeaderboardNetworkingInput leaderboardNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        leaderboardNetworkingInput = this.this$0.networking;
        this.label = 1;
        Object generateLeaderboardUsername = leaderboardNetworkingInput.generateLeaderboardUsername(this);
        return generateLeaderboardUsername == coroutine_suspended ? coroutine_suspended : generateLeaderboardUsername;
    }
}
