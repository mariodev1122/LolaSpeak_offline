package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor;

import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: JourneySectionsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersLevelResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1", f = "JourneySectionsListInteractor.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UsersLevelResponse>, Object> {
    int label;
    final /* synthetic */ JourneySectionsListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1(JourneySectionsListInteractor journeySectionsListInteractor, Continuation<? super JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = journeySectionsListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UsersLevelResponse> continuation) {
        return ((JourneySectionsListInteractor$initialize$1$usersLevelDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EnglishLevelNetworkingInput englishLevelNetworkingInput;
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
        englishLevelNetworkingInput = this.this$0.englishLevelNetworking;
        this.label = 1;
        Object usersLevel = englishLevelNetworkingInput.getUsersLevel(this);
        return usersLevel == coroutine_suspended ? coroutine_suspended : usersLevel;
    }
}
