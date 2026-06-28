package com.lolaspeak.lolaspeak.modules.inbox.interactor;

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem;
import com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InboxInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1", f = "InboxInteractor.kt", i = {1, 1, 2}, l = {26, 39, 44}, m = "invokeSuspend", n = {"inboxResponseData", "inboxItems", "inboxResponseData"}, s = {"L$0", "L$1", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class InboxInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InboxInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InboxInteractor$initialize$1(InboxInteractor inboxInteractor, Continuation<? super InboxInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = inboxInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InboxInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InboxInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1.AnonymousClass2(r13.this$0, null), r13) != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e3, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00be, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1.AnonymousClass1(r13.this$0, r4, null), r13) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0046, code lost:
    
        if (r14 == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L34
            if (r1 == r4) goto L30
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r13 = r13.L$0
            com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData r13 = (com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto Le4
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L23:
            java.lang.Object r1 = r13.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = r13.L$0
            com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData r1 = (com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lc1
        L30:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4a
        L34:
            kotlin.ResultKt.throwOnFailure(r14)
            com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor r14 = r13.this$0
            com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworkingInput r14 = com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor.access$getInboxNetworking$p(r14)
            r1 = r13
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r13.label = r4
            java.lang.Object r14 = r14.fetchInboxData(r1)
            if (r14 != r0) goto L4a
            goto Le3
        L4a:
            r1 = r14
            com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData r1 = (com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData) r1
            if (r1 == 0) goto Lc1
            java.util.List r14 = r1.getData()
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r14, r6)
            r4.<init>(r6)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r14 = r14.iterator()
        L66:
            boolean r6 = r14.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r14.next()
            com.lolaspeak.lolaspeak.networking.model.inbox.InboxPreviewData r6 = (com.lolaspeak.lolaspeak.networking.model.inbox.InboxPreviewData) r6
            com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem r7 = new com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
            int r8 = r6.getId()
            java.lang.String r9 = r6.getName()
            java.lang.String r10 = r6.getDescription()
            java.lang.String r11 = ""
            if (r10 != 0) goto L85
            r10 = r11
        L85:
            java.lang.String r12 = r6.getCover()
            if (r12 != 0) goto L8c
            goto L8d
        L8c:
            r11 = r12
        L8d:
            boolean r12 = r6.getViewed()
            r7.<init>(r8, r9, r10, r11, r12)
            r4.add(r7)
            goto L66
        L98:
            java.util.List r4 = (java.util.List) r4
            kotlinx.coroutines.MainCoroutineDispatcher r14 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$1 r6 = new com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor r7 = r13.this$0
            r6.<init>(r7, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = r13
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r13.L$0 = r8
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r13.L$1 = r4
            r13.label = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r6, r7)
            if (r14 != r0) goto Lc1
            goto Le3
        Lc1:
            kotlinx.coroutines.MainCoroutineDispatcher r14 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$2 r3 = new com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$2
            com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor r4 = r13.this$0
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r13
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r13.L$0 = r1
            r13.L$1 = r5
            r13.label = r2
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r14, r3, r4)
            if (r13 != r0) goto Le4
        Le3:
            return r0
        Le4:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: InboxInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$1", f = "InboxInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<InboxItem> $inboxItems;
        int label;
        final /* synthetic */ InboxInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InboxInteractor inboxInteractor, List<InboxItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = inboxInteractor;
            this.$inboxItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$inboxItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InboxPresenterInput inboxPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                inboxPresenterInput = this.this$0.presenter;
                inboxPresenterInput.presentInboxItems(this.$inboxItems);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: InboxInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$2", f = "InboxInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ InboxInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(InboxInteractor inboxInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = inboxInteractor;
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
            InboxPresenterInput inboxPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                inboxPresenterInput = this.this$0.presenter;
                inboxPresenterInput.hideLoader();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
