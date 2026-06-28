package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1", f = "StudyBuddyInteractor.kt", i = {0}, l = {676}, m = "invokeSuspend", n = {"newWords"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ StudyBuddyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1(StudyBuddyInteractor studyBuddyInteractor, Continuation<? super StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1> continuation) {
        super(2, continuation);
        this.this$0 = studyBuddyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StudyBuddyInteractor$saveNewWordsResults$2$analyticsJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StudyBuddyDataResponse studyBuddyDataResponse;
        StudyBuddyDataResponse studyBuddyDataResponse2;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        boolean z;
        List<StudyBuddyWordResult> list;
        List list2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            studyBuddyDataResponse = this.this$0.studyBuddyData;
            if (studyBuddyDataResponse != null) {
                studyBuddyDataResponse2 = this.this$0.studyBuddyData;
                Intrinsics.checkNotNull(studyBuddyDataResponse2);
                List<StudyBuddyWord> words = studyBuddyDataResponse2.getWords();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : words) {
                    if (!((StudyBuddyWord) obj2).getFromProgress()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
                z = this.this$0.advancedFiltering;
                list = this.this$0.newWordsResults;
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList2);
                this.label = 1;
                if (internalAnalyticsV2Input.studyBuddyNewWordsTest(z, arrayList2, list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        list2 = this.this$0.newWordsResults;
        list2.clear();
        return Unit.INSTANCE;
    }
}
