package com.lolaspeak.lolaspeak.modules.journeysectionslist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneySectionsListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworking", f = "JourneySectionsListNetworking.kt", i = {}, l = {11}, m = "getJourneySections", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneySectionsListNetworking$getJourneySections$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneySectionsListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneySectionsListNetworking$getJourneySections$1(JourneySectionsListNetworking journeySectionsListNetworking, Continuation<? super JourneySectionsListNetworking$getJourneySections$1> continuation) {
        super(continuation);
        this.this$0 = journeySectionsListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getJourneySections(this);
    }
}
