package com.lolaspeak.lolaspeak.modules.inbox.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InboxNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.inbox.networking.InboxNetworking", f = "InboxNetworking.kt", i = {}, l = {9}, m = "fetchInboxData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class InboxNetworking$fetchInboxData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InboxNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InboxNetworking$fetchInboxData$1(InboxNetworking inboxNetworking, Continuation<? super InboxNetworking$fetchInboxData$1> continuation) {
        super(continuation);
        this.this$0 = inboxNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchInboxData(this);
    }
}
