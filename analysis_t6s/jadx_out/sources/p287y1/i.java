package p287y1;

import A3.a;
import E1.c;
import E1.e;
import F1.b;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.k;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.jieli.jl_rcsp.BuildConfig;
import p298z1.d;
import p298z1.h;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q f39233A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f39234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f39235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k f39236s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k f39237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f39238u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final GradientType f39239v;
    public final int w;
    public final h x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h f39240y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final h f39241z;

    public i(w wVar, b bVar, e eVar) {
        super(wVar, bVar, eVar.f1189h.toPaintCap(), eVar.f1190i.toPaintJoin(), eVar.j, eVar.f1185d, eVar.f1188g, eVar.k, eVar.f1191l);
        this.f39236s = new k((Object) null);
        this.f39237t = new k((Object) null);
        this.f39238u = new RectF();
        this.f39234q = eVar.f1183a;
        this.f39239v = eVar.f1184b;
        this.f39235r = eVar.f1192m;
        this.w = (int) (wVar.f14692a.b() / 32.0f);
        d dVarL0 = eVar.c.L0();
        this.x = (h) dVarL0;
        dVarL0.a(this);
        bVar.g(dVarL0);
        d dVarL1 = eVar.f1186e.L0();
        this.f39240y = (h) dVarL1;
        dVarL1.a(this);
        bVar.g(dVarL1);
        d dVarL2 = eVar.f1187f.L0();
        this.f39241z = (h) dVarL2;
        dVarL2.a(this);
        bVar.g(dVarL2);
    }

    @Override // p287y1.b, p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        Shader shader;
        Shader radialGradient;
        if (this.f39235r) {
            return;
        }
        f(this.f39238u, matrix, false);
        GradientType gradientType = this.f39239v;
        GradientType gradientType2 = GradientType.LINEAR;
        h hVar = this.x;
        h hVar2 = this.f39241z;
        h hVar3 = this.f39240y;
        if (gradientType == gradientType2) {
            long jH = h();
            k kVar = this.f39236s;
            shader = (LinearGradient) kVar.c(jH);
            if (shader == null) {
                PointF pointF = (PointF) hVar3.f();
                PointF pointF2 = (PointF) hVar2.f();
                c cVar = (c) hVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, g(cVar.f1175b), cVar.f1174a, Shader.TileMode.CLAMP);
                kVar.g(jH, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jH2 = h();
            k kVar2 = this.f39237t;
            shader = (RadialGradient) kVar2.c(jH2);
            if (shader == null) {
                PointF pointF3 = (PointF) hVar3.f();
                PointF pointF4 = (PointF) hVar2.f();
                c cVar2 = (c) hVar.f();
                int[] iArrG = g(cVar2.f1175b);
                float[] fArr = cVar2.f1174a;
                float f10 = pointF3.x;
                float f11 = pointF3.y;
                radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointF4.x - f10, pointF4.y - f11), iArrG, fArr, Shader.TileMode.CLAMP);
                kVar2.g(jH2, radialGradient);
                shader = radialGradient;
            }
        }
        this.f39185i.setShader(shader);
        super.c(canvas, matrix, i3, bVar);
    }

    @Override // p287y1.b, C1.f
    public final void d(a aVar, Object obj) {
        super.d(aVar, obj);
        if (obj == z.f14727J) {
            q qVar = this.f39233A;
            b bVar = this.f39182f;
            if (qVar != null) {
                bVar.n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f39233A = qVar2;
            qVar2.a(this);
            bVar.g(this.f39233A);
        }
    }

    public final int[] g(int[] iArr) {
        q qVar = this.f39233A;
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
        return this.f39234q;
    }

    public final int h() {
        float f10 = this.f39240y.f39435d;
        float f11 = this.w;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.f39241z.f39435d * f11);
        int iRound3 = Math.round(this.x.f39435d * f11);
        int i3 = iRound != 0 ? BuildConfig.VERSION_CODE * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }
}
