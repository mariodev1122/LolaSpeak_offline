package com.lolaspeak.lolaspeak.modules.main.interactor;

import com.google.firebase.auth.EmailAuthProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MainInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor", f = "MainInteractor.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6}, l = {239, 242, 245, 247, 249, 253, 260}, m = "authorizeByEmailLink", n = {"emailLink", "emailLink", "tokenForUserIdChanging", "emailLink", "tokenForUserIdChanging", "authResult", "emailLink", "tokenForUserIdChanging", "authResult", "emailLink", "tokenForUserIdChanging", "authResult", "emailLink", "tokenForUserIdChanging", "authResult", "emailLink"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"}, v = 1)
/* loaded from: classes5.dex */
final class MainInteractor$authorizeByEmailLink$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainInteractor$authorizeByEmailLink$1(MainInteractor mainInteractor, Continuation<? super MainInteractor$authorizeByEmailLink$1> continuation) {
        super(continuation);
        this.this$0 = mainInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object authorizeByEmailLink;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        authorizeByEmailLink = this.this$0.authorizeByEmailLink(null, this);
        return authorizeByEmailLink;
    }
}
