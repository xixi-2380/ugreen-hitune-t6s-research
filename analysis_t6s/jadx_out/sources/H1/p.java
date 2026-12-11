package H1;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.jieli.jl_rcsp.BuildConfig;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.collection.E f2395b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f2394a = new LinearInterpolator();
    public static final com.airbnb.lottie.parser.moshi.a c = com.airbnb.lottie.parser.moshi.a.a(az.aH, "s", "e", "o", az.aC, LinkFormat.HOST, "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2396d = com.airbnb.lottie.parser.moshi.a.a("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = I1.h.b(pointF.x, -1.0f, 1.0f);
        pointF.y = I1.h.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = I1.h.b(pointF2.x, -1.0f, 1.0f);
        float fB = I1.h.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f10 = pointF.x;
        float f11 = pointF.y;
        float f12 = pointF2.x;
        Matrix matrix = I1.l.f2607a;
        int i3 = f10 != CropImageView.DEFAULT_ASPECT_RATIO ? (int) (BuildConfig.VERSION_CODE * f10) : 17;
        if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
            i3 = (int) (i3 * 31 * f11);
        }
        if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
            i3 = (int) (i3 * 31 * f12);
        }
        if (fB != CropImageView.DEFAULT_ASPECT_RATIO) {
            i3 = (int) (i3 * 31 * fB);
        }
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        synchronized (p.class) {
            if (f2395b == null) {
                f2395b = new androidx.collection.E(0);
            }
            weakReference = (WeakReference) f2395b.d(i3);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, CropImageView.DEFAULT_ASPECT_RATIO), pointF2.y) : new LinearInterpolator();
        }
        AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (p.class) {
                f2395b.e(i3, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    public static J1.a b(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar, float f10, F f11, boolean z10, boolean z11) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        J1.a aVar;
        com.airbnb.lottie.parser.moshi.a aVar2;
        LinearInterpolator linearInterpolator;
        com.airbnb.lottie.parser.moshi.a aVar3;
        PointF pointF;
        float f12;
        com.airbnb.lottie.parser.moshi.a aVar4 = c;
        LinearInterpolator linearInterpolator2 = f2394a;
        if (!z10 || !z11) {
            com.airbnb.lottie.parser.moshi.a aVar5 = aVar4;
            if (!z10) {
                return new J1.a(f11.c(bVar, f10));
            }
            bVar.c();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z12 = false;
            Object objC = null;
            float fR = CropImageView.DEFAULT_ASPECT_RATIO;
            Object objC2 = null;
            while (bVar.m()) {
                aVar5 = aVar5;
                switch (bVar.F(aVar5)) {
                    case 0:
                        fR = (float) bVar.r();
                        continue;
                    case 1:
                        objC = f11.c(bVar, f10);
                        break;
                    case 2:
                        objC2 = f11.c(bVar, f10);
                        break;
                    case 3:
                        pointFB4 = o.b(bVar, 1.0f);
                        break;
                    case 4:
                        pointFB = o.b(bVar, 1.0f);
                        break;
                    case 5:
                        z12 = bVar.v() == 1;
                        break;
                    case 6:
                        pointFB2 = o.b(bVar, f10);
                        break;
                    case 7:
                        pointFB3 = o.b(bVar, f10);
                        break;
                    default:
                        bVar.b0();
                        break;
                }
            }
            bVar.l();
            if (!z12) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objC2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objC2;
                }
                J1.a aVar6 = new J1.a(jVar, objC, obj, interpolatorA, fR, (Float) null);
                aVar6.f2857o = pointFB2;
                aVar6.f2858p = pointFB3;
                return aVar6;
            }
            obj = objC;
            interpolatorA = linearInterpolator2;
            J1.a aVar7 = new J1.a(jVar, objC, obj, interpolatorA, fR, (Float) null);
            aVar7.f2857o = pointFB2;
            aVar7.f2858p = pointFB3;
            return aVar7;
        }
        bVar.c();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z13 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objC3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fR2 = CropImageView.DEFAULT_ASPECT_RATIO;
        Object objC4 = null;
        while (bVar.m()) {
            int iF = bVar.F(aVar4);
            com.airbnb.lottie.parser.moshi.a aVar8 = f2396d;
            switch (iF) {
                case 0:
                    aVar2 = aVar4;
                    linearInterpolator = linearInterpolator2;
                    fR2 = (float) bVar.r();
                    break;
                case 1:
                    objC3 = f11.c(bVar, f10);
                    continue;
                case 2:
                    objC4 = f11.c(bVar, f10);
                    continue;
                case 3:
                    com.airbnb.lottie.parser.moshi.a aVar9 = aVar4;
                    PointF pointF6 = pointFB5;
                    LinearInterpolator linearInterpolator3 = linearInterpolator2;
                    boolean z14 = z13;
                    Object obj3 = objC3;
                    if (bVar.B() == JsonReader$Token.BEGIN_OBJECT) {
                        bVar.c();
                        float fR3 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR4 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR5 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR6 = CropImageView.DEFAULT_ASPECT_RATIO;
                        while (bVar.m()) {
                            int iF2 = bVar.F(aVar8);
                            if (iF2 == 0) {
                                JsonReader$Token jsonReader$TokenB = bVar.B();
                                JsonReader$Token jsonReader$Token = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenB == jsonReader$Token) {
                                    fR5 = (float) bVar.r();
                                    fR3 = fR5;
                                } else {
                                    bVar.a();
                                    fR3 = (float) bVar.r();
                                    fR5 = bVar.B() == jsonReader$Token ? (float) bVar.r() : fR3;
                                    bVar.d();
                                }
                            } else if (iF2 != 1) {
                                bVar.b0();
                            } else {
                                JsonReader$Token jsonReader$TokenB2 = bVar.B();
                                JsonReader$Token jsonReader$Token2 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenB2 == jsonReader$Token2) {
                                    fR6 = (float) bVar.r();
                                    fR4 = fR6;
                                } else {
                                    bVar.a();
                                    fR4 = (float) bVar.r();
                                    fR6 = bVar.B() == jsonReader$Token2 ? (float) bVar.r() : fR4;
                                    bVar.d();
                                }
                            }
                        }
                        pointF3 = new PointF(fR3, fR4);
                        pointF4 = new PointF(fR5, fR6);
                        bVar.l();
                    } else {
                        pointFB7 = o.b(bVar, f10);
                    }
                    z13 = z14;
                    objC3 = obj3;
                    linearInterpolator2 = linearInterpolator3;
                    aVar4 = aVar9;
                    pointFB5 = pointF6;
                    continue;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    boolean z15 = z13;
                    if (bVar.B() == JsonReader$Token.BEGIN_OBJECT) {
                        bVar.c();
                        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR7 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float fR8 = CropImageView.DEFAULT_ASPECT_RATIO;
                        while (bVar.m()) {
                            objC3 = objC3;
                            int iF3 = bVar.F(aVar8);
                            if (iF3 != 0) {
                                aVar3 = aVar4;
                                if (iF3 != 1) {
                                    bVar.b0();
                                    objC3 = objC3;
                                    aVar4 = aVar3;
                                } else {
                                    JsonReader$Token jsonReader$TokenB3 = bVar.B();
                                    JsonReader$Token jsonReader$Token3 = JsonReader$Token.NUMBER;
                                    if (jsonReader$TokenB3 == jsonReader$Token3) {
                                        pointF = pointFB5;
                                        fR8 = (float) bVar.r();
                                        pointFB6 = pointFB6;
                                        f14 = fR8;
                                    } else {
                                        pointF = pointFB5;
                                        PointF pointF7 = pointFB6;
                                        bVar.a();
                                        float fR9 = (float) bVar.r();
                                        if (bVar.B() == jsonReader$Token3) {
                                            f14 = fR9;
                                            fR8 = (float) bVar.r();
                                        } else {
                                            f14 = fR9;
                                            fR8 = f14;
                                        }
                                        bVar.d();
                                        pointFB6 = pointF7;
                                    }
                                }
                            } else {
                                aVar3 = aVar4;
                                pointF = pointFB5;
                                PointF pointF8 = pointFB6;
                                JsonReader$Token jsonReader$TokenB4 = bVar.B();
                                JsonReader$Token jsonReader$Token4 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenB4 == jsonReader$Token4) {
                                    fR7 = (float) bVar.r();
                                    pointFB6 = pointF8;
                                    f13 = fR7;
                                } else {
                                    bVar.a();
                                    pointFB6 = pointF8;
                                    float fR10 = (float) bVar.r();
                                    if (bVar.B() == jsonReader$Token4) {
                                        f12 = fR10;
                                        fR7 = (float) bVar.r();
                                    } else {
                                        f12 = fR10;
                                        fR7 = f12;
                                    }
                                    bVar.d();
                                    f13 = f12;
                                }
                            }
                            aVar4 = aVar3;
                            pointFB5 = pointF;
                        }
                        aVar2 = aVar4;
                        PointF pointF9 = new PointF(f13, f14);
                        pointF2 = new PointF(fR7, fR8);
                        bVar.l();
                        z13 = z15;
                        pointF5 = pointF9;
                    } else {
                        pointFB8 = o.b(bVar, f10);
                        z13 = z15;
                        linearInterpolator2 = linearInterpolator;
                    }
                    break;
                case 5:
                    if (bVar.v() == 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFB5 = o.b(bVar, f10);
                    continue;
                case 7:
                    pointFB6 = o.b(bVar, f10);
                    continue;
                default:
                    bVar.b0();
                    continue;
            }
            linearInterpolator2 = linearInterpolator;
            aVar4 = aVar2;
        }
        PointF pointF10 = pointFB5;
        Interpolator interpolatorA4 = linearInterpolator2;
        boolean z16 = z13;
        Object obj4 = objC3;
        bVar.l();
        if (z16) {
            obj2 = obj4;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF4 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF4, pointF2);
                    obj2 = objC4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    aVar = new J1.a(jVar, obj4, obj2, interpolatorA4, fR2, (Float) null);
                } else {
                    aVar = new J1.a(jVar, obj4, obj2, interpolatorA2, interpolatorA3, fR2);
                }
                aVar.f2857o = pointF10;
                aVar.f2858p = pointFB6;
                return aVar;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objC4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            aVar = new J1.a(jVar, obj4, obj2, interpolatorA4, fR2, (Float) null);
        } else {
            aVar = new J1.a(jVar, obj4, obj2, interpolatorA4, fR2, (Float) null);
        }
        aVar.f2857o = pointF10;
        aVar.f2858p = pointFB6;
        return aVar;
    }
}
