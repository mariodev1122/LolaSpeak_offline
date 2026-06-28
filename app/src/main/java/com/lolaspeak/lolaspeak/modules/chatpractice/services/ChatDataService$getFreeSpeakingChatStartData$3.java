package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: ChatDataService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$getFreeSpeakingChatStartData$3", f = "ChatDataService.kt", i = {0}, l = {286}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class ChatDataService$getFreeSpeakingChatStartData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ChatMessageItem> $messages;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChatDataService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatDataService$getFreeSpeakingChatStartData$3(List<ChatMessageItem> list, ChatDataService chatDataService, Continuation<? super ChatDataService$getFreeSpeakingChatStartData$3> continuation) {
        super(2, continuation);
        this.$messages = list;
        this.this$0 = chatDataService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatDataService$getFreeSpeakingChatStartData$3 chatDataService$getFreeSpeakingChatStartData$3 = new ChatDataService$getFreeSpeakingChatStartData$3(this.$messages, this.this$0, continuation);
        chatDataService$getFreeSpeakingChatStartData$3.L$0 = obj;
        return chatDataService$getFreeSpeakingChatStartData$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatDataService$getFreeSpeakingChatStartData$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job launch$default;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<ChatMessageItem> list = this.$messages;
            ChatDataService chatDataService = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatDataService$getFreeSpeakingChatStartData$3$1$1(chatDataService, (ChatMessageItem) it.next(), null), 3, null);
                arrayList.add(launch$default);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (AwaitKt.joinAll(arrayList, this) == coroutine_suspended) {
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
