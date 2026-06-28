package com.lolaspeak.lolaspeak.modules.journey.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneyInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor", f = "JourneyInteractor.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5}, l = {296, 299, 309, 313, 446, 468}, m = "updateAllJourneyItems", n = {"isFirstLoad", "newJourney", "isFirstLoad", "newJourney", "isFirstLoad", "newJourney", "journeyData", "isFirstLoad", "newJourney", "journeyData", "tempJourneyItems", "imagesToCache", "isFirstLoad", "newJourney", "allItemsCompleted", "journeyData", "isFirstLoad", "newJourney"}, s = {"Z$0", "I$0", "Z$0", "I$0", "Z$0", "I$0", "L$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "Z$1", "L$0", "Z$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$updateAllJourneyItems$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$updateAllJourneyItems$1(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$updateAllJourneyItems$1> continuation) {
        super(continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateAllJourneyItems;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateAllJourneyItems = this.this$0.updateAllJourneyItems(false, this);
        return updateAllJourneyItems;
    }
}
