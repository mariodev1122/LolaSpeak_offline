package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent;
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

/* compiled from: CustomPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$2", f = "CustomPracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class CustomPracticeInteractor$updatePromptItems$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CustomPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomPracticeInteractor$updatePromptItems$2(CustomPracticeInteractor customPracticeInteractor, Continuation<? super CustomPracticeInteractor$updatePromptItems$2> continuation) {
        super(2, continuation);
        this.this$0 = customPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomPracticeInteractor$updatePromptItems$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CustomPracticeInteractor$updatePromptItems$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CustomPracticePresenterInput customPracticePresenterInput;
        GeneratedAiContent generatedAiContent;
        List<SearchPromptItem> searchPromptItems;
        boolean z;
        AiContentDisplayData buildAiContentDisplayData;
        CustomPracticePresenterInput customPracticePresenterInput2;
        List<SearchPromptItem> searchPromptItems2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            customPracticePresenterInput = this.this$0.presenter;
            CustomPracticeInteractor customPracticeInteractor = this.this$0;
            generatedAiContent = customPracticeInteractor.lastGeneratedAiContent;
            boolean z2 = false;
            searchPromptItems = customPracticeInteractor.getSearchPromptItems(generatedAiContent != null);
            customPracticePresenterInput.presentBottomPromptItems(searchPromptItems);
            z = this.this$0.isHistoryMode;
            if (z) {
                buildAiContentDisplayData = this.this$0.buildAiContentDisplayData();
                if (buildAiContentDisplayData != null) {
                    z2 = buildAiContentDisplayData.getCompleted() > 0;
                }
                customPracticePresenterInput2 = this.this$0.presenter;
                searchPromptItems2 = this.this$0.getSearchPromptItems(z2);
                customPracticePresenterInput2.presentTopPromptItems(searchPromptItems2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
