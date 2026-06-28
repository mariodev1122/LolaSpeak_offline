package com.lolaspeak.lolaspeak.modules.familyplanlist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FamilyPlanListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking", f = "FamilyPlanListNetworking.kt", i = {}, l = {13}, m = "getFamilyplanData", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FamilyPlanListNetworking$getFamilyplanData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FamilyPlanListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FamilyPlanListNetworking$getFamilyplanData$1(FamilyPlanListNetworking familyPlanListNetworking, Continuation<? super FamilyPlanListNetworking$getFamilyplanData$1> continuation) {
        super(continuation);
        this.this$0 = familyPlanListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getFamilyplanData(this);
    }
}
