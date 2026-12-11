package I1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.yalantis.ucrop.view.CropImageView;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f2607a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f2608b = new k(0);
    public static final k c = new k(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f2609d = new k(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f2610e = new k(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f2611f = (float) (Math.sqrt(2.0d) / 2.0d);

    public static void a(Path path, float f10, float f11, float f12) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        PathMeasure pathMeasure = (PathMeasure) f2608b.get();
        Path path2 = (Path) c.get();
        Path path3 = (Path) f2609d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f10 == 1.0f && f11 == CropImageView.DEFAULT_ASPECT_RATIO) && length >= 1.0f && Math.abs((f11 - f10) - 1.0f) >= 0.01d) {
            float f13 = f10 * length;
            float f14 = f11 * length;
            float f15 = f12 * length;
            float fMin = Math.min(f13, f14) + f15;
            float fMax = Math.max(f13, f14) + f15;
            if (fMin >= length && fMax >= length) {
                fMin = h.d(fMin, length);
                fMax = h.d(fMax, length);
            }
            if (fMin < CropImageView.DEFAULT_ASPECT_RATIO) {
                fMin = h.d(fMin, length);
            }
            if (fMax < CropImageView.DEFAULT_ASPECT_RATIO) {
                fMax = h.d(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(CropImageView.DEFAULT_ASPECT_RATIO, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < CropImageView.DEFAULT_ASPECT_RATIO) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static Bitmap d(Bitmap bitmap, int i3, int i10) {
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i10, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void e(Canvas canvas, RectF rectF, Paint paint) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        canvas.saveLayer(rectF, paint);
    }
}
