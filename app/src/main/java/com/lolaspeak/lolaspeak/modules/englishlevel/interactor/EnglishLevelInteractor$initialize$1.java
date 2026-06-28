package com.lolaspeak.lolaspeak.modules.englishlevel.interactor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EnglishLevelInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1", f = "EnglishLevelInteractor.kt", i = {}, l = {31, 34}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class EnglishLevelInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ EnglishLevelInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnglishLevelInteractor$initialize$1(EnglishLevelInteractor englishLevelInteractor, Continuation<? super EnglishLevelInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = englishLevelInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnglishLevelInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EnglishLevelInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1.AnonymousClass1(r7.this$0, null), r7) == r0) goto L20;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L81
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            java.lang.Object r1 = r7.L$1
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel$Companion r1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel.Companion) r1
            java.lang.Object r3 = r7.L$0
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r3 = (com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel$Companion r1 = com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel.INSTANCE
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r4 = r7.this$0
            com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput r4 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getNetworking$p(r4)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r3 = r4.getUsersLevel(r5)
            if (r3 != r0) goto L44
            goto L80
        L44:
            r6 = r3
            r3 = r8
            r8 = r6
        L47:
            com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse r8 = (com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse) r8
            r4 = 0
            if (r8 == 0) goto L51
            java.lang.String r8 = r8.getLevel()
            goto L52
        L51:
            r8 = r4
        L52:
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r8 = r1.parse(r8)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$setCurrentEnglishLevel$p(r3, r8)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r1 = com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$getCurrentEnglishLevel$p(r8)
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor.access$setSelectedEnglishLevel$p(r8, r1)
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1$1 r1 = new com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor r3 = r7.this$0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r4
            r7.L$1 = r4
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r3)
            if (r7 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: EnglishLevelInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1$1", f = "EnglishLevelInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor$initialize$1$1, reason: invalid class name */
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.showEnglishLevelList();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
