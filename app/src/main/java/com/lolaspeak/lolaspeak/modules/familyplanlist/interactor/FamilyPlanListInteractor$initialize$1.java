package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor;

import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FamilyPlanListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1", f = "FamilyPlanListInteractor.kt", i = {1}, l = {26, 29}, m = "invokeSuspend", n = {"type"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class FamilyPlanListInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ FamilyPlanListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FamilyPlanListInteractor$initialize$1(FamilyPlanListInteractor familyPlanListInteractor, Continuation<? super FamilyPlanListInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = familyPlanListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyPlanListInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyPlanListInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1.AnonymousClass1(r6.this$0, r7, null), r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r7 == r0) goto L17;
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r6 = r6.L$0
            com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L37
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor.access$getNetworking$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.Object r7 = r7.getFamilyplanData(r1)
            if (r7 != r0) goto L37
            goto L5c
        L37:
            com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse r7 = (com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse) r7
            if (r7 == 0) goto L5d
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1$1 r3 = new com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor r4 = r6.this$0
            r5 = 0
            r3.<init>(r4, r7, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r6 != r0) goto L62
        L5c:
            return r0
        L5d:
            com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor r6 = r6.this$0
            r6.close()
        L62:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FamilyPlanListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1$1", f = "FamilyPlanListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FamilyPlanDataResponse $response;
        int label;
        final /* synthetic */ FamilyPlanListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FamilyPlanListInteractor familyPlanListInteractor, FamilyPlanDataResponse familyPlanDataResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = familyPlanListInteractor;
            this.$response = familyPlanDataResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FamilyPlanListPresenterInput familyPlanListPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.showFamilyPlansData(this.$response);
                familyPlanListPresenterInput = this.this$0.presenter;
                familyPlanListPresenterInput.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
