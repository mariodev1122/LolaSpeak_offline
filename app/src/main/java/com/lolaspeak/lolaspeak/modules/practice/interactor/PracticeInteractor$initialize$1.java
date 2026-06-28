package com.lolaspeak.lolaspeak.modules.practice.interactor;

import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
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

/* compiled from: PracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$initialize$1", f = "PracticeInteractor.kt", i = {2, 2, 3, 3}, l = {123, 125, 133, 137}, m = "invokeSuspend", n = {"episode", "video", "episode", "video"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class PracticeInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PracticeInteractor$initialize$1(PracticeInteractor practiceInteractor, Continuation<? super PracticeInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = practiceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PracticeInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PracticeInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0125, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$initialize$1.AnonymousClass1(r12.this$0, r3, null), r12) != r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        if (r13 == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        if (r13 == r0) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PracticeInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$initialize$1$1", f = "PracticeInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EpisodeData $episode;
        int label;
        final /* synthetic */ PracticeInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PracticeInteractor practiceInteractor, EpisodeData episodeData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = practiceInteractor;
            this.$episode = episodeData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$episode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PracticePresenterInput practicePresenterInput;
            boolean z;
            PracticePresenterInput practicePresenterInput2;
            PracticePresenterInput practicePresenterInput3;
            PracticePresenterInput practicePresenterInput4;
            SubtitlesService subtitlesService;
            LocalStorageInput localStorageInput;
            SubtitlesService subtitlesService2;
            LocalStorageInput localStorageInput2;
            boolean z2;
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            Source source;
            PracticePresenterInput practicePresenterInput5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.requestInitialPracticeMode();
                practicePresenterInput = this.this$0.presenter;
                String name = this.$episode.getName();
                z = this.this$0.nonePauseMode;
                practicePresenterInput.presentCounter(name, z);
                practicePresenterInput2 = this.this$0.presenter;
                practicePresenterInput2.prepareAudioTracks(this.$episode.getTimeline());
                if (Intrinsics.areEqual(this.$episode.getName(), "Remember yesterday?")) {
                    practicePresenterInput5 = this.this$0.presenter;
                    practicePresenterInput5.presentFirstEpisodeLocalVideo();
                } else {
                    practicePresenterInput3 = this.this$0.presenter;
                    practicePresenterInput3.presentVideo(this.$episode.getVideo());
                }
                practicePresenterInput4 = this.this$0.presenter;
                practicePresenterInput4.presentFavoritesButton(!Intrinsics.areEqual(this.$episode.getName(), "Remember yesterday?"));
                subtitlesService = this.this$0.subtitlesService;
                localStorageInput = this.this$0.localStorage;
                subtitlesService.setTranslationSubtitlesEnabledSetting(localStorageInput.translationsEnabled());
                subtitlesService2 = this.this$0.subtitlesService;
                localStorageInput2 = this.this$0.localStorage;
                subtitlesService2.setActorSubtitlesEnabledSetting(localStorageInput2.subtitlesEnabled());
                EpisodeMode episodeMode = EpisodeMode.PRACTICE;
                z2 = this.this$0.nonePauseMode;
                if (z2) {
                    episodeMode = EpisodeMode.ACTION;
                }
                mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                String name2 = this.$episode.getName();
                String courseTitle = this.$episode.getCourseTitle();
                source = this.this$0.activitySource;
                mixpanelAnalyticsInput.EPISODE_START(name2, courseTitle, episodeMode, source);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
