package com.lolaspeak.lolaspeak.modules.words.interactor;

import androidx.media3.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$showTooltips$1", f = "WordsInteractor.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {PsExtractor.PRIVATE_STREAM_1, 193, 197}, m = "invokeSuspend", n = {"showStartButtonTooltip", "showInProgressTooltips", "showLearnedTooltips", "showStartButtonTooltip", "showInProgressTooltips", "showLearnedTooltips", "showStartButtonTooltip", "showInProgressTooltips", "showLearnedTooltips"}, s = {"I$0", "I$1", "I$2", "I$0", "I$1", "I$2", "I$0", "I$1", "I$2"}, v = 1)
/* loaded from: classes5.dex */
final class WordsInteractor$showTooltips$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int label;
    final /* synthetic */ WordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsInteractor$showTooltips$1(WordsInteractor wordsInteractor, Continuation<? super WordsInteractor$showTooltips$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsInteractor$showTooltips$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsInteractor$showTooltips$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x011a, code lost:
    
        if (r3.presentLearnedTooltip(r8) == r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$showTooltips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
