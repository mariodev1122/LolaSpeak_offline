package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput;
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
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1", f = "EpisodeInfoInteractor.kt", i = {}, l = {47, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class EpisodeInfoInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ EpisodeInfoInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodeInfoInteractor$initialize$1(EpisodeInfoInteractor episodeInfoInteractor, Continuation<? super EpisodeInfoInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = episodeInfoInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeInfoInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EpisodeInfoInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0093, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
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
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L96
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            java.lang.Object r1 = r6.L$0
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r1 = (com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisodeInfoNetworking$p(r1)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r4 = r6.this$0
            int r4 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisodeId$p(r4)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r7.getEpisodeInfo(r4, r5)
            if (r7 != r0) goto L40
            goto L95
        L40:
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r7 = (com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData) r7
            if (r7 != 0) goto L4c
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r6 = r6.this$0
            r6.requestCloseActivity()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L4c:
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$setEpisode$p(r1, r7)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getMixpanelAnalytics$p(r7)
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r1 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r1 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisode$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r1 = r1.getCourseTitle()
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r3 = r6.this$0
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r3 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getEpisode$p(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r3 = r3.getName()
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r4 = r6.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r4 = com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor.access$getSource$p(r4)
            r7.EPISODE_INFO_OPENED(r1, r3, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1$1 r1 = new com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1$1
            com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor r3 = r6.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.L$0 = r4
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
            if (r6 != r0) goto L96
        L95:
            return r0
        L96:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: EpisodeInfoInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1$1", f = "EpisodeInfoInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractor$initialize$1$1, reason: invalid class name */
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                episodeInfoPresenterInput = this.this$0.presenter;
                episodeInfoData = this.this$0.episode;
                Intrinsics.checkNotNull(episodeInfoData);
                episodeInfoPresenterInput.presentButtons(episodeInfoData);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
