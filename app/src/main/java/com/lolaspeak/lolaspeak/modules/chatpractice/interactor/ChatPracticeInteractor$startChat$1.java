package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1", f = "ChatPracticeInteractor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6}, l = {223, 229, 260, 272, 282, 301, 326}, m = "invokeSuspend", n = {"localTTSVoiceType", "isNewChat", "fromJourney", "localTTSVoiceType", "englishLevelResponse", "isNewChat", "fromJourney", "messages", "localTTSVoiceType", "englishLevelResponse", "freeSpeakingChatStartData", "lastMessageText", "freeSpeakingHintKey", "freeSpeakingHint", "isNewChat", "fromJourney", "messages", "localTTSVoiceType", "englishLevelResponse", "freeSpeakingChatStartData", "isNewChat", "fromJourney", "localTTSVoiceType", "isNewChat", "fromJourney", "messages", "localTTSVoiceType", "regularChatStartData", "isNewChat", "fromJourney", "messages", "localTTSVoiceType", "isNewChat", "fromJourney"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$startChat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$startChat$1(ChatPracticeInteractor chatPracticeInteractor, Continuation<? super ChatPracticeInteractor$startChat$1> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeInteractor$startChat$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeInteractor$startChat$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02b8, code lost:
    
        if (r4 == r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x03fe, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1.AnonymousClass1(r10, r8, r3, null), r17) != r1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x035c, code lost:
    
        if (r10.chatStart(r11, r12, r13, r14, r17) == r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0294, code lost:
    
        if (r10.freeSpeakingChatStart(r11, r12, r13, r17) != r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ed, code lost:
    
        if (r14.length() == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0227, code lost:
    
        if (r14.cacheFreeSpeakingHint(r12, r17) == r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0123, code lost:
    
        if (r7 != r1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e2  */
    /* JADX WARN: Type inference failed for: r6v38, types: [int] */
    /* JADX WARN: Type inference failed for: r6v40, types: [int] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1$1", f = "ChatPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isNewChat;
        final /* synthetic */ List<ChatMessageItem> $messages;
        int label;
        final /* synthetic */ ChatPracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatPracticeInteractor chatPracticeInteractor, List<ChatMessageItem> list, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatPracticeInteractor;
            this.$messages = list;
            this.$isNewChat = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$messages, this.$isNewChat, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0031  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                Method dump skipped, instructions count: 328
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$startChat$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
