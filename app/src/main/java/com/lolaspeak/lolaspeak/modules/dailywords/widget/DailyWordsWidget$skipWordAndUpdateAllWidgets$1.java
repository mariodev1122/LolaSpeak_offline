package com.lolaspeak.lolaspeak.modules.dailywords.widget;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DailyWordsWidget.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1", f = "DailyWordsWidget.kt", i = {0, 1, 2}, l = {147, 152, 154}, m = "invokeSuspend", n = {"localStorage", "localStorage", "localStorage"}, s = {"L$0", "L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class DailyWordsWidget$skipWordAndUpdateAllWidgets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DailyWordsWidget$skipWordAndUpdateAllWidgets$1(Context context, Continuation<? super DailyWordsWidget$skipWordAndUpdateAllWidgets$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyWordsWidget$skipWordAndUpdateAllWidgets$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DailyWordsWidget$skipWordAndUpdateAllWidgets$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0093, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1.AnonymousClass1(r7.$context, null), r7) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE.updateWidgetsData(r1, r7) == r0) goto L21;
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
            if (r1 == 0) goto L32
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r7.L$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r0 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L96
        L1a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L22:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L74
        L2a:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion r8 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE
            android.content.Context r1 = r7.$context
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r8 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.Companion.access$getLocalStorage(r8, r1)
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion r1 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput r1 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.Companion.access$getNetworking(r1)
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer r5 = new com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
            int r6 = r8.getDailyWordsWidgetWordId()
            r5.<init>(r6, r4)
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.L$0 = r8
            r7.label = r4
            r4 = 0
            java.lang.Object r1 = r1.saveSelectedWords(r5, r4, r6)
            if (r1 != r0) goto L5f
            goto L95
        L5f:
            r1 = r8
        L60:
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion r8 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r5
            r7.label = r3
            java.lang.Object r8 = r8.updateWidgetsData(r1, r4)
            if (r8 != r0) goto L74
            goto L95
        L74:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1$1 r3 = new com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1$1
            android.content.Context r4 = r7.$context
            r5 = 0
            r3.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r3, r4)
            if (r8 != r0) goto L96
        L95:
            return r0
        L96:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics$Companion r8 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics.INSTANCE
            android.content.Context r7 = r7.$context
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r7 = r8.createInstance(r7)
            r7.WIDGET_WORD_SKIP()
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: DailyWordsWidget.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1$1", f = "DailyWordsWidget.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$skipWordAndUpdateAllWidgets$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DailyWordsWidget.INSTANCE.redrawWidgets(this.$context);
            return Unit.INSTANCE;
        }
    }
}
