package com.lolaspeak.lolaspeak.modules.chatpractice.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ChatPracticeActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayFreeSpeakingTooltips$1", f = "ChatPracticeActivity.kt", i = {}, l = {1671, 1682}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class ChatPracticeActivity$displayFreeSpeakingTooltips$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChatPracticeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatPracticeActivity$displayFreeSpeakingTooltips$1(ChatPracticeActivity chatPracticeActivity, Continuation<? super ChatPracticeActivity$displayFreeSpeakingTooltips$1> continuation) {
        super(2, continuation);
        this.this$0 = chatPracticeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatPracticeActivity$displayFreeSpeakingTooltips$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatPracticeActivity$displayFreeSpeakingTooltips$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0093, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r7, r8, r3.userInputControlsView.chatAnswerComponent.getActionButton(), com.skydoves.balloon.BalloonAlign.TOP, -2, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK, com.lolaspeak.lolaspeak.R.string.chats_conversation_free_speaking_hint_answer).await(r16) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0095, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r8, r9, r2, com.skydoves.balloon.BalloonAlign.BOTTOM, -2, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.ROUND_RECT, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK, com.lolaspeak.lolaspeak.R.string.chats_conversation_free_speaking_hint_hint).await(r16) == r1) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "binding"
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L24
            if (r2 == r6) goto L20
            if (r2 != r5) goto L18
            kotlin.ResultKt.throwOnFailure(r17)
            goto L96
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            kotlin.ResultKt.throwOnFailure(r17)
            goto L61
        L24:
            kotlin.ResultKt.throwOnFailure(r17)
            com.lolaspeak.lolaspeak.components.ModalTextTooltip r7 = new com.lolaspeak.lolaspeak.components.ModalTextTooltip
            com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity r2 = r0.this$0
            r8 = r2
            android.content.Context r8 = (android.content.Context) r8
            r9 = r2
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            com.lolaspeak.lolaspeak.databinding.ActivityChatPracticeBinding r2 = com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity.access$getBinding$p(r2)
            if (r2 != 0) goto L3b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r3
        L3b:
            com.lolaspeak.lolaspeak.databinding.ChatUserInputControlsViewBinding r2 = r2.userInputControlsView
            com.lolaspeak.lolaspeak.databinding.ChatUserInputHintBinding r2 = r2.userInputHint
            android.widget.LinearLayout r2 = r2.userInputHintButton
            java.lang.String r10 = "userInputHintButton"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10)
            r10 = r2
            android.view.View r10 = (android.view.View) r10
            com.skydoves.balloon.BalloonAlign r11 = com.skydoves.balloon.BalloonAlign.BOTTOM
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$HighlightShape r13 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.ROUND_RECT
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$AnchorActionType r14 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK
            int r15 = com.lolaspeak.lolaspeak.R.string.chats_conversation_free_speaking_hint_hint
            r12 = -2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.label = r6
            java.lang.Object r2 = r7.await(r2)
            if (r2 != r1) goto L61
            goto L95
        L61:
            com.lolaspeak.lolaspeak.components.ModalTextTooltip r6 = new com.lolaspeak.lolaspeak.components.ModalTextTooltip
            com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity r2 = r0.this$0
            r7 = r2
            android.content.Context r7 = (android.content.Context) r7
            r8 = r2
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
            com.lolaspeak.lolaspeak.databinding.ActivityChatPracticeBinding r2 = com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity.access$getBinding$p(r2)
            if (r2 != 0) goto L75
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L76
        L75:
            r3 = r2
        L76:
            com.lolaspeak.lolaspeak.databinding.ChatUserInputControlsViewBinding r2 = r3.userInputControlsView
            com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent r2 = r2.chatAnswerComponent
            android.view.View r9 = r2.getActionButton()
            com.skydoves.balloon.BalloonAlign r10 = com.skydoves.balloon.BalloonAlign.TOP
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$HighlightShape r12 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$AnchorActionType r13 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK
            int r14 = com.lolaspeak.lolaspeak.R.string.chats_conversation_free_speaking_hint_answer
            r11 = -2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.label = r5
            java.lang.Object r0 = r6.await(r2)
            if (r0 != r1) goto L96
        L95:
            return r1
        L96:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayFreeSpeakingTooltips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
