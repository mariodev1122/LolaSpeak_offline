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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$displaySecondPhraseTooltips$1", f = "PronunciationActivity.kt", i = {1, 2, 2}, l = {414, 429, 446}, m = "invokeSuspend", n = {"favoritesButton", "favoritesButton", "translateButton"}, s = {"L$0", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationActivity$displaySecondPhraseTooltips$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $translationsEnabled;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PronunciationActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationActivity$displaySecondPhraseTooltips$1(PronunciationActivity pronunciationActivity, boolean z, Continuation<? super PronunciationActivity$displaySecondPhraseTooltips$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationActivity;
        this.$translationsEnabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationActivity$displaySecondPhraseTooltips$1(this.this$0, this.$translationsEnabled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationActivity$displaySecondPhraseTooltips$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e6, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r3, r3, r7, com.skydoves.balloon.BalloonAlign.START, 200, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.TOUCH, com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_translation_tooltip).await(r17) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
    
        if (new com.lolaspeak.lolaspeak.components.ModalTextTooltip(r6, r6, r2, com.skydoves.balloon.BalloonAlign.END, 200, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape.OVAL, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType.CLICK, com.lolaspeak.lolaspeak.R.string.screen_pronunciation_tooltips_favorites_tooltip).await(r17) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0045, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(300, r17) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$displaySecondPhraseTooltips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
