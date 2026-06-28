package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor;

import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserLoginModalInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1", f = "UserLoginModalInteractor.kt", i = {}, l = {38, 41, 45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class UserLoginModalInteractor$requestAuthorization$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReviewAccount $reviewAccount;
    int label;
    final /* synthetic */ UserLoginModalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserLoginModalInteractor$requestAuthorization$1(UserLoginModalInteractor userLoginModalInteractor, ReviewAccount reviewAccount, Continuation<? super UserLoginModalInteractor$requestAuthorization$1> continuation) {
        super(2, continuation);
        this.this$0 = userLoginModalInteractor;
        this.$reviewAccount = reviewAccount;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserLoginModalInteractor$requestAuthorization$1(this.this$0, this.$reviewAccount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserLoginModalInteractor$requestAuthorization$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1.AnonymousClass1(r5.this$0, null), r5) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0084, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0082, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1.AnonymousClass2(r5.this$0, null), r5) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r6 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L85
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L37
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.user.UserInput r6 = com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor.access$getUser$p(r6)
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r4
            java.lang.Object r6 = r6.authorize(r1)
            if (r6 != r0) goto L37
            goto L84
        L37:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r1 = 0
            if (r6 == 0) goto L6a
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r6 = com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor.access$getLocalStorage$p(r6)
            com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount r2 = r5.$reviewAccount
            java.lang.String r2 = r2.getEmail()
            r6.setReviewAccountEmail(r2)
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$1 r2 = new com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$1
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor r4 = r5.this$0
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r1)
            if (r5 != r0) goto L85
            goto L84
        L6a:
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$2 r3 = new com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$2
            com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor r4 = r5.this$0
            r3.<init>(r4, r1)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r3, r1)
            if (r5 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: UserLoginModalInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$1", f = "UserLoginModalInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ UserLoginModalInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UserLoginModalInteractor userLoginModalInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = userLoginModalInteractor;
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
            UserLoginModalPresenterInput userLoginModalPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                userLoginModalPresenterInput = this.this$0.presenter;
                userLoginModalPresenterInput.presentMainActivity();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: UserLoginModalInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$2", f = "UserLoginModalInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ UserLoginModalInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(UserLoginModalInteractor userLoginModalInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = userLoginModalInteractor;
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
            UserLoginModalPresenterInput userLoginModalPresenterInput;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                userLoginModalPresenterInput = this.this$0.presenter;
                z = this.this$0.isLolaSpeakApp;
                userLoginModalPresenterInput.presentButtonLoader(false, z);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
