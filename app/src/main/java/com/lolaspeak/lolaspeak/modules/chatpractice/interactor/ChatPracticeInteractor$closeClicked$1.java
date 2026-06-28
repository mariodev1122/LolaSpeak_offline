package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$closeClicked$1", f = "ChatPracticeInteractor.kt", i = {1}, l = {1392, 1398}, m = "invokeSuspend", n = {"completionRate"}, s = {"F$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeInteractor$closeClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    float F$0;
    int label;
    final /* synthetic */ ChatPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeInteractor$closeClicked$1(ChatPracticeInteractor chatPracticeInteractor, Continuation<? super ChatPracticeInteractor$closeClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeInteractor$closeClicked$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeInteractor$closeClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r7.freeSpeakingChatClose(r1, r2, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0087, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        if (r1.chatClose(r3, r7, r6) == r0) goto L17;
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
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L88
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getMixpanelAnalytics$p(r7)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r1 = r6.this$0
            java.lang.String r1 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getPartnerName$p(r1)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r4 = r6.this$0
            java.lang.String r4 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getChatTitle$p(r4)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r5 = r6.this$0
            java.lang.String r5 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getChatDifficulty$p(r5)
            r7.CHATS_TAPPED_CLOSE(r1, r4, r5)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r7 = r6.this$0
            boolean r7 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$isFreeSpeaking$p(r7)
            if (r7 == 0) goto L64
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$sendAiSpeakingRecognitionTestEvent(r7)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r7 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getInternalAnalyticsV2$p(r7)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r1 = r6.this$0
            java.lang.String r1 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getPracticeSessionId$p(r1)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r2 = r6.this$0
            float r2 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getFreeSpeakingChatCompletionRate(r2)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r6 = r7.freeSpeakingChatClose(r1, r2, r4)
            if (r6 != r0) goto L88
            goto L87
        L64:
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r7 = r6.this$0
            int r7 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getRegularChatProgress(r7)
            float r7 = (float) r7
            r1 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r1
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r1 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getInternalAnalyticsV2$p(r1)
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor r3 = r6.this$0
            java.lang.String r3 = com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.access$getPracticeSessionId$p(r3)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.F$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.chatClose(r3, r7, r4)
            if (r6 != r0) goto L88
        L87:
            return r0
        L88:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$closeClicked$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
