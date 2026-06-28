package com.lolaspeak.lolaspeak.modules.profile.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ProfileNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking", f = "ProfileNetworking.kt", i = {0}, l = {19}, m = "increaseActivityTime", n = {"data"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class ProfileNetworking$increaseActivityTime$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProfileNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileNetworking$increaseActivityTime$1(ProfileNetworking profileNetworking, Continuation<? super ProfileNetworking$increaseActivityTime$1> continuation) {
        super(continuation);
        this.this$0 = profileNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.increaseActivityTime(null, this);
    }
}
