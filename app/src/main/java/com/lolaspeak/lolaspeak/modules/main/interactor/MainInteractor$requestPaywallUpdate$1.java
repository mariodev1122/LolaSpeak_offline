package com.lolaspeak.lolaspeak.modules.main.interactor;

import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1", f = "MainInteractor.kt", i = {2}, l = {378, 380, 392}, m = "invokeSuspend", n = {"source"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$requestPaywallUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MainInteractor this$0;

    /* compiled from: MainInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TabItemState.values().length];
            try {
                iArr[TabItemState.JOURNEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabItemState.SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TabItemState.WORDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TabItemState.GRAMMAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TabItemState.WATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$requestPaywallUpdate$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$requestPaywallUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainInteractor$requestPaywallUpdate$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainInteractor$requestPaywallUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009a, code lost:
    
        if (r7 == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1.AnonymousClass1(r7.this$0, null), r7) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (r8.fetchCurrentPaywallInfo(r7) == r0) goto L35;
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r7 = (com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9d
        L1a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3f
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput r8 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.access$getPaywallService$p(r8)
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r4
            java.lang.Object r8 = r8.fetchCurrentPaywallInfo(r1)
            if (r8 != r0) goto L3f
            goto L9c
        L3f:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1$1 r1 = new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1$1
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r5 = r7.this$0
            r6 = 0
            r1.<init>(r5, r6)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r5)
            if (r8 != r0) goto L5b
            goto L9c
        L5b:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.main.model.TabItemState r8 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.access$getNavigationState$p(r8)
            int[] r1 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r1[r8]
            if (r8 == r4) goto L87
            if (r8 == r3) goto L84
            if (r8 == r2) goto L81
            r1 = 4
            if (r8 == r1) goto L7e
            r1 = 5
            if (r8 != r1) goto L78
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.WATCH
            goto L89
        L78:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L7e:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.GRAMMAR
            goto L89
        L81:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.WORDS
            goto L89
        L84:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.SPEAK
            goto L89
        L87:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.JOURNEY
        L89:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor r1 = r7.this$0
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r7 = com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.access$checkAndShowPaywall(r1, r8, r3)
            if (r7 != r0) goto L9d
        L9c:
            return r0
        L9d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MainInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1$1", f = "MainInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$requestPaywallUpdate$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MainInteractor mainInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mainInteractor;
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.updatePaywallAndGiftBadges();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
