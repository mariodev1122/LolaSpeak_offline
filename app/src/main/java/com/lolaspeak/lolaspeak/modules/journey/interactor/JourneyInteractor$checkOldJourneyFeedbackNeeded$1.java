package com.lolaspeak.lolaspeak.modules.journey.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput;
import io.sentry.HttpStatusCodeRange;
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

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1", f = "JourneyInteractor.kt", i = {1, 2}, l = {HttpStatusCodeRange.DEFAULT_MAX, TypedValues.MotionType.TYPE_DRAW_PATH, 616}, m = "invokeSuspend", n = {"isCourseCompleted", "isCourseCompleted"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class JourneyInteractor$checkOldJourneyFeedbackNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ JourneyInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneyInteractor$checkOldJourneyFeedbackNeeded$1(JourneyInteractor journeyInteractor, Continuation<? super JourneyInteractor$checkOldJourneyFeedbackNeeded$1> continuation) {
        super(2, continuation);
        this.this$0 = journeyInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JourneyInteractor$checkOldJourneyFeedbackNeeded$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneyInteractor$checkOldJourneyFeedbackNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x008f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1.AnonymousClass1(r7.this$0, null), r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b2, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1.AnonymousClass2(r7.this$0, null), r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r8 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo r7 = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb3
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r8 = r7.this$0
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput r8 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getJourneyNetworking$p(r8)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r1 = r7.this$0
            java.lang.Integer r1 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLastCourseId$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r1 = r1.intValue()
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            java.lang.Object r8 = r8.checkCourseIsCompleted(r1, r5)
            if (r8 != r0) goto L49
            goto Lb2
        L49:
            com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo r8 = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r8
            r1 = 0
            if (r8 == 0) goto L92
            boolean r5 = r8.getCoursePassed()
            if (r5 != r4) goto L92
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r2 = r7.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r2 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLocalStorage$p(r2)
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r5 = r7.this$0
            com.lolaspeak.lolaspeak.services.user.UserInput r5 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getUser$p(r5)
            java.lang.String r5 = r5.getId()
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r6 = r7.this$0
            java.lang.Integer r6 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.access$getLastCourseId$p(r6)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r2.setCourseUserFeedbackShown(r5, r6, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$1 r4 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$1
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r5 = r7.this$0
            r4.<init>(r5, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r1)
            if (r7 != r0) goto Lb3
            goto Lb2
        L92:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$2 r4 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$2
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor r5 = r7.this$0
            r4.<init>(r5, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r1)
            if (r7 != r0) goto Lb3
        Lb2:
            return r0
        Lb3:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: JourneyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$1", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ JourneyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JourneyInteractor journeyInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = journeyInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JourneyPresenterInput journeyPresenterInput;
            Integer num;
            Integer num2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                journeyPresenterInput = this.this$0.presenter;
                FeedbackDialogKind feedbackDialogKind = FeedbackDialogKind.FEEDBACK_COURSE;
                num = this.this$0.lastEpisodeId;
                Intrinsics.checkNotNull(num);
                int intValue = num.intValue();
                num2 = this.this$0.lastCourseId;
                Intrinsics.checkNotNull(num2);
                journeyPresenterInput.presentFeedbackModal(feedbackDialogKind, intValue, num2.intValue());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: JourneyInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$2", f = "JourneyInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$checkOldJourneyFeedbackNeeded$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ JourneyInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JourneyInteractor journeyInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = journeyInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.showFiveStarRateFeedback();
            return Unit.INSTANCE;
        }
    }
}
