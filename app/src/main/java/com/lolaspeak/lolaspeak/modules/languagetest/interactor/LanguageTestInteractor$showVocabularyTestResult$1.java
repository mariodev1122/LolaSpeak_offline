package com.lolaspeak.lolaspeak.modules.languagetest.interactor;

import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LanguageTestInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1", f = "LanguageTestInteractor.kt", i = {}, l = {267, 273}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class LanguageTestInteractor$showVocabularyTestResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LanguageTestInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguageTestInteractor$showVocabularyTestResult$1(LanguageTestInteractor languageTestInteractor, Continuation<? super LanguageTestInteractor$showVocabularyTestResult$1> continuation) {
        super(2, continuation);
        this.this$0 = languageTestInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LanguageTestInteractor$showVocabularyTestResult$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LanguageTestInteractor$showVocabularyTestResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0073, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1.AnonymousClass1(r6.this$0, null), r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r7.saveVocabularyTestResult(new com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult(kotlin.collections.CollectionsKt.plus((java.util.Collection) r4, (java.lang.Iterable) r5)), r6) == r0) goto L15;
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L76
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor r7 = r6.this$0
            com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworkingInput r7 = com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor.access$getVocabularyTestNetworking$p(r7)
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult r1 = new com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor r4 = r6.this$0
            java.util.List r4 = com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor.access$getBeginnerVocabularyAnswers$p(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor r5 = r6.this$0
            java.util.List r5 = com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor.access$getIntermediateVocabularyAnswers$p(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r4 = kotlin.collections.CollectionsKt.plus(r4, r5)
            java.util.Collection r4 = (java.util.Collection) r4
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor r5 = r6.this$0
            java.util.List r5 = com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor.access$getAdvancedVocabularyAnswers$p(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r4 = kotlin.collections.CollectionsKt.plus(r4, r5)
            r1.<init>(r4)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.saveVocabularyTestResult(r1, r4)
            if (r7 != r0) goto L5a
            goto L75
        L5a:
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1$1 r1 = new com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1$1
            com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor r3 = r6.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
            if (r6 != r0) goto L76
        L75:
            return r0
        L76:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: LanguageTestInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1$1", f = "LanguageTestInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$showVocabularyTestResult$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LanguageTestInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LanguageTestInteractor languageTestInteractor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = languageTestInteractor;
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
            Pair calculateVocabSize;
            LanguageTestPresenterInput languageTestPresenterInput;
            MixpanelAnalyticsInput mixpanelAnalyticsInput;
            LanguageTestPresenterInput languageTestPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                calculateVocabSize = this.this$0.calculateVocabSize();
                if (calculateVocabSize != null) {
                    mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                    mixpanelAnalyticsInput.VOCABULARY_TEST_VIEW_RESULT();
                    languageTestPresenterInput2 = this.this$0.presenter;
                    languageTestPresenterInput2.presentVocabularyTestResult(((Number) calculateVocabSize.getFirst()).intValue(), ((Number) calculateVocabSize.getSecond()).intValue());
                } else {
                    languageTestPresenterInput = this.this$0.presenter;
                    languageTestPresenterInput.presentVocabularyTestResultHidden();
                    this.this$0.continueAfterVocabularyTestResult();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
