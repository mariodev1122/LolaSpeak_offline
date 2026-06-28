package com.lolaspeak.lolaspeak.modules.dailywords.widget;

import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DailyWordsWidget.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion", f = "DailyWordsWidget.kt", i = {0}, l = {205}, m = "updateWidgetsData", n = {"localStorage"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class DailyWordsWidget$Companion$updateWidgetsData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DailyWordsWidget.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailyWordsWidget$Companion$updateWidgetsData$1(DailyWordsWidget.Companion companion, Continuation<? super DailyWordsWidget$Companion$updateWidgetsData$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateWidgetsData(null, this);
    }
}
