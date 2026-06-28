package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import androidx.appcompat.app.AppCompatDelegate;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput;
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

/* compiled from: PronunciationInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$initialize$1", f = "PronunciationInteractor.kt", i = {3, 4}, l = {107, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 111, 152, 158}, m = "invokeSuspend", n = {"pronunciationData", "pronunciationData"}, s = {"L$0", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class PronunciationInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PronunciationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PronunciationInteractor$initialize$1(PronunciationInteractor pronunciationInteractor, Continuation<? super PronunciationInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = pronunciationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PronunciationInteractor$initialize$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PronunciationInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x028b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$initialize$1.AnonymousClass5(r28.this$0, null), r28) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x026a, code lost:
    
        if (r9.pronunciationStart(r10, r11, r12, r7, r28) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x006f, code lost:
    
        if (r2 == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0093, code lost:
    
        if (r2 == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00b7, code lost:
    
        if (r2 == r1) goto L90;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PronunciationInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$initialize$1$5", f = "PronunciationInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$initialize$1$5, reason: invalid class name */
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PronunciationInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(PronunciationInteractor pronunciationInteractor, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = pronunciationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PronunciationPresenterInput pronunciationPresenterInput;
            List<PronunciationPhraseItem> list;
            boolean z;
            PronunciationPresenterInput pronunciationPresenterInput2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.setRecognizerListener();
                this.this$0.setPronunciationListener();
                pronunciationPresenterInput = this.this$0.presenter;
                list = this.this$0.phrases;
                z = this.this$0.translationsEnabled;
                pronunciationPresenterInput.presentPhrases(list, z);
                pronunciationPresenterInput2 = this.this$0.presenter;
                pronunciationPresenterInput2.hideLoader();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
