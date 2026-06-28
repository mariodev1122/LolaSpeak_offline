package com.lolaspeak.lolaspeak.modules.grammardetails.interactor;

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem;
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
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

/* compiled from: GrammarDetailsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor$initialize$1", f = "GrammarDetailsInteractor.kt", i = {0, 1, 1, 1}, l = {39, 56}, m = "invokeSuspend", n = {"language", "language", "grammarDetailsItems", "correctedTextToShow"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class GrammarDetailsInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GrammarDetailsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarDetailsInteractor$initialize$1(GrammarDetailsInteractor grammarDetailsInteractor, Continuation<? super GrammarDetailsInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = grammarDetailsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarDetailsInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrammarDetailsInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00fe, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor$initialize$1.AnonymousClass1(r12.this$0, r13, r5, null), r12) != r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrammarDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor$initialize$1$1", f = "GrammarDetailsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $correctedTextToShow;
        final /* synthetic */ List<GrammarDetailsItem> $grammarDetailsItems;
        int label;
        final /* synthetic */ GrammarDetailsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GrammarDetailsInteractor grammarDetailsInteractor, String str, List<GrammarDetailsItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = grammarDetailsInteractor;
            this.$correctedTextToShow = str;
            this.$grammarDetailsItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$correctedTextToShow, this.$grammarDetailsItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GrammarDetailsPresenterInput grammarDetailsPresenterInput;
            String str;
            String str2;
            boolean z;
            Source source;
            List<WordIndex> list;
            List<WordIndex> list2;
            GrammarDetailsPresenterInput grammarDetailsPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                grammarDetailsPresenterInput = this.this$0.presenter;
                str = this.this$0.originalText;
                str2 = this.this$0.recognizedText;
                String str3 = this.$correctedTextToShow;
                z = this.this$0.incorrectMeaning;
                source = this.this$0.source;
                list = this.this$0.mistakeIndices;
                list2 = this.this$0.improvedIndices;
                grammarDetailsPresenterInput.presentGrammarDetails(str, str2, str3, z, source, list, list2, this.$grammarDetailsItems);
                grammarDetailsPresenterInput2 = this.this$0.presenter;
                grammarDetailsPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
