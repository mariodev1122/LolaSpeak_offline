package com.lolaspeak.lolaspeak.modules.firstlaunch.networking;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FirstLaunchNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking", f = "FirstLaunchNetworking.kt", i = {0, 0}, l = {MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, m = "saveNotifications", n = {"time", "enabled"}, s = {"L$0", "Z$0"}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchNetworking$saveNotifications$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FirstLaunchNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchNetworking$saveNotifications$1(FirstLaunchNetworking firstLaunchNetworking, Continuation<? super FirstLaunchNetworking$saveNotifications$1> continuation) {
        super(continuation);
        this.this$0 = firstLaunchNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveNotifications(false, null, this);
    }
}
