package com.lolaspeak.lolaspeak.networking;

import com.facebook.share.internal.ShareInternalUtility;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UploadService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.networking.UploadService", f = "UploadService.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {14, 16}, m = "uploadFile", n = {"sourcePath", "destinationPath", "staging", "sourcePath", "destinationPath", "staging", "taskSnapshot"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
/* loaded from: classes5.dex */
final class UploadService$uploadFile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UploadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UploadService$uploadFile$1(UploadService uploadService, Continuation<? super UploadService$uploadFile$1> continuation) {
        super(continuation);
        this.this$0 = uploadService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadFile(null, null, this);
    }
}
