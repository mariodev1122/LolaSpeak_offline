package com.lolaspeak.lolaspeak.modules.studybuddy.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: StudyBuddyNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking", f = "StudyBuddyNetworking.kt", i = {}, l = {LockFreeTaskQueueCore.FROZEN_SHIFT}, m = "notifyStudyBuddyFinished", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyNetworking$notifyStudyBuddyFinished$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StudyBuddyNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyNetworking$notifyStudyBuddyFinished$1(StudyBuddyNetworking studyBuddyNetworking, Continuation<? super StudyBuddyNetworking$notifyStudyBuddyFinished$1> continuation) {
        super(continuation);
        this.this$0 = studyBuddyNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.notifyStudyBuddyFinished(this);
    }
}
