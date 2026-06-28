package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import com.google.zxing.pdf417.PDF417Common;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput;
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

/* compiled from: FirstLaunchInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1", f = "FirstLaunchInteractor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {84, 85, 86, 87, 88, PDF417Common.MAX_ROWS_IN_BARCODE, 94, 102}, m = "invokeSuspend", n = {"$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "howDidYouFindAndAgeData", "$this$launch", "data", "strugglesResponse", "howsResponse", "whysResponse", "howDidYouFindAndAgeResponse", "subscriptionDataResponse", "howDidYouFindAndAgeData", "subscriptionData", "pages", "isFamilyMember"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"}, v = 1)
/* loaded from: classes5.dex */
final class FirstLaunchInteractor$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ FirstLaunchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchInteractor$initialize$1(FirstLaunchInteractor firstLaunchInteractor, Continuation<? super FirstLaunchInteractor$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = firstLaunchInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FirstLaunchInteractor$initialize$1 firstLaunchInteractor$initialize$1 = new FirstLaunchInteractor$initialize$1(this.this$0, continuation);
        firstLaunchInteractor$initialize$1.L$0 = obj;
        return firstLaunchInteractor$initialize$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirstLaunchInteractor$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x040d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1.AnonymousClass1(r16.this$0, r8, null), r16) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x037f, code lost:
    
        if (r12 != r1) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x02cd, code lost:
    
        if (r5 == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0288, code lost:
    
        if (r5 == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0247, code lost:
    
        if (r5 == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0206, code lost:
    
        if (r5 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0322  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FirstLaunchInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1$1", f = "FirstLaunchInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractor$initialize$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<FirstLaunchPageItem> $pages;
        int label;
        final /* synthetic */ FirstLaunchInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FirstLaunchInteractor firstLaunchInteractor, List<FirstLaunchPageItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = firstLaunchInteractor;
            this.$pages = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$pages, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FirstLaunchPresenterInput firstLaunchPresenterInput;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                firstLaunchPresenterInput = this.this$0.presenter;
                firstLaunchPresenterInput.presentPager(this.$pages);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
