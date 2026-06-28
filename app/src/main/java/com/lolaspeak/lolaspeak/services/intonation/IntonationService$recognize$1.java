package com.lolaspeak.lolaspeak.services.intonation;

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

/* compiled from: IntonationService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.intonation.IntonationService$recognize$1", f = "IntonationService.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class IntonationService$recognize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $exe;
    final /* synthetic */ String $preparedFilepath;
    final /* synthetic */ String $target;
    int label;
    final /* synthetic */ IntonationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IntonationService$recognize$1(String str, IntonationService intonationService, String str2, String str3, Continuation<? super IntonationService$recognize$1> continuation) {
        super(2, continuation);
        this.$exe = str;
        this.this$0 = intonationService;
        this.$preparedFilepath = str2;
        this.$target = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IntonationService$recognize$1(this.$exe, this.this$0, this.$preparedFilepath, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IntonationService$recognize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startIntonationRecognition;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FFmpegKit.execute(this.$exe);
            this.label = 1;
            startIntonationRecognition = this.this$0.startIntonationRecognition(this.$preparedFilepath, this.$target, this);
            if (startIntonationRecognition == coroutine_suspended) {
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
