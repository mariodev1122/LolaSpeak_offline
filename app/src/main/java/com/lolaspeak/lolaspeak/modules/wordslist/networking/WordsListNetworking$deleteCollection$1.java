package com.lolaspeak.lolaspeak.modules.wordslist.networking;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WordsListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking", f = "WordsListNetworking.kt", i = {0}, l = {MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, m = "deleteCollection", n = {"packId"}, s = {"I$0"}, v = 1)
/* loaded from: classes5.dex */
final class WordsListNetworking$deleteCollection$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordsListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsListNetworking$deleteCollection$1(WordsListNetworking wordsListNetworking, Continuation<? super WordsListNetworking$deleteCollection$1> continuation) {
        super(continuation);
        this.this$0 = wordsListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteCollection(0, this);
    }
}
