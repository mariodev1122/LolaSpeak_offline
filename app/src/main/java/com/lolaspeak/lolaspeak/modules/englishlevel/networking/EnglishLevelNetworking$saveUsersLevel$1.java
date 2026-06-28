package com.lolaspeak.lolaspeak.modules.englishlevel.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EnglishLevelNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking", f = "EnglishLevelNetworking.kt", i = {0}, l = {21}, m = "saveUsersLevel", n = {"level"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class EnglishLevelNetworking$saveUsersLevel$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EnglishLevelNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnglishLevelNetworking$saveUsersLevel$1(EnglishLevelNetworking englishLevelNetworking, Continuation<? super EnglishLevelNetworking$saveUsersLevel$1> continuation) {
        super(continuation);
        this.this$0 = englishLevelNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveUsersLevel(null, this);
    }
}
