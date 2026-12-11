package W;

import androidx.compose.foundation.text.o;
import androidx.constraintlayout.core.SolverVariable$Type;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f5408d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f5406a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5407b = CropImageView.DEFAULT_ASPECT_RATIO;
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5409e = false;

    public b(com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        this.f5408d = new a(this, cVar);
    }

    public final void a(c cVar, int i3) {
        this.f5408d.g(cVar.j(i3), 1.0f);
        this.f5408d.g(cVar.j(i3), -1.0f);
    }

    public final void b(e eVar, e eVar2, e eVar3, int i3) {
        boolean z10 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z10 = true;
            }
            this.f5407b = i3;
        }
        if (z10) {
            this.f5408d.g(eVar, 1.0f);
            this.f5408d.g(eVar2, -1.0f);
            this.f5408d.g(eVar3, -1.0f);
        } else {
            this.f5408d.g(eVar, -1.0f);
            this.f5408d.g(eVar2, 1.0f);
            this.f5408d.g(eVar3, 1.0f);
        }
    }

    public final void c(e eVar, e eVar2, e eVar3, int i3) {
        boolean z10 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z10 = true;
            }
            this.f5407b = i3;
        }
        if (z10) {
            this.f5408d.g(eVar, 1.0f);
            this.f5408d.g(eVar2, -1.0f);
            this.f5408d.g(eVar3, 1.0f);
        } else {
            this.f5408d.g(eVar, -1.0f);
            this.f5408d.g(eVar2, 1.0f);
            this.f5408d.g(eVar3, -1.0f);
        }
    }

    public e d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f5406a == null && this.f5407b == CropImageView.DEFAULT_ASPECT_RATIO && this.f5408d.d() == 0;
    }

    public final e f(boolean[] zArr, e eVar) {
        SolverVariable$Type solverVariable$Type;
        int iD = this.f5408d.d();
        e eVar2 = null;
        float f10 = 0.0f;
        for (int i3 = 0; i3 < iD; i3++) {
            float f11 = this.f5408d.f(i3);
            if (f11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                e eVarE = this.f5408d.e(i3);
                if ((zArr == null || !zArr[eVarE.f5429b]) && eVarE != eVar && (((solverVariable$Type = eVarE.f5435i) == SolverVariable$Type.SLACK || solverVariable$Type == SolverVariable$Type.ERROR) && f11 < f10)) {
                    f10 = f11;
                    eVar2 = eVarE;
                }
            }
        }
        return eVar2;
    }

    public final void g(e eVar) {
        e eVar2 = this.f5406a;
        if (eVar2 != null) {
            this.f5408d.g(eVar2, -1.0f);
            this.f5406a.c = -1;
            this.f5406a = null;
        }
        float fH = this.f5408d.h(eVar, true) * (-1.0f);
        this.f5406a = eVar;
        if (fH == 1.0f) {
            return;
        }
        this.f5407b /= fH;
        a aVar = this.f5408d;
        int i3 = aVar.f5404h;
        for (int i10 = 0; i3 != -1 && i10 < aVar.f5398a; i10++) {
            float[] fArr = aVar.f5403g;
            fArr[i3] = fArr[i3] / fH;
            i3 = aVar.f5402f[i3];
        }
    }

    public final void h(c cVar, e eVar, boolean z10) {
        if (eVar.f5432f) {
            float fC = this.f5408d.c(eVar);
            this.f5407b = (eVar.f5431e * fC) + this.f5407b;
            this.f5408d.h(eVar, z10);
            if (z10) {
                eVar.b(this);
            }
            if (this.f5408d.d() == 0) {
                this.f5409e = true;
                cVar.f5412b = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z10) {
        a aVar = this.f5408d;
        aVar.getClass();
        float fC = aVar.c(bVar.f5406a);
        aVar.h(bVar.f5406a, z10);
        a aVar2 = bVar.f5408d;
        int iD = aVar2.d();
        for (int i3 = 0; i3 < iD; i3++) {
            e eVarE = aVar2.e(i3);
            aVar.a(eVarE, aVar2.c(eVarE) * fC, z10);
        }
        this.f5407b = (bVar.f5407b * fC) + this.f5407b;
        if (z10) {
            bVar.f5406a.b(this);
        }
        if (this.f5406a == null || this.f5408d.d() != 0) {
            return;
        }
        this.f5409e = true;
        cVar.f5412b = true;
    }

    public String toString() {
        boolean z10;
        String strM = o.m(this.f5406a == null ? "0" : "" + this.f5406a, " = ");
        if (this.f5407b != CropImageView.DEFAULT_ASPECT_RATIO) {
            StringBuilder sbW = o.w(strM);
            sbW.append(this.f5407b);
            strM = sbW.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iD = this.f5408d.d();
        for (int i3 = 0; i3 < iD; i3++) {
            e eVarE = this.f5408d.e(i3);
            if (eVarE != null) {
                float f10 = this.f5408d.f(i3);
                if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    String string = eVarE.toString();
                    if (z10) {
                        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                            strM = o.m(strM, " + ");
                        } else {
                            strM = o.m(strM, " - ");
                            f10 *= -1.0f;
                        }
                    } else if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                        strM = o.m(strM, "- ");
                        f10 *= -1.0f;
                    }
                    strM = f10 == 1.0f ? o.m(strM, string) : strM + f10 + " " + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? o.m(strM, "0.0") : strM;
    }
}
