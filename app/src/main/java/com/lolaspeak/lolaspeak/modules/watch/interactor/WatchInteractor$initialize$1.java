package com.lolaspeak.lolaspeak.modules.watch.interactor;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData;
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

/* compiled from: WatchInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor$initialize$1", f = "WatchInteractor.kt", i = {1, 1}, l = {98, ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", n = {"watchPacksData", "watchPackItems"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class WatchInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WatchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WatchInteractor$initialize$1(WatchInteractor watchInteractor, Continuation<? super WatchInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = watchInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor$initialize$1.AnonymousClass4(r25.this$0, r5, r2, null), r25) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01c3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x003d, code lost:
    
        if (r2 == r1) goto L50;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WatchInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor$initialize$1$4", f = "WatchInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractor$initialize$1$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<WatchPackItem> $watchPackItems;
        final /* synthetic */ WatchPacksData $watchPacksData;
        int label;
        final /* synthetic */ WatchInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(WatchInteractor watchInteractor, List<WatchPackItem> list, WatchPacksData watchPacksData, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = watchInteractor;
            this.$watchPackItems = list;
            this.$watchPacksData = watchPacksData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$watchPackItems, this.$watchPacksData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WatchPresenterInput watchPresenterInput;
            WatchPresenterInput watchPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                watchPresenterInput = this.this$0.presenter;
                watchPresenterInput.presentWatchList(this.$watchPackItems, this.$watchPacksData.getRecommendedVideos());
                watchPresenterInput2 = this.this$0.presenter;
                watchPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
