package com.lolaspeak.lolaspeak.modules.languages.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LanguagesInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$prepareInitialData$1", f = "LanguagesInteractor.kt", i = {1, 1}, l = {44, 94}, m = "invokeSuspend", n = {"supportedLanguagesResponse", "userLanguagesMutable"}, s = {"L$0", "L$1"}, v = 1)
/* loaded from: classes5.dex */
final class LanguagesInteractor$prepareInitialData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $userLanguages;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LanguagesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguagesInteractor$prepareInitialData$1(LanguagesInteractor languagesInteractor, List<String> list, Continuation<? super LanguagesInteractor$prepareInitialData$1> continuation) {
        super(2, continuation);
        this.this$0 = languagesInteractor;
        this.$userLanguages = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LanguagesInteractor$prepareInitialData$1(this.this$0, this.$userLanguages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LanguagesInteractor$prepareInitialData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x023b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$prepareInitialData$1.AnonymousClass3(r12.this$0, null), r12) == r0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x023d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0039, code lost:
    
        if (r13 == r0) goto L80;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$prepareInitialData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$7(FirstLaunchListItem firstLaunchListItem) {
        return Intrinsics.areEqual(firstLaunchListItem.getValue(), UserLanguageHelper.ENG_LANG_CODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$8(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* compiled from: LanguagesInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$prepareInitialData$1$3", f = "LanguagesInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor$prepareInitialData$1$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LanguagesInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(LanguagesInteractor languagesInteractor, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = languagesInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LanguagesPresenterInput languagesPresenterInput;
            FirstLaunchListItem firstLaunchListItem;
            LanguagesPresenterInput languagesPresenterInput2;
            List<FirstLaunchListItem> list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                languagesPresenterInput = this.this$0.presenter;
                firstLaunchListItem = this.this$0.currentLanguageItem;
                languagesPresenterInput.presentContinueButtonEnabledState(firstLaunchListItem != null);
                languagesPresenterInput2 = this.this$0.presenter;
                list = this.this$0.languageList;
                languagesPresenterInput2.presentLanguages(list);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
