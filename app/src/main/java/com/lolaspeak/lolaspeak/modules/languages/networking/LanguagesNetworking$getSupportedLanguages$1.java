package com.lolaspeak.lolaspeak.modules.languages.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LanguagesNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking", f = "LanguagesNetworking.kt", i = {}, l = {13}, m = "getSupportedLanguages", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LanguagesNetworking$getSupportedLanguages$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LanguagesNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguagesNetworking$getSupportedLanguages$1(LanguagesNetworking languagesNetworking, Continuation<? super LanguagesNetworking$getSupportedLanguages$1> continuation) {
        super(continuation);
        this.this$0 = languagesNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSupportedLanguages(this);
    }
}
