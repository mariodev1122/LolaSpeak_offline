package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput;
import com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1", f = "ChatPracticeInteractor.kt", i = {}, l = {755, 757}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$onTranslationRequested$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $itemIndex;
    final /* synthetic */ ChatMessageItem $message;
    int label;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$onTranslationRequested$1(ChatPracticeInteractor chatPracticeInteractor, ChatMessageItem chatMessageItem, int i, Continuation<? super ChatPracticeInteractor$onTranslationRequested$1> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeInteractor;
        this.$message = chatMessageItem;
        this.$itemIndex = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeInteractor$onTranslationRequested$1(this.this$0, this.$message, this.$itemIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeInteractor$onTranslationRequested$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1.AnonymousClass1(r7.this$0, r7.$message, r7.$itemIndex, null), r7) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8.cacheFreeSpeakingTranslation(r7.$message.getText(), r7) == r0) goto L15;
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L39
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService r8 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getChatDataService$p(r8)
            com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem r1 = r7.$message
            java.lang.String r1 = r1.getText()
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = r8.cacheFreeSpeakingTranslation(r1, r4)
            if (r8 != r0) goto L39
            goto L58
        L39:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1$1 r1 = new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1$1
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r3 = r7.this$0
            com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem r4 = r7.$message
            int r5 = r7.$itemIndex
            r6 = 0
            r1.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r3)
            if (r7 != r0) goto L59
        L58:
            return r0
        L59:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1$1", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$onTranslationRequested$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $itemIndex;
        final /* synthetic */ ChatMessageItem $message;
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatPracticeInteractor chatPracticeInteractor, ChatMessageItem chatMessageItem, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
            this.$message = chatMessageItem;
            this.$itemIndex = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$message, this.$itemIndex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ChatDataService chatDataService;
            ChatPracticePresenterInput chatPracticePresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                chatDataService = this.this$0.chatDataService;
                String cachedFreeSpeakingTranslation = chatDataService.getCachedFreeSpeakingTranslation(this.$message.getText());
                if (cachedFreeSpeakingTranslation == null) {
                    cachedFreeSpeakingTranslation = "";
                }
                this.$message.setTranslation(cachedFreeSpeakingTranslation);
                chatPracticePresenterInput = this.this$0.presenter;
                chatPracticePresenterInput.presentFreeSpeakingTranslationReady(this.$itemIndex);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
