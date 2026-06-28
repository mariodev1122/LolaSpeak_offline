package com.lolaspeak.lolaspeak.modules.freespeaking.interactor;

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FreeSpeakingInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatListResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1", f = "FreeSpeakingInteractor.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeneratedAiChatListResponse>, Object> {
    int label;
    final /* synthetic */ FreeSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1(FreeSpeakingInteractor freeSpeakingInteractor, Continuation<? super FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = freeSpeakingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeneratedAiChatListResponse> continuation) {
        return ((FreeSpeakingInteractor$updateTopics$myTopicsResponseDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FreeSpeakingCategoryNetworkingInput freeSpeakingCategoryNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        freeSpeakingCategoryNetworkingInput = this.this$0.freeSpeakingCategoryNetworking;
        this.label = 1;
        Object generatedAiChatList = freeSpeakingCategoryNetworkingInput.getGeneratedAiChatList(this);
        return generatedAiChatList == coroutine_suspended ? coroutine_suspended : generatedAiChatList;
    }
}
