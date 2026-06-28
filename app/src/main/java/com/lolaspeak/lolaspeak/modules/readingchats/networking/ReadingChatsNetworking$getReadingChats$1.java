package com.lolaspeak.lolaspeak.modules.readingchats.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ReadingChatsNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworking", f = "ReadingChatsNetworking.kt", i = {}, l = {9}, m = "getReadingChats", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class ReadingChatsNetworking$getReadingChats$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReadingChatsNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingChatsNetworking$getReadingChats$1(ReadingChatsNetworking readingChatsNetworking, Continuation<? super ReadingChatsNetworking$getReadingChats$1> continuation) {
        super(continuation);
        this.this$0 = readingChatsNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getReadingChats(this);
    }
}
