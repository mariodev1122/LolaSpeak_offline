package com.lolaspeak.lolaspeak.services.user;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: User.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.user.User", f = "User.kt", i = {}, l = {22}, m = "authorize", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class User$authorize$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ User this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    User$authorize$1(User user, Continuation<? super User$authorize$1> continuation) {
        super(continuation);
        this.this$0 = user;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.authorize(this);
    }
}
