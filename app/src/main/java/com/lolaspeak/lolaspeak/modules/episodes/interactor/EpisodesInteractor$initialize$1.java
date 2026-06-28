package com.lolaspeak.lolaspeak.modules.episodes.interactor;

import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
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

/* compiled from: EpisodesInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1", f = "EpisodesInteractor.kt", i = {}, l = {39, 43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class EpisodesInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ EpisodesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodesInteractor$initialize$1(EpisodesInteractor episodesInteractor, Continuation<? super EpisodesInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = episodesInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodesInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EpisodesInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0078, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r7 == r0) goto L17;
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L79
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r1 = r6.L$0
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r1 = (com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3f
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$getNetworking$p(r1)
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r4 = r6.this$0
            int r4 = com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$getCourseId$p(r4)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r7.getCourse(r4, r5)
            if (r7 != r0) goto L3f
            goto L78
        L3f:
            com.lolaspeak.lolaspeak.networking.model.episodes.CourseData r7 = (com.lolaspeak.lolaspeak.networking.model.episodes.CourseData) r7
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$setCourse$p(r1, r7)
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodes.CourseData r7 = com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$getCourse$p(r7)
            if (r7 == 0) goto L79
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$getMixpanelAnalytics$p(r7)
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r1 = r6.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor.access$getCourseId$p(r1)
            r7.SPEAK_EXPERIENCES_EPISODE_LIST(r1)
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1$1 r1 = new com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor r3 = r6.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.L$0 = r4
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
            if (r6 != r0) goto L79
        L78:
            return r0
        L79:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: EpisodesInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1$1", f = "EpisodesInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodesInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EpisodesInteractor episodesInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = episodesInteractor;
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
            EpisodesPresenterInput episodesPresenterInput;
            CourseData courseData;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                episodesPresenterInput = this.this$0.presenter;
                courseData = this.this$0.course;
                Intrinsics.checkNotNull(courseData);
                episodesPresenterInput.presentInitialData(courseData);
                this.this$0.showOscarModal();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
