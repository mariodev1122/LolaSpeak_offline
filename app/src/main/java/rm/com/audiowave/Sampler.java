package rm.com.audiowave;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Sampler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u000b¨\u0006\f"}, d2 = {"Lrm/com/audiowave/Sampler;", "", "()V", "downSample", "", "data", "targetSize", "", "downSampleAsync", "", "answer", "Lkotlin/Function1;", "audiowave_release"}, k = 1, mv = {1, 1, 10})
public final class Sampler {
    public static final Sampler INSTANCE = new Sampler();

    private Sampler() {
    }

    public final void downSampleAsync(final byte[] data, final int targetSize, final Function1<? super byte[], Unit> answer) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(answer, "answer");
        SamplerKt.getSAMPLER_THREAD().submit(new Runnable() { // from class: rm.com.audiowave.Sampler.downSampleAsync.1
            @Override // java.lang.Runnable
            public final void run() {
                final byte[] bArrDownSample = Sampler.INSTANCE.downSample(data, targetSize);
                SamplerKt.getMAIN_THREAD().post(new Runnable() { // from class: rm.com.audiowave.Sampler.downSampleAsync.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        answer.invoke(bArrDownSample);
                    }
                });
            }
        });
    }

    public final byte[] downSample(byte[] data, int targetSize) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        byte[] bArr = new byte[targetSize];
        int iMax = (int) Math.max(Math.floor(((double) (data.length / targetSize)) / 10.0d), 1.0d);
        if (targetSize >= data.length) {
            return SamplerKt.paste(bArr, data);
        }
        int i = 0;
        IntProgression intProgressionStep = RangesKt.step(new IntRange(0, data.length), iMax);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step <= 0 ? first >= last : first <= last) {
            float abs = 0.0f;
            float f = 0.0f;
            while (true) {
                int length = (int) ((((long) targetSize) * ((long) first)) / ((long) data.length));
                if (i == length) {
                    f++;
                    abs += SamplerKt.getAbs(data[first]);
                } else {
                    bArr[i] = (byte) (abs / f);
                    abs = 0.0f;
                    f = 0.0f;
                    i = length;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return bArr;
    }
}
