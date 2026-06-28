package com.lolaspeak.lolaspeak.modules.journey.networking;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneyNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking", f = "JourneyNetworking.kt", i = {0, 0, 0}, l = {TsExtractor.TS_SYNC_BYTE}, m = "checkJourneyUpdates", n = {"currentItemType", "currentItemState", "unitId"}, s = {"L$0", "L$1", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyNetworking$checkJourneyUpdates$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneyNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyNetworking$checkJourneyUpdates$1(JourneyNetworking journeyNetworking, Continuation<? super JourneyNetworking$checkJourneyUpdates$1> continuation) {
        super(continuation);
        this.this$0 = journeyNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkJourneyUpdates(0, null, null, this);
    }
}
