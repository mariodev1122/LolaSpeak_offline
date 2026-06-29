package rm.com.audiowave;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AudioWaveView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "", "invoke"}, k = 3, mv = {1, 1, 10})
final class AudioWaveView$onProgressChanged$1 extends Lambda implements Function2<Float, Boolean, Unit> {
    public static final AudioWaveView$onProgressChanged$1 INSTANCE = new AudioWaveView$onProgressChanged$1();

    AudioWaveView$onProgressChanged$1() {
        super(2);
    }

    public final void invoke(float f, boolean z) {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Boolean bool) {
        invoke(f.floatValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
