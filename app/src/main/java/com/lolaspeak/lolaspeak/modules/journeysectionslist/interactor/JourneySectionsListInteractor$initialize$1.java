package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput;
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

/* compiled from: JourneySectionsListInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1", f = "JourneySectionsListInteractor.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {37, 38, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {"$this$launch", "journeySectionsDeferred", "usersLevelDeferred", "$this$launch", "journeySectionsDeferred", "usersLevelDeferred", "journeySectionsResponse", "$this$launch", "journeySectionsDeferred", "usersLevelDeferred", "journeySectionsResponse", "currentEnglishLevel", "journeySections", "currentSectionIndex"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneySectionsListInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ JourneySectionsListInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneySectionsListInteractor$initialize$1(JourneySectionsListInteractor journeySectionsListInteractor, Continuation<? super JourneySectionsListInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = journeySectionsListInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JourneySectionsListInteractor$initialize$1 journeySectionsListInteractor$initialize$1 = new JourneySectionsListInteractor$initialize$1(this.this$0, continuation);
        journeySectionsListInteractor$initialize$1.L$0 = obj;
        return journeySectionsListInteractor$initialize$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneySectionsListInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0190, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1.AnonymousClass2(r18.this$0, r14, r15, r16, null), r18) == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c5, code lost:
    
        if (r7 == r1) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: JourneySectionsListInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1$2", f = "JourneySectionsListInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EnglishLevel $currentEnglishLevel;
        final /* synthetic */ int $currentSectionIndex;
        final /* synthetic */ List<JourneySectionsListItem> $journeySections;
        int label;
        final /* synthetic */ JourneySectionsListInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JourneySectionsListInteractor journeySectionsListInteractor, EnglishLevel englishLevel, List<JourneySectionsListItem> list, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = journeySectionsListInteractor;
            this.$currentEnglishLevel = englishLevel;
            this.$journeySections = list;
            this.$currentSectionIndex = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$currentEnglishLevel, this.$journeySections, this.$currentSectionIndex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JourneySectionsListPresenterInput journeySectionsListPresenterInput;
            JourneySectionsListPresenterInput journeySectionsListPresenterInput2;
            JourneySectionsListPresenterInput journeySectionsListPresenterInput3;
            JourneySectionsListPresenterInput journeySectionsListPresenterInput4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                journeySectionsListPresenterInput = this.this$0.presenter;
                journeySectionsListPresenterInput.presentEnglishLevel(this.$currentEnglishLevel);
                journeySectionsListPresenterInput2 = this.this$0.presenter;
                journeySectionsListPresenterInput2.presentJourneySections(this.$journeySections);
                journeySectionsListPresenterInput3 = this.this$0.presenter;
                journeySectionsListPresenterInput3.presentCurrentSection(this.$currentSectionIndex);
                journeySectionsListPresenterInput4 = this.this$0.presenter;
                journeySectionsListPresenterInput4.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
