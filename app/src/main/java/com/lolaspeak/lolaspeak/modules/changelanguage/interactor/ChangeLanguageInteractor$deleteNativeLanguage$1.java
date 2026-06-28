package com.lolaspeak.lolaspeak.modules.changelanguage.interactor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChangeLanguageInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1", f = "ChangeLanguageInteractor.kt", i = {1}, l = {39, 45}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChangeLanguageInteractor$deleteNativeLanguage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ChangeLanguageInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChangeLanguageInteractor$deleteNativeLanguage$1(ChangeLanguageInteractor changeLanguageInteractor, Continuation<? super ChangeLanguageInteractor$deleteNativeLanguage$1> continuation) {
        super(2, continuation);
        this.this$0 = changeLanguageInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChangeLanguageInteractor$deleteNativeLanguage$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChangeLanguageInteractor$deleteNativeLanguage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0076, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r7 == r0) goto L19;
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
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L77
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
            com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor.access$getLanguagesNetworking$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.Object r7 = r7.deleteSecondLanguage(r1)
            if (r7 != r0) goto L37
            goto L76
        L37:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r7 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7
            if (r7 == 0) goto L77
            boolean r1 = r7.getOk()
            if (r1 != r3) goto L77
            com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor.access$getLocalStorage$p(r1)
            java.lang.String r3 = ""
            r1.setSecondLanguage(r3)
            com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor.access$getLocalStorage$p(r1)
            r1.setSecondLanguageName(r3)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1$1 r3 = new com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1$1
            com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor r4 = r6.this$0
            r5 = 0
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r6 != r0) goto L77
        L76:
            return r0
        L77:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ChangeLanguageInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1$1", f = "ChangeLanguageInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor$deleteNativeLanguage$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ChangeLanguageInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChangeLanguageInteractor changeLanguageInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = changeLanguageInteractor;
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
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.initialize();
            return Unit.INSTANCE;
        }
    }
}
