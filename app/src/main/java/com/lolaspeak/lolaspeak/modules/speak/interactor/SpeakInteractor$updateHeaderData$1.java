package com.lolaspeak.lolaspeak.modules.speak.interactor;

import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SpeakInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor", f = "SpeakInteractor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {98, LocationRequest.PRIORITY_NO_POWER, 107}, m = "updateHeaderData", n = {"lastGeneratedAiContentDeferred", "searchPromptsDeferred", "trackSearchResult", "lastGeneratedAiContentDeferred", "searchPromptsDeferred", "lastGeneratedAiContentData", "trackSearchResult", "lastGeneratedAiContentDeferred", "searchPromptsDeferred", "lastGeneratedAiContentData", "trackSearchResult"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"}, v = 1)
/* loaded from: classes5.dex */
final class SpeakInteractor$updateHeaderData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SpeakInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakInteractor$updateHeaderData$1(SpeakInteractor speakInteractor, Continuation<? super SpeakInteractor$updateHeaderData$1> continuation) {
        super(continuation);
        this.this$0 = speakInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateHeaderData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateHeaderData = this.this$0.updateHeaderData(false, this);
        return updateHeaderData;
    }
}
