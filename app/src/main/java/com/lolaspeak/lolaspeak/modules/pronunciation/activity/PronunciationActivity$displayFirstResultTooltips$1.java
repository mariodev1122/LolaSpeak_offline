package com.lolaspeak.lolaspeak.modules.pronunciation.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$displayFirstResultTooltips$1", f = "PronunciationActivity.kt", i = {0, 1}, l = {396, 408}, m = "invokeSuspend", n = {"transcriptionView", "transcriptionView"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationActivity$displayFirstResultTooltips$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PronunciationActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationActivity$displayFirstResultTooltips$1(PronunciationActivity pronunciationActivity, Continuation<? super PronunciationActivity$displayFirstResultTooltips$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationActivity$displayFirstResultTooltips$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationActivity$displayFirstResultTooltips$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b5, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r8, r9, r3, com.skydoves.balloon.BalloonAlign.START, 200, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK, com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_details_tooltip).await(r16) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b7, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r8, r8, r2, com.skydoves.balloon.BalloonAlign.TOP, -2, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.ROUND_RECT, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK, com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_pronunciation_tooltip).await(r16) == r1) goto L27;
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
            java.lang.String r3 = "binding"
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L2c
            if (r2 == r5) goto L24
            if (r2 != r4) goto L1c
            java.lang.Object r0 = r0.L$0
            com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView r0 = (com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView) r0
            kotlin.ResultKt.throwOnFailure(r17)
            goto Lb8
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L24:
            java.lang.Object r2 = r0.L$0
            com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView r2 = (com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView) r2
            kotlin.ResultKt.throwOnFailure(r17)
            goto L7a
        L2c:
            kotlin.ResultKt.throwOnFailure(r17)
            com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity r2 = r0.this$0
            com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding r7 = com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity.access$getBinding$p(r2)
            if (r7 != 0) goto L3b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r7 = r6
        L3b:
            androidx.viewpager2.widget.ViewPager2 r7 = r7.phrasePager
            int r7 = r7.getCurrentItem()
            com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter$ViewHolder r2 = com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity.access$getViewHolder(r2, r7)
            if (r2 == 0) goto L4c
            com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView r2 = r2.getTranscriptionView()
            goto L4d
        L4c:
            r2 = r6
        L4d:
            if (r2 == 0) goto L7a
            com.lolaspeak.lolaspeak.components.ModalTextTooltip r7 = new com.lolaspeak.lolaspeak.components.ModalTextTooltip
            com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity r8 = r0.this$0
            r9 = r8
            r8 = r9
            android.content.Context r8 = (android.content.Context) r8
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            r10 = r2
            android.view.View r10 = (android.view.View) r10
            com.skydoves.balloon.BalloonAlign r11 = com.skydoves.balloon.BalloonAlign.TOP
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$HighlightShape r13 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.ROUND_RECT
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$AnchorActionType r14 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK
            int r15 = com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_pronunciation_tooltip
            r12 = -2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r8 = r0
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r5 = r7.await(r8)
            if (r5 != r1) goto L7a
            goto Lb7
        L7a:
            com.lolaspeak.lolaspeak.components.ModalTextTooltip r7 = new com.lolaspeak.lolaspeak.components.ModalTextTooltip
            com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity r5 = r0.this$0
            r8 = r5
            android.content.Context r8 = (android.content.Context) r8
            r9 = r5
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding r5 = com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity.access$getBinding$p(r5)
            if (r5 != 0) goto L8e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L8f
        L8e:
            r6 = r5
        L8f:
            android.widget.ImageButton r3 = r6.detailsButton
            java.lang.String r5 = "detailsButton"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r10 = r3
            android.view.View r10 = (android.view.View) r10
            com.skydoves.balloon.BalloonAlign r11 = com.skydoves.balloon.BalloonAlign.START
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$HighlightShape r13 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL
            com.lolaspeak.lolaspeak.components.ModalTextTooltip$AnchorActionType r14 = com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK
            int r15 = com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_details_tooltip
            r12 = 200(0xc8, float:2.8E-43)
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r3 = r0
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r0 = r7.await(r3)
            if (r0 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$displayFirstResultTooltips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
