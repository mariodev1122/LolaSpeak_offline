package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$fetchData$2", f = "StudyBuddyInteractor.kt", i = {0, 0, 0, 1, 1, 1}, l = {146, 147}, m = "invokeSuspend", n = {"$this$withContext", "studyBuddyDataDeferred", "studyBuddyVoiceOversDeferred", "$this$withContext", "studyBuddyDataDeferred", "studyBuddyVoiceOversDeferred"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$fetchData$2(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super StudyBuddyInteractor$fetchData$2> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StudyBuddyInteractor$fetchData$2 studyBuddyInteractor$fetchData$2 = new StudyBuddyInteractor$fetchData$2(this.this$0, continuation);
        studyBuddyInteractor$fetchData$2.L$0 = obj;
        return studyBuddyInteractor$fetchData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$fetchData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        Deferred async$default2;
        StudyBuddyInteractor studyBuddyInteractor;
        Deferred deferred;
        StudyBuddyInteractor studyBuddyInteractor2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.advancedFiltering = Random.INSTANCE.nextBoolean();
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StudyBuddyInteractor$fetchData$2$studyBuddyDataDeferred$1(this.this$0, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StudyBuddyInteractor$fetchData$2$studyBuddyVoiceOversDeferred$1(this.this$0, null), 3, null);
            studyBuddyInteractor = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = async$default2;
            this.L$3 = studyBuddyInteractor;
            this.label = 1;
            Object await = async$default.await(this);
            if (await != coroutine_suspended) {
                deferred = async$default;
                obj = await;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            studyBuddyInteractor2 = (StudyBuddyInteractor) this.L$3;
            ResultKt.throwOnFailure(obj);
            studyBuddyInteractor2.studyBuddyVoiceOvers = (StudyBuddyVoiceOversResponse) obj;
            return Unit.INSTANCE;
        }
        studyBuddyInteractor = (StudyBuddyInteractor) this.L$3;
        async$default2 = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        studyBuddyInteractor.studyBuddyData = (StudyBuddyDataResponse) obj;
        StudyBuddyInteractor studyBuddyInteractor3 = this.this$0;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
        this.L$3 = studyBuddyInteractor3;
        this.label = 2;
        Object await2 = async$default2.await(this);
        if (await2 != coroutine_suspended) {
            studyBuddyInteractor2 = studyBuddyInteractor3;
            obj = await2;
            studyBuddyInteractor2.studyBuddyVoiceOvers = (StudyBuddyVoiceOversResponse) obj;
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
