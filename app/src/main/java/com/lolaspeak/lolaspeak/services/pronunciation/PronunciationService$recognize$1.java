package com.lolaspeak.lolaspeak.services.pronunciation;

import com.arthenica.ffmpegkit.FFmpegKit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PronunciationService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService$recognize$1", f = "PronunciationService.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationService$recognize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $exe;
    final /* synthetic */ String $preparedFilepath;
    final /* synthetic */ String $target;
    int label;
    final /* synthetic */ PronunciationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationService$recognize$1(String str, PronunciationService pronunciationService, String str2, String str3, Continuation<? super PronunciationService$recognize$1> continuation) {
        super(2, continuation);
        this.$exe = str;
        this.this$0 = pronunciationService;
        this.$preparedFilepath = str2;
        this.$target = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationService$recognize$1(this.$exe, this.this$0, this.$preparedFilepath, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationService$recognize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startServerSideRecognition;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FFmpegKit.execute(this.$exe);
            this.label = 1;
            startServerSideRecognition = this.this$0.startServerSideRecognition(this.$preparedFilepath, this.$target, this);
            if (startServerSideRecognition == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
