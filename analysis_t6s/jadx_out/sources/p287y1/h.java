package p287y1;

import E1.c;
import F1.b;
import F1.j;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.k;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.jieli.jl_rcsp.BuildConfig;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.d;
import p298z1.e;
import p298z1.g;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements e, a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39217b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f39218d = new k((Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f39219e = new k((Object) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f39220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f39221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f39222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f39223i;
    public final GradientType j;
    public final p298z1.h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f39224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p298z1.h f39225m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p298z1.h f39226n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f39227o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public q f39228p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final w f39229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f39230r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f39231s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f39232t;

    public h(w wVar, com.airbnb.lottie.j jVar, b bVar, E1.d dVar) {
        Path path = new Path();
        this.f39220f = path;
        this.f39221g = new j(1, 2);
        this.f39222h = new RectF();
        this.f39223i = new ArrayList();
        this.f39232t = CropImageView.DEFAULT_ASPECT_RATIO;
        this.c = bVar;
        this.f39216a = dVar.f1181g;
        this.f39217b = dVar.f1182h;
        this.f39229q = wVar;
        this.j = dVar.f1176a;
        path.setFillType(dVar.f1177b);
        this.f39230r = (int) (jVar.b() / 32.0f);
        d dVarL0 = dVar.c.L0();
        this.k = (p298z1.h) dVarL0;
        dVarL0.a(this);
        bVar.g(dVarL0);
        d dVarL1 = dVar.f1178d.L0();
        this.f39224l = (e) dVarL1;
        dVarL1.a(this);
        bVar.g(dVarL1);
        d dVarL2 = dVar.f1179e.L0();
        this.f39225m = (p298z1.h) dVarL2;
        dVarL2.a(this);
        bVar.g(dVarL2);
        d dVarL3 = dVar.f1180f.L0();
        this.f39226n = (p298z1.h) dVarL3;
        dVarL3.a(this);
        bVar.g(dVarL3);
        if (bVar.k() != null) {
            g gVarL0 = ((D1.b) bVar.k().f161b).L0();
            this.f39231s = gVarL0;
            gVarL0.a(this);
            bVar.g(this.f39231s);
        }
    }

    @Override // p298z1.a
    public final void a() {
        this.f39229q.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            c cVar = (c) list2.get(i3);
            if (cVar instanceof n) {
                this.f39223i.add((n) cVar);
            }
        }
    }

    @Override // p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.f39217b) {
            return;
        }
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        Path path = this.f39220f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f39223i;
            if (i10 >= arrayList.size()) {
                break;
            }
            path.addPath(((n) arrayList.get(i10)).getPath(), matrix);
            i10++;
        }
        path.computeBounds(this.f39222h, false);
        GradientType gradientType = this.j;
        GradientType gradientType2 = GradientType.LINEAR;
        p298z1.h hVar = this.k;
        p298z1.h hVar2 = this.f39226n;
        p298z1.h hVar3 = this.f39225m;
        if (gradientType == gradientType2) {
            long jH = h();
            k kVar = this.f39218d;
            linearGradient = (LinearGradient) kVar.c(jH);
            if (linearGradient == null) {
                PointF pointF = (PointF) hVar3.f();
                PointF pointF2 = (PointF) hVar2.f();
                c cVar = (c) hVar.f();
                int[] iArrG = g(cVar.f1175b);
                float[] fArr2 = cVar.f1174a;
                if (iArrG.length < 2) {
                    int[] iArr3 = {iArrG[0], iArrG[0]};
                    fArr2 = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};
                    iArr2 = iArr3;
                } else {
                    iArr2 = iArrG;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                kVar.g(jH, linearGradient);
            }
        } else {
            long jH2 = h();
            k kVar2 = this.f39219e;
            RadialGradient radialGradient = (RadialGradient) kVar2.c(jH2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) hVar3.f();
                PointF pointF4 = (PointF) hVar2.f();
                c cVar2 = (c) hVar.f();
                int[] iArrG2 = g(cVar2.f1175b);
                float[] fArr3 = cVar2.f1174a;
                if (iArrG2.length < 2) {
                    iArr = new int[]{iArrG2[0], iArrG2[0]};
                    fArr = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrG2;
                }
                float f10 = pointF3.x;
                float f11 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f10, pointF4.y - f11);
                if (fHypot <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f10, f11, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                kVar2.g(jH2, radialGradient2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        j jVar = this.f39221g;
        jVar.setShader(linearGradient);
        q qVar = this.f39227o;
        if (qVar != null) {
            jVar.setColorFilter((ColorFilter) qVar.f());
        }
        d dVar = this.f39231s;
        if (dVar != null) {
            float fFloatValue = ((Float) dVar.f()).floatValue();
            if (fFloatValue == CropImageView.DEFAULT_ASPECT_RATIO) {
                jVar.setMaskFilter(null);
            } else if (fFloatValue != this.f39232t) {
                jVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f39232t = fFloatValue;
        }
        float fIntValue = ((Integer) this.f39224l.f()).intValue() / 100.0f;
        jVar.setAlpha(I1.h.c((int) (i3 * fIntValue)));
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), jVar);
        }
        canvas.drawPath(path, jVar);
        AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        PointF pointF = z.f14732a;
        if (obj == 4) {
            this.f39224l.k(aVar);
            return;
        }
        ColorFilter colorFilter = z.f14726I;
        b bVar = this.c;
        if (obj == colorFilter) {
            q qVar = this.f39227o;
            if (qVar != null) {
                bVar.n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f39227o = qVar2;
            qVar2.a(this);
            bVar.g(this.f39227o);
            return;
        }
        if (obj == z.f14727J) {
            q qVar3 = this.f39228p;
            if (qVar3 != null) {
                bVar.n(qVar3);
            }
            this.f39218d.b();
            this.f39219e.b();
            q qVar4 = new q(aVar, null);
            this.f39228p = qVar4;
            qVar4.a(this);
            bVar.g(this.f39228p);
            return;
        }
        if (obj == z.f14735e) {
            d dVar = this.f39231s;
            if (dVar != null) {
                dVar.k(aVar);
                return;
            }
            q qVar5 = new q(aVar, null);
            this.f39231s = qVar5;
            qVar5.a(this);
            bVar.g(this.f39231s);
        }
    }

    @Override // C1.f
    public final void e(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        I1.h.g(eVar, i3, arrayList, eVar2, this);
    }

    @Override // p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f39220f;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39223i;
            if (i3 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i3)).getPath(), matrix);
                i3++;
            }
        }
    }

    public final int[] g(int[] iArr) {
        q qVar = this.f39228p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.f();
            int i3 = 0;
            if (iArr.length == numArr.length) {
                while (i3 < iArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i3 < numArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            }
        }
        return iArr;
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39216a;
    }

    public final int h() {
        float f10 = this.f39225m.f39435d;
        float f11 = this.f39230r;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.f39226n.f39435d * f11);
        int iRound3 = Math.round(this.k.f39435d * f11);
        int i3 = iRound != 0 ? BuildConfig.VERSION_CODE * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }
}
