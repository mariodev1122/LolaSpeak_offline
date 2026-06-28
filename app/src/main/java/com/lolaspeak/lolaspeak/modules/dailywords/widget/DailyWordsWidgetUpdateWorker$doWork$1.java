package com.lolaspeak.lolaspeak.modules.dailywords.widget;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DailyWordsWidgetUpdateWorker.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker", f = "DailyWordsWidgetUpdateWorker.kt", i = {0, 1}, l = {19, 21}, m = "doWork", n = {"localStorage", "localStorage"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class DailyWordsWidgetUpdateWorker$doWork$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DailyWordsWidgetUpdateWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailyWordsWidgetUpdateWorker$doWork$1(DailyWordsWidgetUpdateWorker dailyWordsWidgetUpdateWorker, Continuation<? super DailyWordsWidgetUpdateWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = dailyWordsWidgetUpdateWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doWork(this);
    }
}
