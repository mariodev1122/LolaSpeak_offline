package com.lolaspeak.lolaspeak.modules.onboarding.interactor;

import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding;
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OnboardingInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1", f = "OnboardingInteractor.kt", i = {0, 0, 0, 1, 1, 1}, l = {107, 111}, m = "invokeSuspend", n = {"gson", "onboardingIntro", "onboardingReview", "gson", "onboardingIntro", "onboardingReview"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class OnboardingInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OnboardingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingInteractor$initialize$1(OnboardingInteractor onboardingInteractor, Continuation<? super OnboardingInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = onboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OnboardingInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00af, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1.AnonymousClass1(r8.this$0, null), r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00de, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00dc, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1.AnonymousClass2(r8.this$0, null), r8) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L17:
            java.lang.Object r0 = r8.L$2
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r0 = (com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode) r0
            java.lang.Object r0 = r8.L$1
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r0 = (com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode) r0
            java.lang.Object r8 = r8.L$0
            com.google.gson.Gson r8 = (com.google.gson.Gson) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Ldf
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            com.google.gson.Gson r9 = new com.google.gson.Gson
            r9.<init>()
            r1 = 0
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r4 = r8.this$0     // Catch: java.lang.Exception -> L40
            java.lang.String r4 = com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.access$getOnboardingIntroStr$p(r4)     // Catch: java.lang.Exception -> L40
            java.lang.Class<com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode> r5 = com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode.class
            java.lang.Object r4 = r9.fromJson(r4, r5)     // Catch: java.lang.Exception -> L40
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r4 = (com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode) r4     // Catch: java.lang.Exception -> L40
            goto L41
        L40:
            r4 = r1
        L41:
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r5 = r8.this$0     // Catch: java.lang.Exception -> L50
            java.lang.String r5 = com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.access$getOnboardingReviewStr$p(r5)     // Catch: java.lang.Exception -> L50
            java.lang.Class<com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode> r6 = com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode.class
            java.lang.Object r5 = r9.fromJson(r5, r6)     // Catch: java.lang.Exception -> L50
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r5 = (com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode) r5     // Catch: java.lang.Exception -> L50
            goto L51
        L50:
            r5 = r1
        L51:
            if (r4 == 0) goto Lb2
            if (r5 == 0) goto Lb2
            com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding r2 = com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding.INTRO
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem r6 = new com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r7 = r8.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r7 = com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.access$getLocalStorage$p(r7)
            java.lang.String r7 = r7.getCurrentLanguage()
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r7 = r4.localize(r7, r3)
            r6.<init>(r7)
            r2.setData(r6)
            com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding r2 = com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding.REVIEW
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem r6 = new com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r7 = r8.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r7 = com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.access$getLocalStorage$p(r7)
            java.lang.String r7 = r7.getCurrentLanguage()
            com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode r7 = r5.localize(r7, r3)
            r6.<init>(r7)
            r2.setData(r6)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$1 r6 = new com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r7 = r8.this$0
            r6.<init>(r7, r1)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$1 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r8.L$2 = r9
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r1)
            if (r8 != r0) goto Ldf
            goto Lde
        Lb2:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$2 r6 = new com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$2
            com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor r7 = r8.this$0
            r6.<init>(r7, r1)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$1 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r8.L$2 = r9
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r3, r6, r1)
            if (r8 != r0) goto Ldf
        Lde:
            return r0
        Ldf:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: OnboardingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$1", f = "OnboardingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OnboardingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OnboardingInteractor onboardingInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = onboardingInteractor;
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
            OnboardingPresenterInput onboardingPresenterInput;
            Onboarding onboarding;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                onboardingPresenterInput = this.this$0.presenter;
                onboarding = this.this$0.onboardingState;
                onboardingPresenterInput.presentVideo(onboarding.getFileName());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: OnboardingInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$2", f = "OnboardingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OnboardingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OnboardingInteractor onboardingInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = onboardingInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.requestClose();
            return Unit.INSTANCE;
        }
    }
}
