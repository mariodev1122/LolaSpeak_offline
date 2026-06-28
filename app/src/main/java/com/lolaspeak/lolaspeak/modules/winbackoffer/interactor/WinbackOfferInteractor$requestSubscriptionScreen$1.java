package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor;

import android.os.Build;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WinbackOfferInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractor$requestSubscriptionScreen$1", f = "WinbackOfferInteractor.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"cancellationFeedback"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class WinbackOfferInteractor$requestSubscriptionScreen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ WinbackOfferInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WinbackOfferInteractor$requestSubscriptionScreen$1(WinbackOfferInteractor winbackOfferInteractor, Continuation<? super WinbackOfferInteractor$requestSubscriptionScreen$1> continuation) {
        super(2, continuation);
        this.this$0 = winbackOfferInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WinbackOfferInteractor$requestSubscriptionScreen$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WinbackOfferInteractor$requestSubscriptionScreen$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        String str;
        WinbackOfferNetworkingInput winbackOfferNetworkingInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            list = this.this$0.cancellationReasons;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((UserComplaintReasonItem) obj2).isSelected()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((UserComplaintReasonItem) it.next()).getReason().toString());
            }
            ArrayList arrayList4 = arrayList3;
            str = this.this$0.reasonText;
            String str2 = Build.MANUFACTURER + " " + Build.MODEL;
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            CancelSubscriptionFeedbackData cancelSubscriptionFeedbackData = new CancelSubscriptionFeedbackData(arrayList4, str, RELEASE, BuildConfig.VERSION_NAME, str2, Source.WINBACK.toString(), null, 64, null);
            winbackOfferNetworkingInput = this.this$0.networking;
            this.L$0 = SpillingKt.nullOutSpilledVariable(cancelSubscriptionFeedbackData);
            this.label = 1;
            if (winbackOfferNetworkingInput.sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
