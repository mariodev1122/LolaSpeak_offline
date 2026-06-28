package com.lolaspeak.lolaspeak.modules.studybuddy.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: StudyBuddyNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking", f = "StudyBuddyNetworking.kt", i = {0, 0}, l = {17}, m = "getStudyBuddyData", n = {"collaborative", "collaborativeInt"}, s = {"Z$0", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyNetworking$getStudyBuddyData$1 extends ContinuationImpl {
    int I$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StudyBuddyNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyNetworking$getStudyBuddyData$1(StudyBuddyNetworking studyBuddyNetworking, Continuation<? super StudyBuddyNetworking$getStudyBuddyData$1> continuation) {
        super(continuation);
        this.this$0 = studyBuddyNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getStudyBuddyData(false, this);
    }
}
