package com.lolaspeak.lolaspeak.modules.firstlaunch.networking;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FirstLaunchNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking", f = "FirstLaunchNetworking.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "saveHowYouFind", n = {"howYouFind"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchNetworking$saveHowYouFind$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FirstLaunchNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchNetworking$saveHowYouFind$1(FirstLaunchNetworking firstLaunchNetworking, Continuation<? super FirstLaunchNetworking$saveHowYouFind$1> continuation) {
        super(continuation);
        this.this$0 = firstLaunchNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveHowYouFind(0, this);
    }
}
