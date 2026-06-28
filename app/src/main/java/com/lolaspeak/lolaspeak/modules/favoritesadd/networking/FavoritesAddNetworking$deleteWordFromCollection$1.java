package com.lolaspeak.lolaspeak.modules.favoritesadd.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FavoritesAddNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking", f = "FavoritesAddNetworking.kt", i = {0, 0}, l = {31}, m = "deleteWordFromCollection", n = {"packId", "wordId"}, s = {"I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class FavoritesAddNetworking$deleteWordFromCollection$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FavoritesAddNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FavoritesAddNetworking$deleteWordFromCollection$1(FavoritesAddNetworking favoritesAddNetworking, Continuation<? super FavoritesAddNetworking$deleteWordFromCollection$1> continuation) {
        super(continuation);
        this.this$0 = favoritesAddNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteWordFromCollection(0, 0, this);
    }
}
