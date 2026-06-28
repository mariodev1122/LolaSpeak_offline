package com.lolaspeak.lolaspeak.modules.settings.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SettingsNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking", f = "SettingsNetworking.kt", i = {}, l = {9}, m = "deleteAccount", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class SettingsNetworking$deleteAccount$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsNetworking$deleteAccount$1(SettingsNetworking settingsNetworking, Continuation<? super SettingsNetworking$deleteAccount$1> continuation) {
        super(continuation);
        this.this$0 = settingsNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteAccount(this);
    }
}
