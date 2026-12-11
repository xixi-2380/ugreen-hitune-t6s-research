package G4;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f2123a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B0.a f2124b = new B0.a(1);
    public static final B0.a c = new B0.a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B0.a f2125d = new B0.a(B0.a.f194e);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f2126e = new DecelerateInterpolator();

    public static float a(float f10, float f11, float f12) {
        return d1.a(f11, f10, f12, f10);
    }

    public static float b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    public static int c(int i3, float f10, int i10) {
        return Math.round(f10 * (i10 - i3)) + i3;
    }
}
