package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor;

import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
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

/* compiled from: EpisodeInfoInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1", f = "EpisodeInfoInteractor.kt", i = {1}, l = {132, 141}, m = "invokeSuspend", n = {"isCourseCompleted"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class EpisodeInfoInteractor$checkUserFeedbackNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ EpisodeInfoInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodeInfoInteractor$checkUserFeedbackNeeded$1(EpisodeInfoInteractor episodeInfoInteractor, Continuation<? super EpisodeInfoInteractor$checkUserFeedbackNeeded$1> continuation) {
        super(2, continuation);
        this.this$0 = episodeInfoInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeInfoInteractor$checkUserFeedbackNeeded$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EpisodeInfoInteractor$checkUserFeedbackNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0092, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r6 = r6.L$0
            com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo r6 = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L95
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisodeInfoNetworking$p(r7)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r1 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisode$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r1 = r1.getCourseId()
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.checkCourseIsCompleted(r1, r4)
            if (r7 != r0) goto L45
            goto L94
        L45:
            com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo r7 = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r7
            if (r7 == 0) goto L95
            boolean r1 = r7.getCoursePassed()
            if (r1 != r3) goto L95
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getLocalStorage$p(r1)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.services.user.UserInput r4 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getUser$p(r4)
            java.lang.String r4 = r4.getId()
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r5 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r5 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisode$p(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getCourseId()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r1.setCourseUserFeedbackShown(r4, r5, r3)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1$1 r3 = new com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1$1
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r4 = r6.this$0
            r5 = 0
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r6 != r0) goto L95
        L94:
            return r0
        L95:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: EpisodeInfoInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1$1", f = "EpisodeInfoInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$checkUserFeedbackNeeded$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeInfoInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EpisodeInfoInteractor episodeInfoInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = episodeInfoInteractor;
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
            EpisodeInfoPresenterInput episodeInfoPresenterInput;
            EpisodeInfoData episodeInfoData;
            EpisodeInfoData episodeInfoData2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                episodeInfoPresenterInput = this.this$0.presenter;
                FeedbackDialogKind feedbackDialogKind = FeedbackDialogKind.FEEDBACK_COURSE;
                episodeInfoData = this.this$0.episode;
                Intrinsics.checkNotNull(episodeInfoData);
                int id = episodeInfoData.getId();
                episodeInfoData2 = this.this$0.episode;
                Intrinsics.checkNotNull(episodeInfoData2);
                episodeInfoPresenterInput.presentFeedbackModal(feedbackDialogKind, id, episodeInfoData2.getCourseId());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
