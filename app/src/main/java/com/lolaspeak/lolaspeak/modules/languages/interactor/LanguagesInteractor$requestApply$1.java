package com.lolaspeak.lolaspeak.modules.languages.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LanguagesInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$requestApply$1", f = "LanguagesInteractor.kt", i = {}, l = {121, 124}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LanguagesInteractor$requestApply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FirstLaunchListItem $currentLanguageItem;
    final /* synthetic */ boolean $isFirstStart;
    int label;
    final /* synthetic */ LanguagesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguagesInteractor$requestApply$1(boolean z, LanguagesInteractor languagesInteractor, FirstLaunchListItem firstLaunchListItem, Continuation<? super LanguagesInteractor$requestApply$1> continuation) {
        super(2, continuation);
        this.$isFirstStart = z;
        this.this$0 = languagesInteractor;
        this.$currentLanguageItem = firstLaunchListItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LanguagesInteractor$requestApply$1(this.$isFirstStart, this.this$0, this.$currentLanguageItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LanguagesInteractor$requestApply$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if (r6.eventLanguage(r5.$currentLanguageItem.getValue(), r5) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r6.languageChange(r5.$currentLanguageItem.getValue(), r5) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L65
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.$isFirstStart
            if (r6 == 0) goto L35
            com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r6 = com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor.access$getMixpanelAnalytics$p(r6)
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem r1 = r5.$currentLanguageItem
            java.lang.String r1 = r1.getValue()
            r6.FIRST_LAUNCH_LANGUAGE_SELECTED(r1)
            goto L4d
        L35:
            com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r6 = com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor.access$getInternalAnalyticsV2$p(r6)
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem r1 = r5.$currentLanguageItem
            java.lang.String r1 = r1.getValue()
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r3
            java.lang.Object r6 = r6.languageChange(r1, r4)
            if (r6 != r0) goto L4d
            goto L64
        L4d:
            com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor r6 = r5.this$0
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r6 = com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor.access$getInternalAnalytics$p(r6)
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem r1 = r5.$currentLanguageItem
            java.lang.String r1 = r1.getValue()
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r5 = r6.eventLanguage(r1, r3)
            if (r5 != r0) goto L65
        L64:
            return r0
        L65:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$requestApply$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
