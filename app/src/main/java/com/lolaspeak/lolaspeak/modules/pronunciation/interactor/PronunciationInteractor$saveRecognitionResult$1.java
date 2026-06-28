package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PronunciationInteractor.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
final /* synthetic */ class PronunciationInteractor$saveRecognitionResult$1 extends FunctionReferenceImpl implements Function0<Unit> {
    PronunciationInteractor$saveRecognitionResult$1(Object obj) {
        super(0, obj, PronunciationInteractor.class, "onRecordedFileUploadSuccess", "onRecordedFileUploadSuccess()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((PronunciationInteractor) this.receiver).onRecordedFileUploadSuccess();
    }
}
