package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1", f = "JourneyInteractor.kt", i = {}, l = {1002, 1005}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$openWatchVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JourneyItem $journeyItem;
    final /* synthetic */ Integer $unitId;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$openWatchVideo$1(JourneyInteractor journeyInteractor, JourneyItem journeyItem, Integer num, Continuation<? super JourneyInteractor$openWatchVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
        this.$journeyItem = journeyItem;
        this.$unitId = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$openWatchVideo$1(this.this$0, this.$journeyItem, this.$unitId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$openWatchVideo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1.AnonymousClass1(r7.this$0, r7.$journeyItem, r7.$unitId, null), r7) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r8.saveJourneyV3ItemProgress(r7.$journeyItem.getItemId(), false, r7) == r0) goto L21;
     */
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6c
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData r8 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getJourneyFlowData$p(r8)
            if (r8 == 0) goto L2f
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType r8 = r8.getCurrentFlow()
            goto L30
        L2f:
            r8 = r2
        L30:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType r1 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType.V3
            if (r8 != r1) goto L4d
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getJourneyNetworking$p(r8)
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r1 = r7.$journeyItem
            int r1 = r1.getItemId()
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            r4 = 0
            java.lang.Object r8 = r8.saveJourneyV3ItemProgress(r1, r4, r5)
            if (r8 != r0) goto L4d
            goto L6b
        L4d:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1$1 r1 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1$1
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r4 = r7.this$0
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r5 = r7.$journeyItem
            java.lang.Integer r6 = r7.$unitId
            r1.<init>(r4, r5, r6, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r2)
            if (r7 != r0) goto L6c
        L6b:
            return r0
        L6c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: JourneyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1$1", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$openWatchVideo$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JourneyItem $journeyItem;
        final /* synthetic */ Integer $unitId;
        int label;
        final /* synthetic */ JourneyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JourneyInteractor journeyInteractor, JourneyItem journeyItem, Integer num, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = journeyInteractor;
            this.$journeyItem = journeyItem;
            this.$unitId = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$journeyItem, this.$unitId, continuation);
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
                journeyPresenterInput.presentWatchVideo(this.$journeyItem.getId(), this.$unitId);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
