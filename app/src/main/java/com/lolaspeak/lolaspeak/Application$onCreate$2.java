package com.lolaspeak.lolaspeak;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: Application.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* synthetic */ class Application$onCreate$2 extends FunctionReferenceImpl implements Function0<Unit> {
    Application$onCreate$2(Object obj) {
        super(0, obj, Application.class, "onConnectionError", "onConnectionError()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((Application) this.receiver).onConnectionError();
    }
}
