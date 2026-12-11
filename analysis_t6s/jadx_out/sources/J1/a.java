package J1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.j;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2847b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f2848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f2849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f2850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f2852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2853i;
    public float j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2854l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2855m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2856n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f2857o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f2858p;

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, float f10, Float f11) {
        this.f2853i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.f2854l = 784923401;
        this.f2855m = Float.MIN_VALUE;
        this.f2856n = Float.MIN_VALUE;
        this.f2857o = null;
        this.f2858p = null;
        this.f2846a = jVar;
        this.f2847b = obj;
        this.c = obj2;
        this.f2848d = interpolator;
        this.f2849e = null;
        this.f2850f = null;
        this.f2851g = f10;
        this.f2852h = f11;
    }

    public final float a() {
        j jVar = this.f2846a;
        if (jVar == null) {
            return 1.0f;
        }
        if (this.f2856n == Float.MIN_VALUE) {
            if (this.f2852h == null) {
                this.f2856n = 1.0f;
            } else {
                this.f2856n = (float) (((double) b()) + (((double) (this.f2852h.floatValue() - this.f2851g)) / ((double) (jVar.f14613m - jVar.f14612l))));
            }
        }
        return this.f2856n;
    }

    public final float b() {
        j jVar = this.f2846a;
        if (jVar == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (this.f2855m == Float.MIN_VALUE) {
            float f10 = jVar.f14612l;
            this.f2855m = (this.f2851g - f10) / (jVar.f14613m - f10);
        }
        return this.f2855m;
    }

    public final boolean c() {
        return this.f2848d == null && this.f2849e == null && this.f2850f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f2847b + ", endValue=" + this.c + ", startFrame=" + this.f2851g + ", endFrame=" + this.f2852h + ", interpolator=" + this.f2848d + '}';
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f10) {
        this.f2853i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.f2854l = 784923401;
        this.f2855m = Float.MIN_VALUE;
        this.f2856n = Float.MIN_VALUE;
        this.f2857o = null;
        this.f2858p = null;
        this.f2846a = jVar;
        this.f2847b = obj;
        this.c = obj2;
        this.f2848d = null;
        this.f2849e = interpolator;
        this.f2850f = interpolator2;
        this.f2851g = f10;
        this.f2852h = null;
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f2853i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.f2854l = 784923401;
        this.f2855m = Float.MIN_VALUE;
        this.f2856n = Float.MIN_VALUE;
        this.f2857o = null;
        this.f2858p = null;
        this.f2846a = jVar;
        this.f2847b = obj;
        this.c = obj2;
        this.f2848d = interpolator;
        this.f2849e = interpolator2;
        this.f2850f = interpolator3;
        this.f2851g = f10;
        this.f2852h = f11;
    }

    public a(Object obj) {
        this.f2853i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.f2854l = 784923401;
        this.f2855m = Float.MIN_VALUE;
        this.f2856n = Float.MIN_VALUE;
        this.f2857o = null;
        this.f2858p = null;
        this.f2846a = null;
        this.f2847b = obj;
        this.c = obj;
        this.f2848d = null;
        this.f2849e = null;
        this.f2850f = null;
        this.f2851g = Float.MIN_VALUE;
        this.f2852h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(E1.c cVar, E1.c cVar2) {
        this.f2853i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.f2854l = 784923401;
        this.f2855m = Float.MIN_VALUE;
        this.f2856n = Float.MIN_VALUE;
        this.f2857o = null;
        this.f2858p = null;
        this.f2846a = null;
        this.f2847b = cVar;
        this.c = cVar2;
        this.f2848d = null;
        this.f2849e = null;
        this.f2850f = null;
        this.f2851g = Float.MIN_VALUE;
        this.f2852h = Float.valueOf(Float.MAX_VALUE);
    }
}
