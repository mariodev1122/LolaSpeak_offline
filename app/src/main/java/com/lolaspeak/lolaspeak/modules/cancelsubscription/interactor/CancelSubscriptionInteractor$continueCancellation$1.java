package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CancelSubscriptionInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor$continueCancellation$1", f = "CancelSubscriptionInteractor.kt", i = {0, 1}, l = {73, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, m = "invokeSuspend", n = {"cancellationFeedback", "cancellationFeedback"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class CancelSubscriptionInteractor$continueCancellation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CancelSubscriptionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CancelSubscriptionInteractor$continueCancellation$1(CancelSubscriptionInteractor cancelSubscriptionInteractor, Continuation<? super CancelSubscriptionInteractor$continueCancellation$1> continuation) {
        super(2, continuation);
        this.this$0 = cancelSubscriptionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CancelSubscriptionInteractor$continueCancellation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CancelSubscriptionInteractor$continueCancellation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00ef, code lost:
    
        if (r5.eventCancelSubscriptionView(1, r17) == r1) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2a
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r0 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData r0 = (com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData) r0
            kotlin.ResultKt.throwOnFailure(r18)
            goto Lf2
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            java.lang.Object r2 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData r2 = (com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData) r2
            kotlin.ResultKt.throwOnFailure(r18)
            goto Lda
        L2a:
            kotlin.ResultKt.throwOnFailure(r18)
            com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor r2 = r0.this$0
            java.util.List r2 = com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor.access$getCancellationReasons$p(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r2 = r2.iterator()
        L40:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L57
            java.lang.Object r6 = r2.next()
            r7 = r6
            com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem r7 = (com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem) r7
            boolean r7 = r7.isSelected()
            if (r7 == 0) goto L40
            r5.add(r6)
            goto L40
        L57:
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r2 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r6)
            r2.<init>(r6)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r5 = r5.iterator()
        L6c:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L84
            java.lang.Object r6 = r5.next()
            com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem r6 = (com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem) r6
            com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason r6 = r6.getReason()
            java.lang.String r6 = r6.toString()
            r2.add(r6)
            goto L6c
        L84:
            r8 = r2
            java.util.List r8 = (java.util.List) r8
            com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor r2 = r0.this$0
            java.lang.String r9 = com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor.access$getReasonText$p(r2)
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r5 = android.os.Build.MODEL
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.String r6 = " "
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r12 = r2.toString()
            java.lang.String r10 = android.os.Build.VERSION.RELEASE
            java.lang.String r2 = "RELEASE"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r2 = com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source.SETTINGS
            java.lang.String r13 = r2.toString()
            com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData r7 = new com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
            r15 = 64
            r16 = 0
            java.lang.String r11 = "12.12.1"
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor r2 = r0.this$0
            com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworkingInput r2 = com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor.access$getNetworking$p(r2)
            r5 = r0
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r2 = r2.sendSubscriptionCancellationFeedback(r7, r5)
            if (r2 != r1) goto Ld9
            goto Lf1
        Ld9:
            r2 = r7
        Lda:
            com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor r5 = r0.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r5 = com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor.access$getInternalAnalytics$p(r5)
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r0 = r5.eventCancelSubscriptionView(r4, r6)
            if (r0 != r1) goto Lf2
        Lf1:
            return r1
        Lf2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractor$continueCancellation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
