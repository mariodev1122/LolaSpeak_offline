package com.lolaspeak.lolaspeak.services.analytics.internal;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InternalAnalytics.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics", f = "InternalAnalytics.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, TsExtractor.TS_SYNC_BYTE}, m = "eventFirstLaunch", n = {"context", "deviceInfoUtils", "calendar", "userCreationDateMillis", "nowMillis", "screenDiagInch", "totalCores", "timezoneOffsetMillis", "context", "deviceInfoUtils", "calendar", "userCreationDateMillis", "nowMillis", "screenDiagInch", "totalCores", "timezoneOffsetMillis"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "F$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "J$1", "F$0", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class InternalAnalytics$eventFirstLaunch$1 extends ContinuationImpl {
    float F$0;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InternalAnalytics this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalAnalytics$eventFirstLaunch$1(InternalAnalytics internalAnalytics, Continuation<? super InternalAnalytics$eventFirstLaunch$1> continuation) {
        super(continuation);
        this.this$0 = internalAnalytics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eventFirstLaunch(this);
    }
}
