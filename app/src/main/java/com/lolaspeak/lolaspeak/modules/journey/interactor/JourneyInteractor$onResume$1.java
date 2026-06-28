package com.lolaspeak.lolaspeak.modules.journey.interactor;

import androidx.media3.extractor.ts.TsExtractor;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1", f = "JourneyInteractor.kt", i = {0, 1, 1, 1, 1}, l = {106, 119}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "leaderboardMyXp", "xpDelta", "leaderboardButtonsData"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$onResume$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$onResume$1(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$onResume$1> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JourneyInteractor$onResume$1 journeyInteractor$onResume$1 = new JourneyInteractor$onResume$1(this.this$0, continuation);
        journeyInteractor$onResume$1.L$0 = obj;
        return journeyInteractor$onResume$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$onResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (r10 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L31
            if (r2 == r4) goto L2d
            if (r2 != r3) goto L25
            java.lang.Object r0 = r9.L$3
            com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData r0 = (com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData) r0
            java.lang.Object r0 = r9.L$2
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.Object r0 = r9.L$1
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse r0 = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb1
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2d:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L48
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r10 = r9.this$0
            com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput r10 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLeaderboardNetworking$p(r10)
            r2 = r9
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r9.L$0 = r1
            r9.label = r4
            java.lang.Object r10 = r10.getLeaderboardMyXp(r2)
            if (r10 != r0) goto L48
            goto Laf
        L48:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse r10 = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r10
            if (r10 == 0) goto Lbf
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r2 = r9.this$0
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput r2 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLeaderboardMyXpService$p(r2)
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r2.getMyXpData()
            if (r2 == 0) goto L7f
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r10.getData()
            if (r2 == 0) goto L7f
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r10.getData()
            int r2 = r2.getUserXp()
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r4 = r9.this$0
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput r4 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLeaderboardMyXpService$p(r4)
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r4 = r4.getMyXpData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.getUserXp()
            int r2 = r2 - r4
            if (r2 <= 0) goto L7f
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            goto L80
        L7f:
            r2 = r5
        L80:
            com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData r4 = new com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
            r4.<init>(r10)
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$1 r7 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$1
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r8 = r9.this$0
            r7.<init>(r8, r4, r2, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r9.L$0 = r1
            r9.L$1 = r10
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$2 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r9.L$3 = r2
            r9.label = r3
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r8)
            if (r2 != r0) goto Lb0
        Laf:
            return r0
        Lb0:
            r0 = r10
        Lb1:
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r10 = r9.this$0
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput r10 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLeaderboardMyXpService$p(r10)
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r0.getData()
            r10.setMyXpData(r2)
            r10 = r0
        Lbf:
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getIO()
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2 r0 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r9 = r9.this$0
            r0.<init>(r9, r10, r5)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: JourneyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$1", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LeaderboardButtonsData $leaderboardButtonsData;
        final /* synthetic */ Integer $xpDelta;
        int label;
        final /* synthetic */ JourneyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JourneyInteractor journeyInteractor, LeaderboardButtonsData leaderboardButtonsData, Integer num, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = journeyInteractor;
            this.$leaderboardButtonsData = leaderboardButtonsData;
            this.$xpDelta = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$leaderboardButtonsData, this.$xpDelta, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JourneyPresenterInput journeyPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                journeyPresenterInput = this.this$0.presenter;
                journeyPresenterInput.presentLeaderboardButton(this.$leaderboardButtonsData, this.$xpDelta);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: JourneyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2", f = "JourneyInteractor.kt", i = {3, 3, 3, 3, 3, 3}, l = {128, 131, TsExtractor.TS_STREAM_TYPE_DTS_HD, 146, 179}, m = "invokeSuspend", n = {"prevSectionName", "prevSectionImage", "prevHighlightedIndex", "prevUnitNumber", "prevSectionNumber", "prevSectionLessons"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LeaderboardMyXpResponse $leaderboardMyXp;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ JourneyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JourneyInteractor journeyInteractor, LeaderboardMyXpResponse leaderboardMyXpResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = journeyInteractor;
            this.$leaderboardMyXp = leaderboardMyXpResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$leaderboardMyXp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ae, code lost:
        
            if (r2 == r1) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x01ab, code lost:
        
            if (r2 == r1) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0093, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1.AnonymousClass2.AnonymousClass1(r19.this$0, null), r19) != r1) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0070, code lost:
        
            if (r10 == r1) goto L85;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0126  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 438
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* compiled from: JourneyInteractor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2$1", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$onResume$1$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ JourneyInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(JourneyInteractor journeyInteractor, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = journeyInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                JourneyPresenterInput journeyPresenterInput;
                JourneyFlowData journeyFlowData;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    journeyPresenterInput = this.this$0.presenter;
                    journeyFlowData = this.this$0.journeyFlowData;
                    journeyPresenterInput.presentHeader((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
