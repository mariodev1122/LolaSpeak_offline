package com.lolaspeak.lolaspeak.modules.journeysettings.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: JourneySettingsNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworking", f = "JourneySettingsNetworking.kt", i = {}, l = {13}, m = "getJourneyItemTypes", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneySettingsNetworking$getJourneyItemTypes$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JourneySettingsNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneySettingsNetworking$getJourneyItemTypes$1(JourneySettingsNetworking journeySettingsNetworking, Continuation<? super JourneySettingsNetworking$getJourneyItemTypes$1> continuation) {
        super(continuation);
        this.this$0 = journeySettingsNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getJourneyItemTypes(this);
    }
}
