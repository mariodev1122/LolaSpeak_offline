package com.lolaspeak.lolaspeak.modules.journeysettings.interactor;

import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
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

/* compiled from: JourneySettingsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1", f = "JourneySettingsInteractor.kt", i = {0, 0, 1, 1, 1}, l = {73, 83}, m = "invokeSuspend", n = {"$this$launch", "itemTypes", "$this$launch", "itemTypes", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class JourneySettingsInteractor$saveJourneyItemTypes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ JourneySettingsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JourneySettingsInteractor$saveJourneyItemTypes$1(JourneySettingsInteractor journeySettingsInteractor, Continuation<? super JourneySettingsInteractor$saveJourneyItemTypes$1> continuation) {
        super(2, continuation);
        this.this$0 = journeySettingsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JourneySettingsInteractor$saveJourneyItemTypes$1 journeySettingsInteractor$saveJourneyItemTypes$1 = new JourneySettingsInteractor$saveJourneyItemTypes$1(this.this$0, continuation);
        journeySettingsInteractor$saveJourneyItemTypes$1.L$0 = obj;
        return journeySettingsInteractor$saveJourneyItemTypes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JourneySettingsInteractor$saveJourneyItemTypes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c9, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1.AnonymousClass2(r10.this$0, null), r10) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00cb, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r11 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r7 = 2
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L28
            if (r2 != r7) goto L20
            java.lang.Object r0 = r10.L$2
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r0 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r0
            java.lang.Object r10 = r10.L$1
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lcc
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L28:
            java.lang.Object r2 = r10.L$1
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r11)
        L2f:
            r8 = r2
            goto L7e
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor r11 = r10.this$0
            java.util.List r11 = com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor.access$getDisabledItemTypes$p(r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r11, r4)
            r2.<init>(r4)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r11 = r11.iterator()
        L4d:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L61
            java.lang.Object r4 = r11.next()
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r4 = (com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType) r4
            java.lang.String r4 = r4.getSettingsValue()
            r2.add(r4)
            goto L4d
        L61:
            java.util.List r2 = (java.util.List) r2
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor r11 = r10.this$0
            com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworkingInput r11 = com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor.access$getNetworking$p(r11)
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest r4 = new com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
            r4.<init>(r2)
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r10.L$0 = r1
            r10.L$1 = r2
            r10.label = r3
            java.lang.Object r11 = r11.saveJourneyItemTypes(r4, r5)
            if (r11 != r0) goto L2f
            goto Lcb
        L7e:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r11 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r11
            if (r11 == 0) goto Lcc
            boolean r2 = r11.getOk()
            if (r2 != r3) goto Lcc
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$1 r3 = new com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$1
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor r4 = r10.this$0
            r9 = 0
            r3.<init>(r4, r8, r9)
            r4 = r3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$2 r3 = new com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$2
            com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor r4 = r10.this$0
            r3.<init>(r4, r9)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r10.L$1 = r1
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$2 = r11
            r10.label = r7
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r4)
            if (r10 != r0) goto Lcc
        Lcb:
            return r0
        Lcc:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: JourneySettingsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$1", f = "JourneySettingsInteractor.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $itemTypes;
        int label;
        final /* synthetic */ JourneySettingsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JourneySettingsInteractor journeySettingsInteractor, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = journeySettingsInteractor;
            this.$itemTypes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$itemTypes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            InternalAnalyticsV2 internalAnalyticsV2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                mixpanelAnalyticsInput.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(this.$itemTypes);
                internalAnalyticsV2 = this.this$0.internalAnalyticsV2;
                this.label = 1;
                if (internalAnalyticsV2.journeySettingsSaveDisabledKinds(this.$itemTypes, this) == coroutine_suspended) {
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

    /* compiled from: JourneySettingsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$2", f = "JourneySettingsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor$saveJourneyItemTypes$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ JourneySettingsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JourneySettingsInteractor journeySettingsInteractor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = journeySettingsInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JourneySettingsPresenterInput journeySettingsPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                journeySettingsPresenterInput = this.this$0.presenter;
                journeySettingsPresenterInput.presentActivityResult();
                this.this$0.close(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
