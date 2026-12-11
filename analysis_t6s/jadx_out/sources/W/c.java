package W;

import A.n;
import androidx.constraintlayout.core.SolverVariable$Type;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f5410q = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f5413d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.jl.operate.c f5420m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f5423p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5411a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5412b = false;
    public int c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5414e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5415f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5417h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f5418i = new boolean[32];
    public int j = 1;
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5419l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e[] f5421n = new e[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5422o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f5416g = new b[32];

    public c() {
        s();
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(6, false);
        cVar.f29910b = new n(7);
        cVar.c = new n(7);
        cVar.f29911d = new e[32];
        this.f5420m = cVar;
        d dVar = new d(cVar);
        dVar.f5424f = new e[128];
        dVar.f5425g = new e[128];
        dVar.f5426h = 0;
        dVar.f5427i = new A3.a(dVar);
        this.f5413d = dVar;
        this.f5423p = new b(cVar);
    }

    public static int n(Object obj) {
        e eVar = ((Y.c) obj).f5800i;
        if (eVar != null) {
            return (int) (eVar.f5431e + 0.5f);
        }
        return 0;
    }

    public final e a(SolverVariable$Type solverVariable$Type) {
        n nVar = (n) this.f5420m.c;
        int i3 = nVar.f32b;
        Object obj = null;
        if (i3 > 0) {
            int i10 = i3 - 1;
            Object[] objArr = (Object[]) nVar.c;
            Object obj2 = objArr[i10];
            objArr[i10] = null;
            nVar.f32b = i10;
            obj = obj2;
        }
        e eVar = (e) obj;
        if (eVar == null) {
            eVar = new e(solverVariable$Type);
            eVar.f5435i = solverVariable$Type;
        } else {
            eVar.c();
            eVar.f5435i = solverVariable$Type;
        }
        int i11 = this.f5422o;
        int i12 = this.f5411a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.f5411a = i13;
            this.f5421n = (e[]) Arrays.copyOf(this.f5421n, i13);
        }
        e[] eVarArr = this.f5421n;
        int i14 = this.f5422o;
        this.f5422o = i14 + 1;
        eVarArr[i14] = eVar;
        return eVar;
    }

    public final void b(e eVar, e eVar2, int i3, float f10, e eVar3, e eVar4, int i10, int i11) {
        b bVarL = l();
        if (eVar2 == eVar3) {
            bVarL.f5408d.g(eVar, 1.0f);
            bVarL.f5408d.g(eVar4, 1.0f);
            bVarL.f5408d.g(eVar2, -2.0f);
        } else if (f10 == 0.5f) {
            bVarL.f5408d.g(eVar, 1.0f);
            bVarL.f5408d.g(eVar2, -1.0f);
            bVarL.f5408d.g(eVar3, -1.0f);
            bVarL.f5408d.g(eVar4, 1.0f);
            if (i3 > 0 || i10 > 0) {
                bVarL.f5407b = (-i3) + i10;
            }
        } else if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            bVarL.f5408d.g(eVar, -1.0f);
            bVarL.f5408d.g(eVar2, 1.0f);
            bVarL.f5407b = i3;
        } else if (f10 >= 1.0f) {
            bVarL.f5408d.g(eVar4, -1.0f);
            bVarL.f5408d.g(eVar3, 1.0f);
            bVarL.f5407b = -i10;
        } else {
            float f11 = 1.0f - f10;
            bVarL.f5408d.g(eVar, f11 * 1.0f);
            bVarL.f5408d.g(eVar2, f11 * (-1.0f));
            bVarL.f5408d.g(eVar3, (-1.0f) * f10);
            bVarL.f5408d.g(eVar4, 1.0f * f10);
            if (i3 > 0 || i10 > 0) {
                bVarL.f5407b = (i10 * f10) + ((-i3) * f11);
            }
        }
        if (i11 != 8) {
            bVarL.a(this, i11);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    public final void c(b bVar) {
        boolean z10;
        boolean z11;
        e eVarF;
        boolean z12 = true;
        if (this.k + 1 >= this.f5419l || this.j + 1 >= this.f5415f) {
            o();
        }
        if (bVar.f5409e) {
            z10 = false;
        } else {
            ArrayList arrayList = bVar.c;
            if (this.f5416g.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iD = bVar.f5408d.d();
                    for (int i3 = 0; i3 < iD; i3++) {
                        e eVarE = bVar.f5408d.e(i3);
                        if (eVarE.c != -1 || eVarE.f5432f) {
                            arrayList.add(eVarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i10 = 0; i10 < size; i10++) {
                            e eVar = (e) arrayList.get(i10);
                            if (eVar.f5432f) {
                                bVar.h(this, eVar, true);
                            } else {
                                bVar.i(this, this.f5416g[eVar.c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
                if (bVar.f5406a != null && bVar.f5408d.d() == 0) {
                    bVar.f5409e = true;
                    this.f5412b = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f10 = bVar.f5407b;
            float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                bVar.f5407b = f10 * (-1.0f);
                a aVar = bVar.f5408d;
                int i11 = aVar.f5404h;
                for (int i12 = 0; i11 != -1 && i12 < aVar.f5398a; i12++) {
                    float[] fArr = aVar.f5403g;
                    fArr[i11] = fArr[i11] * (-1.0f);
                    i11 = aVar.f5402f[i11];
                }
            }
            int iD2 = bVar.f5408d.d();
            float f12 = 0.0f;
            float f13 = 0.0f;
            e eVar2 = null;
            e eVar3 = null;
            int i13 = 0;
            boolean z14 = false;
            boolean z15 = false;
            while (i13 < iD2) {
                float f14 = bVar.f5408d.f(i13);
                e eVarE2 = bVar.f5408d.e(i13);
                float f15 = f11;
                if (eVarE2.f5435i == SolverVariable$Type.UNRESTRICTED) {
                    if (eVar2 == null) {
                        if (eVarE2.f5436l <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        eVar2 = eVarE2;
                        f12 = f14;
                    } else {
                        if (f12 > f14) {
                            if (eVarE2.f5436l > 1) {
                                z14 = false;
                            }
                            eVar2 = eVarE2;
                            f12 = f14;
                        } else if (z14 || eVarE2.f5436l > 1) {
                        }
                        z14 = true;
                        eVar2 = eVarE2;
                        f12 = f14;
                    }
                } else if (eVar2 == null && f14 < f15) {
                    if (eVar3 == null) {
                        if (eVarE2.f5436l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        eVar3 = eVarE2;
                        f13 = f14;
                    } else {
                        if (f13 > f14) {
                            if (eVarE2.f5436l > 1) {
                                z15 = false;
                            }
                            eVar3 = eVarE2;
                            f13 = f14;
                        } else if (z15 || eVarE2.f5436l > 1) {
                        }
                        z15 = true;
                        eVar3 = eVarE2;
                        f13 = f14;
                    }
                }
                i13++;
                f11 = f15;
            }
            float f16 = f11;
            if (eVar2 == null) {
                eVar2 = eVar3;
            }
            if (eVar2 == null) {
                z11 = true;
            } else {
                bVar.g(eVar2);
                z11 = false;
            }
            if (bVar.f5408d.d() == 0) {
                bVar.f5409e = true;
            }
            if (z11) {
                if (this.j + 1 >= this.f5415f) {
                    o();
                }
                e eVarA = a(SolverVariable$Type.SLACK);
                int i14 = this.c + 1;
                this.c = i14;
                this.j++;
                eVarA.f5429b = i14;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.f5420m;
                ((e[]) cVar.f29911d)[i14] = eVarA;
                bVar.f5406a = eVarA;
                int i15 = this.k;
                h(bVar);
                if (this.k == i15 + 1) {
                    b bVar2 = this.f5423p;
                    bVar2.f5406a = null;
                    bVar2.f5408d.b();
                    for (int i16 = 0; i16 < bVar.f5408d.d(); i16++) {
                        bVar2.f5408d.a(bVar.f5408d.e(i16), bVar.f5408d.f(i16), true);
                    }
                    r(this.f5423p);
                    if (eVarA.c == -1) {
                        if (bVar.f5406a == eVarA && (eVarF = bVar.f(null, eVarA)) != null) {
                            bVar.g(eVarF);
                        }
                        if (!bVar.f5409e) {
                            bVar.f5406a.e(this, bVar);
                        }
                        ((n) cVar.f29910b).w(bVar);
                        this.k--;
                    }
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            e eVar4 = bVar.f5406a;
            if (eVar4 == null) {
                return;
            }
            if (eVar4.f5435i != SolverVariable$Type.UNRESTRICTED && bVar.f5407b < f16) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        h(bVar);
    }

    public final void d(e eVar, int i3) {
        int i10 = eVar.c;
        if (i10 == -1) {
            eVar.d(this, i3);
            for (int i11 = 0; i11 < this.c + 1; i11++) {
                e eVar2 = ((e[]) this.f5420m.f29911d)[i11];
            }
            return;
        }
        if (i10 == -1) {
            b bVarL = l();
            bVarL.f5406a = eVar;
            float f10 = i3;
            eVar.f5431e = f10;
            bVarL.f5407b = f10;
            bVarL.f5409e = true;
            c(bVarL);
            return;
        }
        b bVar = this.f5416g[i10];
        if (bVar.f5409e) {
            bVar.f5407b = i3;
            return;
        }
        if (bVar.f5408d.d() == 0) {
            bVar.f5409e = true;
            bVar.f5407b = i3;
            return;
        }
        b bVarL2 = l();
        if (i3 < 0) {
            bVarL2.f5407b = i3 * (-1);
            bVarL2.f5408d.g(eVar, 1.0f);
        } else {
            bVarL2.f5407b = i3;
            bVarL2.f5408d.g(eVar, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(e eVar, e eVar2, int i3, int i10) {
        if (i10 == 8 && eVar2.f5432f && eVar.c == -1) {
            eVar.d(this, eVar2.f5431e + i3);
            return;
        }
        b bVarL = l();
        boolean z10 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z10 = true;
            }
            bVarL.f5407b = i3;
        }
        if (z10) {
            bVarL.f5408d.g(eVar, 1.0f);
            bVarL.f5408d.g(eVar2, -1.0f);
        } else {
            bVarL.f5408d.g(eVar, -1.0f);
            bVarL.f5408d.g(eVar2, 1.0f);
        }
        if (i10 != 8) {
            bVarL.a(this, i10);
        }
        c(bVarL);
    }

    public final void f(e eVar, e eVar2, int i3, int i10) {
        b bVarL = l();
        e eVarM = m();
        eVarM.f5430d = 0;
        bVarL.b(eVar, eVar2, eVarM, i3);
        if (i10 != 8) {
            bVarL.f5408d.g(j(i10), (int) (bVarL.f5408d.c(eVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(e eVar, e eVar2, int i3, int i10) {
        b bVarL = l();
        e eVarM = m();
        eVarM.f5430d = 0;
        bVarL.c(eVar, eVar2, eVarM, i3);
        if (i10 != 8) {
            bVarL.f5408d.g(j(i10), (int) (bVarL.f5408d.c(eVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i3;
        if (bVar.f5409e) {
            bVar.f5406a.d(this, bVar.f5407b);
        } else {
            b[] bVarArr = this.f5416g;
            int i10 = this.k;
            bVarArr[i10] = bVar;
            e eVar = bVar.f5406a;
            eVar.c = i10;
            this.k = i10 + 1;
            eVar.e(this, bVar);
        }
        if (this.f5412b) {
            int i11 = 0;
            while (i11 < this.k) {
                if (this.f5416g[i11] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f5416g[i11];
                if (bVar2 != null && bVar2.f5409e) {
                    bVar2.f5406a.d(this, bVar2.f5407b);
                    ((n) this.f5420m.f29910b).w(bVar2);
                    this.f5416g[i11] = null;
                    int i12 = i11 + 1;
                    int i13 = i12;
                    while (true) {
                        i3 = this.k;
                        if (i12 >= i3) {
                            break;
                        }
                        b[] bVarArr2 = this.f5416g;
                        int i14 = i12 - 1;
                        b bVar3 = bVarArr2[i12];
                        bVarArr2[i14] = bVar3;
                        e eVar2 = bVar3.f5406a;
                        if (eVar2.c == i12) {
                            eVar2.c = i14;
                        }
                        i13 = i12;
                        i12++;
                    }
                    if (i13 < i3) {
                        this.f5416g[i13] = null;
                    }
                    this.k = i3 - 1;
                    i11--;
                }
                i11++;
            }
            this.f5412b = false;
        }
    }

    public final void i() {
        for (int i3 = 0; i3 < this.k; i3++) {
            b bVar = this.f5416g[i3];
            bVar.f5406a.f5431e = bVar.f5407b;
        }
    }

    public final e j(int i3) {
        if (this.j + 1 >= this.f5415f) {
            o();
        }
        e eVarA = a(SolverVariable$Type.ERROR);
        float[] fArr = eVarA.f5434h;
        int i10 = this.c + 1;
        this.c = i10;
        this.j++;
        eVarA.f5429b = i10;
        eVarA.f5430d = i3;
        ((e[]) this.f5420m.f29911d)[i10] = eVarA;
        d dVar = this.f5413d;
        dVar.f5427i.f49b = eVarA;
        Arrays.fill(fArr, CropImageView.DEFAULT_ASPECT_RATIO);
        fArr[eVarA.f5430d] = 1.0f;
        dVar.j(eVarA);
        return eVarA;
    }

    public final e k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f5415f) {
            o();
        }
        if (!(obj instanceof Y.c)) {
            return null;
        }
        Y.c cVar = (Y.c) obj;
        e eVar = cVar.f5800i;
        if (eVar == null) {
            cVar.k();
            eVar = cVar.f5800i;
        }
        int i3 = eVar.f5429b;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = this.f5420m;
        if (i3 != -1 && i3 <= this.c && ((e[]) cVar2.f29911d)[i3] != null) {
            return eVar;
        }
        if (i3 != -1) {
            eVar.c();
        }
        int i10 = this.c + 1;
        this.c = i10;
        this.j++;
        eVar.f5429b = i10;
        eVar.f5435i = SolverVariable$Type.UNRESTRICTED;
        ((e[]) cVar2.f29911d)[i10] = eVar;
        return eVar;
    }

    public final b l() {
        Object obj;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.f5420m;
        n nVar = (n) cVar.f29910b;
        int i3 = nVar.f32b;
        if (i3 > 0) {
            int i10 = i3 - 1;
            Object[] objArr = (Object[]) nVar.c;
            obj = objArr[i10];
            objArr[i10] = null;
            nVar.f32b = i10;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(cVar);
        }
        bVar.f5406a = null;
        bVar.f5408d.b();
        bVar.f5407b = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f5409e = false;
        return bVar;
    }

    public final e m() {
        if (this.j + 1 >= this.f5415f) {
            o();
        }
        e eVarA = a(SolverVariable$Type.SLACK);
        int i3 = this.c + 1;
        this.c = i3;
        this.j++;
        eVarA.f5429b = i3;
        ((e[]) this.f5420m.f29911d)[i3] = eVarA;
        return eVarA;
    }

    public final void o() {
        int i3 = this.f5414e * 2;
        this.f5414e = i3;
        this.f5416g = (b[]) Arrays.copyOf(this.f5416g, i3);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.f5420m;
        cVar.f29911d = (e[]) Arrays.copyOf((e[]) cVar.f29911d, this.f5414e);
        int i10 = this.f5414e;
        this.f5418i = new boolean[i10];
        this.f5415f = i10;
        this.f5419l = i10;
    }

    public final void p() {
        d dVar = this.f5413d;
        if (dVar.e()) {
            i();
            return;
        }
        if (!this.f5417h) {
            q(dVar);
            return;
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            if (!this.f5416g[i3].f5409e) {
                q(dVar);
                return;
            }
        }
        i();
    }

    public final void q(d dVar) {
        for (int i3 = 0; i3 < this.k; i3++) {
            b bVar = this.f5416g[i3];
            if (bVar.f5406a.f5435i != SolverVariable$Type.UNRESTRICTED) {
                float f10 = bVar.f5407b;
                float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    boolean z10 = false;
                    int i10 = 0;
                    while (!z10) {
                        i10++;
                        float f12 = Float.MAX_VALUE;
                        int i11 = -1;
                        int i12 = -1;
                        int i13 = 0;
                        int i14 = 0;
                        while (i13 < this.k) {
                            b bVar2 = this.f5416g[i13];
                            if (bVar2.f5406a.f5435i != SolverVariable$Type.UNRESTRICTED && !bVar2.f5409e && bVar2.f5407b < f11) {
                                int iD = bVar2.f5408d.d();
                                int i15 = 0;
                                while (i15 < iD) {
                                    e eVarE = bVar2.f5408d.e(i15);
                                    float fC = bVar2.f5408d.c(eVarE);
                                    if (fC > f11) {
                                        for (int i16 = 0; i16 < 9; i16++) {
                                            float f13 = eVarE.f5433g[i16] / fC;
                                            if ((f13 < f12 && i16 == i14) || i16 > i14) {
                                                i14 = i16;
                                                i12 = eVarE.f5429b;
                                                i11 = i13;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i15++;
                                    f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                                }
                            }
                            i13++;
                            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                        }
                        if (i11 != -1) {
                            b bVar3 = this.f5416g[i11];
                            bVar3.f5406a.c = -1;
                            bVar3.g(((e[]) this.f5420m.f29911d)[i12]);
                            e eVar = bVar3.f5406a;
                            eVar.c = i11;
                            eVar.e(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i10 > this.j / 2) {
                            z10 = true;
                        }
                        f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    break;
                }
            }
        }
        r(dVar);
        i();
    }

    public final void r(b bVar) {
        boolean z10;
        int i3 = 0;
        for (int i10 = 0; i10 < this.j; i10++) {
            this.f5418i[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 >= this.j * 2) {
                return;
            }
            e eVar = bVar.f5406a;
            if (eVar != null) {
                this.f5418i[eVar.f5429b] = true;
            }
            e eVarD = bVar.d(this.f5418i);
            if (eVarD != null) {
                boolean[] zArr = this.f5418i;
                int i12 = eVarD.f5429b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (eVarD != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = i3; i14 < this.k; i14++) {
                    b bVar2 = this.f5416g[i14];
                    if (bVar2.f5406a.f5435i != SolverVariable$Type.UNRESTRICTED && !bVar2.f5409e) {
                        a aVar = bVar2.f5408d;
                        int i15 = aVar.f5404h;
                        if (i15 == -1) {
                            z10 = false;
                            break;
                        }
                        int i16 = 0;
                        while (true) {
                            if (i15 == -1 || i16 >= aVar.f5398a) {
                                z10 = false;
                                break;
                            } else if (aVar.f5401e[i15] == eVarD.f5429b) {
                                z10 = true;
                                break;
                            } else {
                                i15 = aVar.f5402f[i15];
                                i16++;
                            }
                        }
                        if (z10) {
                            float fC = bVar2.f5408d.c(eVarD);
                            if (fC < CropImageView.DEFAULT_ASPECT_RATIO) {
                                float f11 = (-bVar2.f5407b) / fC;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar3 = this.f5416g[i13];
                    bVar3.f5406a.c = -1;
                    bVar3.g(eVarD);
                    e eVar2 = bVar3.f5406a;
                    eVar2.c = i13;
                    eVar2.e(this, bVar3);
                }
            } else {
                z11 = true;
            }
            i3 = 0;
        }
    }

    public final void s() {
        for (int i3 = 0; i3 < this.k; i3++) {
            b bVar = this.f5416g[i3];
            if (bVar != null) {
                ((n) this.f5420m.f29910b).w(bVar);
            }
            this.f5416g[i3] = null;
        }
    }

    public final void t() {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar;
        int i3 = 0;
        while (true) {
            cVar = this.f5420m;
            e[] eVarArr = (e[]) cVar.f29911d;
            if (i3 >= eVarArr.length) {
                break;
            }
            e eVar = eVarArr[i3];
            if (eVar != null) {
                eVar.c();
            }
            i3++;
        }
        n nVar = (n) cVar.c;
        e[] eVarArr2 = this.f5421n;
        int length = this.f5422o;
        nVar.getClass();
        if (length > eVarArr2.length) {
            length = eVarArr2.length;
        }
        for (int i10 = 0; i10 < length; i10++) {
            e eVar2 = eVarArr2[i10];
            int i11 = nVar.f32b;
            Object[] objArr = (Object[]) nVar.c;
            if (i11 < objArr.length) {
                objArr[i11] = eVar2;
                nVar.f32b = i11 + 1;
            }
        }
        this.f5422o = 0;
        Arrays.fill((e[]) cVar.f29911d, (Object) null);
        this.c = 0;
        d dVar = this.f5413d;
        dVar.f5426h = 0;
        dVar.f5407b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.j = 1;
        for (int i12 = 0; i12 < this.k; i12++) {
            b bVar = this.f5416g[i12];
        }
        s();
        this.k = 0;
        this.f5423p = new b(cVar);
    }
}
