package com.lolaspeak.lolaspeak.modules.favoritesadd.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FavoritesAddNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking", f = "FavoritesAddNetworking.kt", i = {0}, l = {13}, m = "addWordToFavorites", n = {"id"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FavoritesAddNetworking$addWordToFavorites$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FavoritesAddNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FavoritesAddNetworking$addWordToFavorites$1(FavoritesAddNetworking favoritesAddNetworking, Continuation<? super FavoritesAddNetworking$addWordToFavorites$1> continuation) {
        super(continuation);
        this.this$0 = favoritesAddNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.addWordToFavorites(0, this);
    }
}
