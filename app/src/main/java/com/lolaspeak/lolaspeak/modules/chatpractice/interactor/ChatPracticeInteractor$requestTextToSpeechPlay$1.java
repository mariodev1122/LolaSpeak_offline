package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput;
import java.io.File;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1", f = "ChatPracticeInteractor.kt", i = {1}, l = {799, 801}, m = "invokeSuspend", n = {"ttsFile"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$requestTextToSpeechPlay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $text;
    Object L$0;
    int label;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$requestTextToSpeechPlay$1(ChatPracticeInteractor chatPracticeInteractor, String str, Continuation<? super ChatPracticeInteractor$requestTextToSpeechPlay$1> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeInteractor;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeInteractor$requestTextToSpeechPlay$1(this.this$0, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeInteractor$requestTextToSpeechPlay$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1.AnonymousClass1(r8, r7.this$0, r7.$text, null), r7) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8 == r0) goto L15;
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r7 = r7.L$0
            java.io.File r7 = (java.io.File) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L39
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService r8 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getChatDataService$p(r8)
            java.lang.String r1 = r7.$text
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = r8.getTtsAudioFile(r1, r4)
            if (r8 != r0) goto L39
            goto L5e
        L39:
            java.io.File r8 = (java.io.File) r8
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1$1 r3 = new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1$1
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r4 = r7.this$0
            java.lang.String r5 = r7.$text
            r6 = 0
            r3.<init>(r8, r4, r5, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r7 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1$1", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$requestTextToSpeechPlay$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ File $ttsFile;
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, ChatPracticeInteractor chatPracticeInteractor, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ttsFile = file;
            this.this$0 = chatPracticeInteractor;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ttsFile, this.this$0, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (this.$ttsFile != null) {
                chatPracticePresenterInput2 = this.this$0.presenter;
                chatPracticePresenterInput2.presentRemoteTextToSpeech(this.$ttsFile);
            } else {
                chatPracticePresenterInput = this.this$0.presenter;
                chatPracticePresenterInput.presentLocalTextToSpeech(this.$text);
            }
            return Unit.INSTANCE;
        }
    }
}
