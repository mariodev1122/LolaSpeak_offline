package com.lolaspeak.lolaspeak.modules.courselist.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CourseListNetworking.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworking", f = "CourseListNetworking.kt", i = {}, l = {9}, m = "getCourses", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class CourseListNetworking$getCourses$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CourseListNetworking this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CourseListNetworking$getCourses$1(CourseListNetworking courseListNetworking, Continuation<? super CourseListNetworking$getCourses$1> continuation) {
        super(continuation);
        this.this$0 = courseListNetworking;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCourses(this);
    }
}
