package com.lolaspeak.lolaspeak.modules.englishlevel.interactor;

import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EnglishLevelInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1", f = "EnglishLevelInteractor.kt", i = {}, l = {67, 69, 73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class EnglishLevelInteractor$applySelectedEnglishLevel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EnglishLevelInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnglishLevelInteractor$applySelectedEnglishLevel$1(EnglishLevelInteractor englishLevelInteractor, Continuation<? super EnglishLevelInteractor$applySelectedEnglishLevel$1> continuation) {
        super(2, continuation);
        this.this$0 = englishLevelInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnglishLevelInteractor$applySelectedEnglishLevel$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EnglishLevelInteractor$applySelectedEnglishLevel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007f, code lost:
    
        if (r7.levelChange(r1.name(), r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r7.saveUsersLevel(r1.name(), r6) == r0) goto L20;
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r7)
            goto L82
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getNetworking$p(r7)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r1 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getSelectedEnglishLevel$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r1 = r1.name()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r4
            java.lang.Object r7 = r7.saveUsersLevel(r1, r5)
            if (r7 != r0) goto L47
            goto L81
        L47:
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1$1 r1 = new com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1$1
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r4 = r6.this$0
            r5 = 0
            r1.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r4)
            if (r7 != r0) goto L63
            goto L81
        L63:
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r7 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getInternalAnalyticsV2$p(r7)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r1 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getSelectedEnglishLevel$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r1 = r1.name()
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r6 = r7.levelChange(r1, r3)
            if (r6 != r0) goto L82
        L81:
            return r0
        L82:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: EnglishLevelInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1$1", f = "EnglishLevelInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$applySelectedEnglishLevel$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EnglishLevelInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EnglishLevelInteractor englishLevelInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = englishLevelInteractor;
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
            EnglishLevelPresenterInput englishLevelPresenterInput;
            EnglishLevel englishLevel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                englishLevelPresenterInput = this.this$0.presenter;
                englishLevel = this.this$0.selectedEnglishLevel;
                Intrinsics.checkNotNull(englishLevel);
                englishLevelPresenterInput.presentEnglishLevelChangedBroadcast(englishLevel);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
