package com.lolaspeak.lolaspeak.modules.languagetest.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse;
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

/* compiled from: LanguageTestInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1", f = "LanguageTestInteractor.kt", i = {1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX, 85, 91, 96, 101, 106}, m = "invokeSuspend", n = {"vocabularyTestData", "vocabularyTestPages", "vocabularyTestData", "vocabularyTestPages", "vocabularyTestData", "vocabularyTestPages", "grammarTestData", "vocabularyTestData", "vocabularyTestPages", "grammarTestData", "vocabularyTestData", "vocabularyTestPages", "grammarTestData", "lexicalTestData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
/* loaded from: classes5.dex */
final class LanguageTestInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ LanguageTestInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguageTestInteractor$initialize$1(LanguageTestInteractor languageTestInteractor, Continuation<? super LanguageTestInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = languageTestInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LanguageTestInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LanguageTestInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0208, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1.AnonymousClass4(r8.this$0, r9, null), r8) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x01c3, code lost:
    
        if (r9 != r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x019e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1.AnonymousClass3(r8.this$0, r1, null), r8) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x015d, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0085, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0141  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: LanguageTestInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$2", f = "LanguageTestInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<VocabularyTestPage> $vocabularyTestPages;
        int label;
        final /* synthetic */ LanguageTestInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LanguageTestInteractor languageTestInteractor, List<VocabularyTestPage> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = languageTestInteractor;
            this.$vocabularyTestPages = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$vocabularyTestPages, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LanguageTestPresenterInput languageTestPresenterInput;
            LanguageTestPresenterInput languageTestPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                languageTestPresenterInput = this.this$0.presenter;
                languageTestPresenterInput.presentVocabularyPages(this.$vocabularyTestPages);
                languageTestPresenterInput2 = this.this$0.presenter;
                languageTestPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: LanguageTestInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$3", f = "LanguageTestInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrammarTestDataResponse $grammarTestData;
        int label;
        final /* synthetic */ LanguageTestInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(LanguageTestInteractor languageTestInteractor, GrammarTestDataResponse grammarTestDataResponse, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = languageTestInteractor;
            this.$grammarTestData = grammarTestDataResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$grammarTestData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LanguageTestPresenterInput languageTestPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                languageTestPresenterInput = this.this$0.presenter;
                languageTestPresenterInput.presentGrammarPages(this.$grammarTestData.getGrammarTest());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: LanguageTestInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$4", f = "LanguageTestInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor$initialize$1$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LexicalTestDataResponse $lexicalTestData;
        int label;
        final /* synthetic */ LanguageTestInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(LanguageTestInteractor languageTestInteractor, LexicalTestDataResponse lexicalTestDataResponse, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = languageTestInteractor;
            this.$lexicalTestData = lexicalTestDataResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$lexicalTestData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LanguageTestPresenterInput languageTestPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                languageTestPresenterInput = this.this$0.presenter;
                languageTestPresenterInput.presentLexicalPages(this.$lexicalTestData.getData());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
