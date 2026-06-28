package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LeaderboardUserInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor$saveChanges$2", f = "LeaderboardUserInteractor.kt", i = {1}, l = {94, 95}, m = "invokeSuspend", n = {"avatarResult"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class LeaderboardUserInteractor$saveChanges$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int I$0;
    int label;
    final /* synthetic */ LeaderboardUserInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LeaderboardUserInteractor$saveChanges$2(LeaderboardUserInteractor leaderboardUserInteractor, Continuation<? super LeaderboardUserInteractor$saveChanges$2> continuation) {
        super(2, continuation);
        this.this$0 = leaderboardUserInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LeaderboardUserInteractor$saveChanges$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((LeaderboardUserInteractor$saveChanges$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0041, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r2) goto L15
            int r0 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L76
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L44
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r8 = r7.this$0
            boolean r8 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getAvatarChanged$p(r8)
            if (r8 == 0) goto L51
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getNetworking$p(r8)
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r1 = r7.this$0
            java.lang.String r1 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getAvatarUrl$p(r1)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            java.lang.Object r8 = r8.saveLeaderboardAvatar(r1, r5)
            if (r8 != r0) goto L44
            goto L73
        L44:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r8 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r8
            if (r8 == 0) goto L4f
            boolean r8 = r8.getOk()
            if (r8 != r4) goto L4f
            goto L51
        L4f:
            r8 = r3
            goto L52
        L51:
            r8 = r4
        L52:
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r1 = r7.this$0
            boolean r1 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getUsernameChanged$p(r1)
            if (r1 == 0) goto L84
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r1 = r7.this$0
            com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput r1 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getNetworking$p(r1)
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r5 = r7.this$0
            java.lang.String r5 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getUsername$p(r5)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.I$0 = r8
            r7.label = r2
            java.lang.Object r1 = r1.saveLeaderboardUsername(r5, r6)
            if (r1 != r0) goto L74
        L73:
            return r0
        L74:
            r0 = r8
            r8 = r1
        L76:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r8 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r8
            if (r8 == 0) goto L82
            boolean r8 = r8.getOk()
            if (r8 != r4) goto L82
            r8 = r0
            goto L84
        L82:
            r8 = r3
            goto L86
        L84:
            r0 = r8
            r8 = r4
        L86:
            com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor r7 = r7.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor.access$getMixpanelAnalytics$p(r7)
            r7.LEADERBOARD_USER_INFO_SAVE()
            if (r0 == 0) goto L94
            if (r8 == 0) goto L94
            r3 = r4
        L94:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor$saveChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
