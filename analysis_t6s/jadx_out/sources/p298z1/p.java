package p298z1;

import D1.a;
import D1.b;
import D1.c;
import D1.f;
import D1.g;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f39467b;
    public final Matrix c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f39468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f39469e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f39474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f39475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f39476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f39477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f39478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f39479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f39480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f39481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g f39482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g f39483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f39484v;
    public d w;
    public final boolean x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f39466a = new Matrix();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f39470f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f39471g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39472h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f39473i = 1.0f;
    public float j = 1.0f;
    public boolean k = true;

    public p(f fVar) {
        c cVar = fVar.f804a;
        this.f39474l = cVar == null ? null : cVar.L0();
        g gVar = fVar.f805b;
        this.f39475m = gVar == null ? null : gVar.L0();
        a aVar = fVar.c;
        this.f39476n = aVar == null ? null : aVar.L0();
        b bVar = fVar.f806d;
        this.f39477o = bVar == null ? null : bVar.L0();
        b bVar2 = fVar.f808f;
        this.f39479q = bVar2 == null ? null : bVar2.L0();
        this.x = fVar.f813m;
        b bVar3 = fVar.f810h;
        this.f39481s = bVar3 == null ? null : bVar3.L0();
        b bVar4 = fVar.f811i;
        this.f39482t = bVar4 == null ? null : bVar4.L0();
        b bVar5 = fVar.j;
        this.f39483u = bVar5 == null ? null : bVar5.L0();
        if (this.f39479q != null) {
            this.f39467b = new Matrix();
            this.c = new Matrix();
            this.f39468d = new Matrix();
            this.f39469e = new float[9];
        } else {
            this.f39467b = null;
            this.c = null;
            this.f39468d = null;
            this.f39469e = null;
        }
        b bVar6 = fVar.f809g;
        this.f39480r = bVar6 == null ? null : bVar6.L0();
        a aVar2 = fVar.f807e;
        if (aVar2 != null) {
            this.f39478p = aVar2.L0();
        }
        b bVar7 = fVar.k;
        if (bVar7 != null) {
            this.f39484v = bVar7.L0();
        } else {
            this.f39484v = null;
        }
        b bVar8 = fVar.f812l;
        if (bVar8 != null) {
            this.w = bVar8.L0();
        } else {
            this.w = null;
        }
    }

    public final void a(F1.b bVar) {
        bVar.g(this.f39478p);
        bVar.g(this.f39484v);
        bVar.g(this.w);
        bVar.g(this.f39474l);
        bVar.g(this.f39475m);
        bVar.g(this.f39476n);
        bVar.g(this.f39477o);
        bVar.g(this.f39479q);
        bVar.g(this.f39480r);
        bVar.g(this.f39481s);
        bVar.g(this.f39482t);
        bVar.g(this.f39483u);
    }

    public final void b(a aVar) {
        d dVar = this.f39478p;
        if (dVar != null) {
            dVar.a(aVar);
        }
        d dVar2 = this.f39484v;
        if (dVar2 != null) {
            dVar2.a(aVar);
        }
        d dVar3 = this.w;
        if (dVar3 != null) {
            dVar3.a(aVar);
        }
        d dVar4 = this.f39474l;
        if (dVar4 != null) {
            dVar4.a(aVar);
        }
        d dVar5 = this.f39475m;
        if (dVar5 != null) {
            dVar5.a(aVar);
        }
        d dVar6 = this.f39476n;
        if (dVar6 != null) {
            dVar6.a(aVar);
        }
        d dVar7 = this.f39477o;
        if (dVar7 != null) {
            dVar7.a(aVar);
        }
        g gVar = this.f39479q;
        if (gVar != null) {
            gVar.a(aVar);
        }
        g gVar2 = this.f39480r;
        if (gVar2 != null) {
            gVar2.a(aVar);
        }
        g gVar3 = this.f39481s;
        if (gVar3 != null) {
            gVar3.a(aVar);
            this.f39481s.a(new o(this, 0));
        }
        g gVar4 = this.f39482t;
        if (gVar4 != null) {
            gVar4.a(aVar);
            this.f39482t.a(new o(this, 1));
        }
        g gVar5 = this.f39483u;
        if (gVar5 != null) {
            gVar5.a(aVar);
            this.f39483u.a(new o(this, 2));
        }
    }

    public final boolean c(A3.a aVar, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        if (obj == z.f14732a) {
            d dVar = this.f39474l;
            if (dVar == null) {
                this.f39474l = new q(aVar, new PointF());
                return true;
            }
            dVar.k(aVar);
            return true;
        }
        if (obj == z.f14733b) {
            d dVar2 = this.f39475m;
            if (dVar2 == null) {
                this.f39475m = new q(aVar, new PointF());
                return true;
            }
            dVar2.k(aVar);
            return true;
        }
        if (obj == z.c) {
            d dVar3 = this.f39475m;
            if (dVar3 instanceof m) {
                ((m) dVar3).f39459m = aVar;
                return true;
            }
        }
        if (obj == z.f14734d) {
            d dVar4 = this.f39475m;
            if (dVar4 instanceof m) {
                ((m) dVar4).f39460n = aVar;
                return true;
            }
        }
        if (obj == z.j) {
            d dVar5 = this.f39476n;
            if (dVar5 == null) {
                this.f39476n = new q(aVar, new J1.c());
                return true;
            }
            dVar5.k(aVar);
            return true;
        }
        if (obj == z.k) {
            d dVar6 = this.f39477o;
            if (dVar6 == null) {
                this.f39477o = new q(aVar, fValueOf2);
                return true;
            }
            dVar6.k(aVar);
            return true;
        }
        if (obj == 3) {
            d dVar7 = this.f39478p;
            if (dVar7 == null) {
                this.f39478p = new q(aVar, 100);
                return true;
            }
            dVar7.k(aVar);
            return true;
        }
        if (obj == z.f14718A) {
            d dVar8 = this.f39484v;
            if (dVar8 == null) {
                this.f39484v = new q(aVar, fValueOf);
                return true;
            }
            dVar8.k(aVar);
            return true;
        }
        if (obj == z.f14719B) {
            d dVar9 = this.w;
            if (dVar9 == null) {
                this.w = new q(aVar, fValueOf);
                return true;
            }
            dVar9.k(aVar);
            return true;
        }
        if (obj == z.f14743o) {
            if (this.f39479q == null) {
                this.f39479q = new g(Collections.singletonList(new J1.a(fValueOf2)));
            }
            this.f39479q.k(aVar);
            return true;
        }
        if (obj == z.f14744p) {
            if (this.f39480r == null) {
                this.f39480r = new g(Collections.singletonList(new J1.a(fValueOf2)));
            }
            this.f39480r.k(aVar);
            return true;
        }
        if (obj == z.f14740l) {
            if (this.f39481s == null) {
                this.f39481s = new g(Collections.singletonList(new J1.a(fValueOf2)));
            }
            this.f39481s.k(aVar);
            return true;
        }
        if (obj == z.f14741m) {
            if (this.f39482t == null) {
                this.f39482t = new g(Collections.singletonList(new J1.a(fValueOf2)));
            }
            this.f39482t.k(aVar);
            return true;
        }
        if (obj != z.f14742n) {
            return false;
        }
        if (this.f39483u == null) {
            this.f39483u = new g(Collections.singletonList(new J1.a(fValueOf2)));
        }
        this.f39483u.k(aVar);
        return true;
    }

    public final void d() {
        for (int i3 = 0; i3 < 9; i3++) {
            this.f39469e[i3] = 0.0f;
        }
    }

    public final Matrix e() {
        g gVar;
        g gVar2;
        PointF pointF;
        J1.c cVar;
        PointF pointF2;
        Matrix matrix = this.f39466a;
        matrix.reset();
        g gVar3 = this.f39481s;
        if ((gVar3 == null || gVar3.m() == CropImageView.DEFAULT_ASPECT_RATIO) && (((gVar = this.f39482t) == null || gVar.m() == CropImageView.DEFAULT_ASPECT_RATIO) && ((gVar2 = this.f39483u) == null || gVar2.m() == CropImageView.DEFAULT_ASPECT_RATIO))) {
            d dVar = this.f39475m;
            if (dVar != null && (pointF2 = (PointF) dVar.f()) != null) {
                float f10 = pointF2.x;
                if (f10 != CropImageView.DEFAULT_ASPECT_RATIO || pointF2.y != CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(f10, pointF2.y);
                }
            }
            if (!this.x) {
                d dVar2 = this.f39477o;
                if (dVar2 != null) {
                    float fFloatValue = dVar2 instanceof q ? ((Float) dVar2.f()).floatValue() : ((g) dVar2).m();
                    if (fFloatValue != CropImageView.DEFAULT_ASPECT_RATIO) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (dVar != null) {
                float f11 = dVar.f39435d;
                PointF pointF3 = (PointF) dVar.f();
                float f12 = pointF3.x;
                float f13 = pointF3.y;
                dVar.j(1.0E-4f + f11);
                PointF pointF4 = (PointF) dVar.f();
                dVar.j(f11);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f13, pointF4.x - f12)));
            }
            g gVar4 = this.f39479q;
            if (gVar4 != null) {
                g gVar5 = this.f39480r;
                float fCos = gVar5 == null ? 0.0f : (float) Math.cos(Math.toRadians((-gVar5.m()) + 90.0f));
                g gVar6 = this.f39480r;
                float fSin = gVar6 == null ? 1.0f : (float) Math.sin(Math.toRadians((-gVar6.m()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(gVar4.m()));
                d();
                float[] fArr = this.f39469e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f14 = -fSin;
                fArr[3] = f14;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.f39467b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f14;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.f39468d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            d dVar3 = this.f39476n;
            if (dVar3 != null && (cVar = (J1.c) dVar3.f()) != null) {
                float f15 = cVar.f2865a;
                if (f15 != 1.0f || cVar.f2866b != 1.0f) {
                    matrix.preScale(f15, cVar.f2866b);
                }
            }
            d dVar4 = this.f39474l;
            if (dVar4 != null && (pointF = (PointF) dVar4.f()) != null) {
                float f16 = pointF.x;
                if (f16 != CropImageView.DEFAULT_ASPECT_RATIO || pointF.y != CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(-f16, -pointF.y);
                }
            }
        } else {
            g gVar7 = this.f39481s;
            float fM = gVar7 != null ? gVar7.m() : 0.0f;
            g gVar8 = this.f39482t;
            float fM2 = gVar8 != null ? gVar8.m() : 0.0f;
            g gVar9 = this.f39483u;
            float fM3 = gVar9 != null ? gVar9.m() : 0.0f;
            if (this.k || fM != this.f39470f || fM2 != this.f39471g || fM3 != this.f39472h) {
                this.f39470f = fM;
                this.f39471g = fM2;
                this.f39472h = fM3;
                if (fM != CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.f39473i = (float) Math.cos(Math.toRadians(fM));
                } else {
                    this.f39473i = 1.0f;
                }
                if (fM2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.j = (float) Math.cos(Math.toRadians(fM2));
                } else {
                    this.j = 1.0f;
                }
                this.k = false;
            }
            d dVar5 = this.f39474l;
            PointF pointF5 = dVar5 == null ? null : (PointF) dVar5.f();
            d dVar6 = this.f39475m;
            PointF pointF6 = dVar6 == null ? null : (PointF) dVar6.f();
            d dVar7 = this.f39476n;
            J1.c cVar2 = dVar7 != null ? (J1.c) dVar7.f() : null;
            float f17 = cVar2 != null ? cVar2.f2865a : 1.0f;
            float f18 = cVar2 != null ? cVar2.f2866b : 1.0f;
            float f19 = this.f39473i;
            float f20 = this.j;
            matrix.reset();
            if (pointF6 != null) {
                float f21 = pointF6.x;
                if (f21 != CropImageView.DEFAULT_ASPECT_RATIO || pointF6.y != CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(f21, pointF6.y);
                }
            }
            if (fM3 != CropImageView.DEFAULT_ASPECT_RATIO) {
                matrix.preRotate(fM3);
            }
            if (fM2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(f20, 1.0f);
            }
            if (fM != CropImageView.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(1.0f, f19);
            }
            if (f17 != 1.0f || f18 != 1.0f) {
                matrix.preScale(f17, f18);
            }
            if (pointF5 != null) {
                float f22 = pointF5.x;
                if (f22 != CropImageView.DEFAULT_ASPECT_RATIO || pointF5.y != CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.preTranslate(-f22, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f10) {
        d dVar = this.f39475m;
        PointF pointF = dVar == null ? null : (PointF) dVar.f();
        d dVar2 = this.f39476n;
        J1.c cVar = dVar2 == null ? null : (J1.c) dVar2.f();
        d dVar3 = this.f39474l;
        PointF pointF2 = dVar3 != null ? (PointF) dVar3.f() : null;
        Matrix matrix = this.f39466a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f10, pointF.y * f10);
        }
        g gVar = this.f39481s;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fM = gVar != null ? gVar.m() * f10 : 0.0f;
        g gVar2 = this.f39482t;
        float fM2 = gVar2 != null ? gVar2.m() * f10 : 0.0f;
        g gVar3 = this.f39483u;
        float fM3 = gVar3 != null ? gVar3.m() * f10 : 0.0f;
        if (fM == CropImageView.DEFAULT_ASPECT_RATIO && fM2 == CropImageView.DEFAULT_ASPECT_RATIO && fM3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            d dVar4 = this.f39477o;
            if (dVar4 != null) {
                float fFloatValue = ((Float) dVar4.f()).floatValue() * f10;
                float f12 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f11 = pointF2.y;
                }
                matrix.preRotate(fFloatValue, f12, f11);
            }
        } else {
            float fCos = fM != CropImageView.DEFAULT_ASPECT_RATIO ? (float) Math.cos(Math.toRadians(fM)) : 1.0f;
            float fCos2 = fM2 != CropImageView.DEFAULT_ASPECT_RATIO ? (float) Math.cos(Math.toRadians(fM2)) : 1.0f;
            if (fM3 != CropImageView.DEFAULT_ASPECT_RATIO) {
                float f13 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f11 = pointF2.y;
                }
                matrix.preRotate(fM3, f13, f11);
            }
            if (fM2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fM != CropImageView.DEFAULT_ASPECT_RATIO) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (cVar != null) {
            double d10 = f10;
            matrix.preScale((float) Math.pow(cVar.f2865a, d10), (float) Math.pow(cVar.f2866b, d10));
        }
        return matrix;
    }
}
