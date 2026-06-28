package com.lolaspeak.lolaspeak.services.remoteconfig;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: RemoteConfigService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService", f = "RemoteConfigService.kt", i = {}, l = {31}, m = RemoteConfigComponent.FETCH_FILE_NAME, n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class RemoteConfigService$fetch$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RemoteConfigService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteConfigService$fetch$1(RemoteConfigService remoteConfigService, Continuation<? super RemoteConfigService$fetch$1> continuation) {
        super(continuation);
        this.this$0 = remoteConfigService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetch(this);
    }
}
