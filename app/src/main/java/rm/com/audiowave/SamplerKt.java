package rm.com.audiowave;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sampler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u0014\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\b\u001a\u00020\t*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"MAIN_THREAD", "Landroid/os/Handler;", "getMAIN_THREAD", "()Landroid/os/Handler;", "SAMPLER_THREAD", "Ljava/util/concurrent/ExecutorService;", "getSAMPLER_THREAD", "()Ljava/util/concurrent/ExecutorService;", "abs", "", "getAbs", "(B)B", "paste", "", "other", "audiowave_release"}, k = 2, mv = {1, 1, 10})
public final class SamplerKt {
    private static final Handler MAIN_THREAD = new Handler(Looper.getMainLooper());
    private static final ExecutorService SAMPLER_THREAD;

    public static final byte getAbs(byte b) {
        if (b == -128) {
            return (byte) 127;
        }
        return (-127 <= b && b <= 0) ? (byte) (-b) : b;
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceNewSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        SAMPLER_THREAD = executorServiceNewSingleThreadExecutor;
    }

    public static final Handler getMAIN_THREAD() {
        return MAIN_THREAD;
    }

    public static final ExecutorService getSAMPLER_THREAD() {
        return SAMPLER_THREAD;
    }

    public static final byte[] paste(byte[] receiver, byte[] other) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(other, "other");
        int i = 0;
        if (receiver.length == 0) {
            return new byte[0];
        }
        int length = receiver.length;
        int i2 = 0;
        while (i < length) {
            byte b = receiver[i];
            int i3 = i2 + 1;
            receiver[i2] = (i2 < 0 || i2 > ArraysKt.getLastIndex(other)) ? getAbs(receiver[i2]) : other[i2];
            i++;
            i2 = i3;
        }
        return receiver;
    }
}
