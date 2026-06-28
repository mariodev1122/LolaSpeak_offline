package com.lolaspeak.lolaspeak.modules.speak.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SpeakInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor", f = "SpeakInteractor.kt", i = {}, l = {445, 446}, m = "updateStudyBuddyData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class SpeakInteractor$updateStudyBuddyData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SpeakInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakInteractor$updateStudyBuddyData$1(SpeakInteractor speakInteractor, Continuation<? super SpeakInteractor$updateStudyBuddyData$1> continuation) {
        super(continuation);
        this.this$0 = speakInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateStudyBuddyData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateStudyBuddyData = this.this$0.updateStudyBuddyData(this);
        return updateStudyBuddyData;
    }
}
