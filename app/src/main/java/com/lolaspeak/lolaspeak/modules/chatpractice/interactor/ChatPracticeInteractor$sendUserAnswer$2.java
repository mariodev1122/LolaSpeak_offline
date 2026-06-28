package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatProgressResponse;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput;
import io.sentry.protocol.Response;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2", f = "ChatPracticeInteractor.kt", i = {2, 3, 3, 4, 4, 5, 5, 6, 6}, l = {1093, 1105, 1136, 1150, 1156, 1159, 1166}, m = "invokeSuspend", n = {"type", "type", "hasNewPartnerPhrases", "type", "hasNewPartnerPhrases", "type", "hasNewPartnerPhrases", "type", "hasNewPartnerPhrases"}, s = {"L$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$sendUserAnswer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $quality;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$sendUserAnswer$2(ChatPracticeInteractor chatPracticeInteractor, float f, Continuation<? super ChatPracticeInteractor$sendUserAnswer$2> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeInteractor;
        this.$quality = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeInteractor$sendUserAnswer$2(this.this$0, this.$quality, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeInteractor$sendUserAnswer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x020b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2.AnonymousClass4(r8, r3, null), r18) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x01bb, code lost:
    
        if (r0 != r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x015d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2.AnonymousClass1(r18.this$0, null), r18) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        if (r2 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (r2 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$1", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatPracticeInteractor chatPracticeInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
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
            ChatPracticePresenterInput chatPracticePresenterInput;
            int i;
            int i2;
            FreeSpeakingTask freeSpeakingTask;
            List<FreeSpeakingTask> emptyList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                chatPracticePresenterInput = this.this$0.presenter;
                i = this.this$0.freeSpeakingTotalTasks;
                i2 = this.this$0.freeSpeakingCompletedTasks;
                freeSpeakingTask = this.this$0.currentFreeSpeakingTask;
                if (freeSpeakingTask == null || (emptyList = CollectionsKt.listOf(freeSpeakingTask)) == null) {
                    emptyList = CollectionsKt.emptyList();
                }
                chatPracticePresenterInput.presentTasksUpdate(i, i2, emptyList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$2", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ChatPracticeInteractor chatPracticeInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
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
            ChatPracticePresenterInput chatPracticePresenterInput;
            ChatPracticePresenterInput chatPracticePresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.requestBottomPanelsHidden(false);
            chatPracticePresenterInput = this.this$0.presenter;
            chatPracticePresenterInput.presentMessagesEnabledState(true);
            chatPracticePresenterInput2 = this.this$0.presenter;
            chatPracticePresenterInput2.presentFinishView();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$3", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatProgressResponse $response;
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ChatPracticeInteractor chatPracticeInteractor, ChatProgressResponse chatProgressResponse, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
            this.$response = chatProgressResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.requestBottomPanelsHidden(false);
            this.this$0.createPartnerMessageQueue(this.$response.getMessages());
            this.this$0.processPartnerMessageQueue();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$4", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$sendUserAnswer$2$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasNewPartnerPhrases;
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ChatPracticeInteractor chatPracticeInteractor, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
            this.$hasNewPartnerPhrases = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$hasNewPartnerPhrases, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ChatPracticePresenterInput chatPracticePresenterInput;
            NextPhraseItem nextPhraseItem;
            FreeSpeakingTask freeSpeakingTask;
            boolean z;
            ChatPracticePresenterInput chatPracticePresenterInput2;
            ChatPracticePresenterInput chatPracticePresenterInput3;
            ChatPracticePresenterInput chatPracticePresenterInput4;
            List list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.requestStopPlayingAllRecordings();
            chatPracticePresenterInput = this.this$0.presenter;
            nextPhraseItem = this.this$0.nextPhrase;
            freeSpeakingTask = this.this$0.currentFreeSpeakingTask;
            chatPracticePresenterInput.bindUserInputControlsView(nextPhraseItem, freeSpeakingTask);
            z = this.this$0.isFreeSpeaking;
            if (!z) {
                chatPracticePresenterInput4 = this.this$0.presenter;
                list = this.this$0.chatMessages;
                chatPracticePresenterInput4.presentProgressUpdate(list.size());
            }
            if (!this.$hasNewPartnerPhrases) {
                this.this$0.requestBottomPanelsHidden(false);
                chatPracticePresenterInput2 = this.this$0.presenter;
                chatPracticePresenterInput2.presentMessagesEnabledState(true);
                chatPracticePresenterInput3 = this.this$0.presenter;
                chatPracticePresenterInput3.presentUserInputControlsView();
            }
            return Unit.INSTANCE;
        }
    }
}
