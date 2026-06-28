package com.lolaspeak.lolaspeak.modules.languagetest.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LanguageTestNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking", f = "LanguageTestNetworking.kt", i = {}, l = {13}, m = "getVocabularyTestData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LanguageTestNetworking$getVocabularyTestData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LanguageTestNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguageTestNetworking$getVocabularyTestData$1(LanguageTestNetworking languageTestNetworking, Continuation<? super LanguageTestNetworking$getVocabularyTestData$1> continuation) {
        super(continuation);
        this.this$0 = languageTestNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getVocabularyTestData(this);
    }
}
