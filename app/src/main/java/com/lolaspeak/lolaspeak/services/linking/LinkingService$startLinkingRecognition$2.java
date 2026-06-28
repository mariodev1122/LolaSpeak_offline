package com.lolaspeak.lolaspeak.services.linking;

import com.lolaspeak.lolaspeak.services.linking.LinkingServiceType;
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LinkingService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.linking.LinkingService$startLinkingRecognition$2", f = "LinkingService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LinkingService$startLinkingRecognition$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LinkingResponse $responseResult;
    int label;
    final /* synthetic */ LinkingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LinkingService$startLinkingRecognition$2(LinkingService linkingService, LinkingResponse linkingResponse, Continuation<? super LinkingService$startLinkingRecognition$2> continuation) {
        super(2, continuation);
        this.this$0 = linkingService;
        this.$responseResult = linkingResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LinkingService$startLinkingRecognition$2(this.this$0, this.$responseResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LinkingService$startLinkingRecognition$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkingServiceType.LinkingListener linkingListener;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            linkingListener = this.this$0.listener;
            if (linkingListener == null) {
                return null;
            }
            LinkingResponse linkingResponse = this.$responseResult;
            Intrinsics.checkNotNull(linkingResponse);
            linkingListener.onRecognized(linkingResponse);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
