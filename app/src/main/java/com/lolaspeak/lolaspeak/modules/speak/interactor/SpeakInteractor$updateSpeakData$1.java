package com.lolaspeak.lolaspeak.modules.speak.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SpeakInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor", f = "SpeakInteractor.kt", i = {1, 1, 1, 1, 1}, l = {229, 239}, m = "updateSpeakData", n = {"speakData", "freeSpeakingItems", "readingChatItems", "courseItems", "pronunciationItems"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
/* loaded from: classes5.dex */
final class SpeakInteractor$updateSpeakData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SpeakInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakInteractor$updateSpeakData$1(SpeakInteractor speakInteractor, Continuation<? super SpeakInteractor$updateSpeakData$1> continuation) {
        super(continuation);
        this.this$0 = speakInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateSpeakData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateSpeakData = this.this$0.updateSpeakData(this);
        return updateSpeakData;
    }
}
