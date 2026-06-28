package com.lolaspeak.lolaspeak.modules.freespeaking.interactor;

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput;
import java.util.Iterator;
import java.util.List;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor$updateTopics$2", f = "FreeSpeakingInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class FreeSpeakingInteractor$updateTopics$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<FreeSpeakingCategoryItem> $allCategoryItems;
    int label;
    final /* synthetic */ FreeSpeakingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeSpeakingInteractor$updateTopics$2(FreeSpeakingInteractor freeSpeakingInteractor, List<FreeSpeakingCategoryItem> list, Continuation<? super FreeSpeakingInteractor$updateTopics$2> continuation) {
        super(2, continuation);
        this.this$0 = freeSpeakingInteractor;
        this.$allCategoryItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeSpeakingInteractor$updateTopics$2(this.this$0, this.$allCategoryItems, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FreeSpeakingInteractor$updateTopics$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        FreeSpeakingPresenterInput freeSpeakingPresenterInput;
        List<FreeSpeakingSelectedTopicItem> list2;
        FreeSpeakingPresenterInput freeSpeakingPresenterInput2;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.updateStartTopicItemButton();
            list = this.this$0.freeSpeakingSelectedTopicItems;
            FreeSpeakingInteractor freeSpeakingInteractor = this.this$0;
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                int id = ((FreeSpeakingSelectedTopicItem) it.next()).getId();
                i = freeSpeakingInteractor.currentSelectedTopicItemId;
                if (id == i) {
                    break;
                }
                i2++;
            }
            freeSpeakingPresenterInput = this.this$0.presenter;
            list2 = this.this$0.freeSpeakingSelectedTopicItems;
            freeSpeakingPresenterInput.presentSelectedTopicItems(list2, i2);
            freeSpeakingPresenterInput2 = this.this$0.presenter;
            freeSpeakingPresenterInput2.presentCategoryItems(this.$allCategoryItems);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
