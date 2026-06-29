package rm.com.audiowave;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import androidx.core.view.ViewCompat;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Graphics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0000\u001a(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0000\u001a\u001e\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0000\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0002\u0010\u001b\u001a\f\u0010\u001c\u001a\u00020\u001d*\u00020\u0016H\u0000\u001a\u000e\u0010\u001e\u001a\u00020\u001a*\u0004\u0018\u00010\u0016H\u0000\u001a(\u0010\u001f\u001a\u00020\u001a*\u00020\u001d2\u0019\b\u0004\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0!¢\u0006\u0002\b\"H\u0080\b\u001a\u0014\u0010#\u001a\u00020\u0003*\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0000¨\u0006%"}, d2 = {"filterOf", "Landroid/graphics/PorterDuffColorFilter;", "color", "", "filterPaint", "Landroid/graphics/Paint;", "rectFOf", "Landroid/graphics/RectF;", "left", "top", "right", "bottom", "smoothPaint", "clamp", "", "min", "max", "dip", "Landroid/view/View;", "value", "fits", "", "Landroid/graphics/Bitmap;", "neededW", "neededH", "flush", "", "(Landroid/graphics/Bitmap;)Lkotlin/Unit;", "inCanvas", "Landroid/graphics/Canvas;", "safeRecycle", "transform", Session.JsonKeys.INIT, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "withAlpha", "alpha", "audiowave_release"}, k = 2, mv = {1, 1, 10})
public final class GraphicsKt {
    public static final int dip(View receiver, int i) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        Resources resources = receiver.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        return (int) (i * resources.getDisplayMetrics().density);
    }

    public static /* bridge */ /* synthetic */ Paint smoothPaint$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return smoothPaint(i);
    }

    public static final Paint smoothPaint(int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Paint filterPaint$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        return filterPaint(i);
    }

    public static final Paint filterPaint(int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(filterOf(i));
        return paint;
    }

    public static /* bridge */ /* synthetic */ PorterDuffColorFilter filterOf$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        return filterOf(i);
    }

    public static final PorterDuffColorFilter filterOf(int i) {
        return new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
    }

    public static final void transform(Canvas receiver, Function1<? super Canvas, Unit> init) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(init, "init");
        receiver.save();
        init.invoke(receiver);
        receiver.restore();
    }

    public static final RectF rectFOf(int i, int i2, int i3, int i4) {
        return new RectF(i, i2, i3, i4);
    }

    public static final int withAlpha(int i, int i2) {
        if (i2 < 0 || 255 < i2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return (i & 16777215) | (i2 << 24);
    }

    public static final float clamp(float f, float f2, float f3) {
        return Math.min(f3, Math.max(f, f2));
    }

    public static final Canvas inCanvas(Bitmap receiver) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        return new Canvas(receiver);
    }

    public static final void safeRecycle(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public static final Unit flush(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        bitmap.eraseColor(0);
        return Unit.INSTANCE;
    }

    public static final boolean fits(Bitmap bitmap, int i, int i2) {
        return bitmap != null && bitmap.getHeight() == i2 && bitmap.getWidth() == i;
    }
}
