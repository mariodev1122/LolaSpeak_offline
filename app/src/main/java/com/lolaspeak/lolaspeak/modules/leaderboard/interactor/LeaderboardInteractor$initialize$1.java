package com.lolaspeak.lolaspeak.modules.leaderboard.interactor;

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.presenter.LeaderboardPresenterInput;
import io.sentry.protocol.Response;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LeaderboardInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor$initialize$1", f = "LeaderboardInteractor.kt", i = {1, 1, 1, 1}, l = {27, 34}, m = "invokeSuspend", n = {"type", "leagues", "users", "end_timestamp"}, s = {"L$0", "L$1", "L$2", "J$0"}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LeaderboardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardInteractor$initialize$1(LeaderboardInteractor leaderboardInteractor, Continuation<? super LeaderboardInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = leaderboardInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LeaderboardInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LeaderboardInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00eb, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor$initialize$1.AnonymousClass1(r14.this$0, r9, r11, r12, null), r14) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ed, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003d, code lost:
    
        if (r15 == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: LeaderboardInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor$initialize$1$1", f = "LeaderboardInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTimestamp;
        final /* synthetic */ List<LeaderboardLeagueItem> $leagues;
        final /* synthetic */ List<LeaderboardUserItem> $users;
        int label;
        final /* synthetic */ LeaderboardInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LeaderboardInteractor leaderboardInteractor, long j, List<LeaderboardLeagueItem> list, List<LeaderboardUserItem> list2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = leaderboardInteractor;
            this.$endTimestamp = j;
            this.$leagues = list;
            this.$users = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$endTimestamp, this.$leagues, this.$users, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LeaderboardPresenterInput leaderboardPresenterInput;
            LeaderboardPresenterInput leaderboardPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                leaderboardPresenterInput = this.this$0.presenter;
                leaderboardPresenterInput.presentLeaderboard(this.$endTimestamp, this.$leagues, this.$users);
                leaderboardPresenterInput2 = this.this$0.presenter;
                leaderboardPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
