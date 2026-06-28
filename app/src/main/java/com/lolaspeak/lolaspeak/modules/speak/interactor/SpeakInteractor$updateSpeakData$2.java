package com.lolaspeak.lolaspeak.modules.speak.interactor;

import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse;
import java.util.ArrayList;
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

/* compiled from: SpeakInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateSpeakData$2", f = "SpeakInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class SpeakInteractor$updateSpeakData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<SpeakListItem> $courseItems;
    final /* synthetic */ List<SpeakListItem> $freeSpeakingItems;
    final /* synthetic */ List<SpeakListItem> $pronunciationItems;
    final /* synthetic */ List<SpeakListItem> $readingChatItems;
    final /* synthetic */ SpeakResponse $speakData;
    int label;
    final /* synthetic */ SpeakInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakInteractor$updateSpeakData$2(SpeakInteractor speakInteractor, SpeakResponse speakResponse, List<SpeakListItem> list, List<SpeakListItem> list2, List<SpeakListItem> list3, List<SpeakListItem> list4, Continuation<? super SpeakInteractor$updateSpeakData$2> continuation) {
        super(2, continuation);
        this.this$0 = speakInteractor;
        this.$speakData = speakResponse;
        this.$freeSpeakingItems = list;
        this.$readingChatItems = list2;
        this.$courseItems = list3;
        this.$pronunciationItems = list4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeakInteractor$updateSpeakData$2(this.this$0, this.$speakData, this.$freeSpeakingItems, this.$readingChatItems, this.$courseItems, this.$pronunciationItems, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeakInteractor$updateSpeakData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        SpeakPresenterInput speakPresenterInput;
        SpeakPresenterInput speakPresenterInput2;
        SpeakPresenterInput speakPresenterInput3;
        SpeakPresenterInput speakPresenterInput4;
        SpeakPresenterInput speakPresenterInput5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            z = this.this$0.isInitialized;
            if (!z) {
                List<String> position = this.$speakData.getPosition();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = position.iterator();
                while (it.hasNext()) {
                    SpeakPracticeType parse = SpeakPracticeType.INSTANCE.parse((String) it.next());
                    if (parse != null) {
                        arrayList.add(parse);
                    }
                }
                speakPresenterInput5 = this.this$0.presenter;
                speakPresenterInput5.presentSectionsOrder(arrayList);
            }
            speakPresenterInput = this.this$0.presenter;
            speakPresenterInput.presentFreeSpeakingItems(this.$freeSpeakingItems);
            speakPresenterInput2 = this.this$0.presenter;
            speakPresenterInput2.presentReadingChatItems(this.$readingChatItems);
            speakPresenterInput3 = this.this$0.presenter;
            speakPresenterInput3.presentCourseItems(this.$courseItems);
            speakPresenterInput4 = this.this$0.presenter;
            speakPresenterInput4.presentPronunciationItems(this.$pronunciationItems);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
