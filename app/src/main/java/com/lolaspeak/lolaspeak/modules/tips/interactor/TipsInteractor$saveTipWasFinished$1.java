package com.lolaspeak.lolaspeak.modules.tips.interactor;

import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TipsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$saveTipWasFinished$1", f = "TipsInteractor.kt", i = {}, l = {516, 520, 522, 526, 530, 543, 546}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class TipsInteractor$saveTipWasFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $shouldCloseModule;
    final /* synthetic */ TipData $tipData;
    int label;
    final /* synthetic */ TipsInteractor this$0;

    /* compiled from: TipsInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TipsSource.values().length];
            try {
                iArr[TipsSource.EPISODE_TIPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TipsSource.JOURNEY_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TipsSource.WATCH_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TipsInteractor$saveTipWasFinished$1(TipsInteractor tipsInteractor, TipData tipData, boolean z, Continuation<? super TipsInteractor$saveTipWasFinished$1> continuation) {
        super(2, continuation);
        this.this$0 = tipsInteractor;
        this.$tipData = tipData;
        this.$shouldCloseModule = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TipsInteractor$saveTipWasFinished$1(this.this$0, this.$tipData, this.$shouldCloseModule, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TipsInteractor$saveTipWasFinished$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0111, code lost:
    
        if (r9.watchVideoFinish(r1, r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x012c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x012a, code lost:
    
        if (r9.tipsFinish(r1, r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00db, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$saveTipWasFinished$1.AnonymousClass1(r8.this$0, null), r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (r9.eventWatchVideoFinished(r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (r9.eventTipFinished(r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        if (r9.saveWatchProgress(new com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData(r5, true, r6, r7), r8) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        if (r9.saveTipProgress(new com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData(r5, true, r6), r8) == r0) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$saveTipWasFinished$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: TipsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$saveTipWasFinished$1$1", f = "TipsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor$saveTipWasFinished$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TipsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TipsInteractor tipsInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = tipsInteractor;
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
            TipsSource tipsSource;
            TipsData tipsData;
            TipsPresenterInput tipsPresenterInput;
            TipsPresenterInput tipsPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                tipsSource = this.this$0.tipsSource;
                if (tipsSource != TipsSource.JOURNEY_VIDEO) {
                    tipsData = this.this$0.tipsData;
                    if ((tipsData != null ? tipsData.getNextVideo() : null) != null) {
                        this.this$0.nextVideoModalVisible = true;
                        tipsPresenterInput = this.this$0.presenter;
                        tipsPresenterInput.showNextVideoModal();
                        tipsPresenterInput2 = this.this$0.presenter;
                        tipsPresenterInput2.startNextVideoTimer();
                        return Unit.INSTANCE;
                    }
                }
                this.this$0.closeModule();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
