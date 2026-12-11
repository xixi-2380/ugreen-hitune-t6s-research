package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: androidx.compose.ui.platform.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0834u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T.b f12062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12063b = true;
    public final Outline c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.graphics.W f12065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0726i f12066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.ui.graphics.M f12067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12069i;
    public androidx.compose.ui.graphics.M j;
    public F.e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f12071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f12072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutDirection f12074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.ui.graphics.C f12075q;

    public C0834u0(T.b bVar) {
        this.f12062a = bVar;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.c = outline;
        long j = F.f.f1565b;
        this.f12064d = j;
        this.f12065e = androidx.compose.ui.graphics.C.f11108a;
        this.f12071m = F.c.f1550b;
        this.f12072n = j;
        this.f12074p = LayoutDirection.Ltr;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    public final void a(InterfaceC0735s interfaceC0735s) {
        e();
        androidx.compose.ui.graphics.M m2 = this.f12067g;
        if (m2 != null) {
            interfaceC0735s.o(m2);
            return;
        }
        float f10 = this.f12070l;
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            interfaceC0735s.f(F.c.d(this.f12071m), F.c.e(this.f12071m), F.c.d(this.f12071m) + F.f.d(this.f12072n), F.c.e(this.f12071m) + F.f.b(this.f12072n), 1);
            return;
        }
        androidx.compose.ui.graphics.M mG = this.j;
        F.e eVar = this.k;
        if (mG != null) {
            long j = this.f12071m;
            long j2 = this.f12072n;
            if (eVar != null && com.bumptech.glide.c.A(eVar) && eVar.f1558a == F.c.d(j) && eVar.f1559b == F.c.e(j)) {
                if (eVar.c == F.f.d(j2) + F.c.d(j)) {
                    if (eVar.f1560d != F.f.b(j2) + F.c.e(j) || F.a.b(eVar.f1561e) != f10) {
                        float fD = F.c.d(this.f12071m);
                        float fE = F.c.e(this.f12071m);
                        float fD2 = F.f.d(this.f12072n) + F.c.d(this.f12071m);
                        float fB = F.f.b(this.f12072n) + F.c.e(this.f12071m);
                        float f11 = this.f12070l;
                        long jA = Q3.l.a(f11, f11);
                        long jA2 = Q3.l.a(F.a.b(jA), F.a.c(jA));
                        F.e eVar2 = new F.e(fD, fE, fD2, fB, jA2, jA2, jA2, jA2);
                        if (mG == null) {
                            mG = androidx.compose.ui.graphics.C.g();
                        } else {
                            ((C0726i) mG).e();
                        }
                        ((C0726i) mG).b(eVar2);
                        this.k = eVar2;
                        this.j = mG;
                    }
                } else {
                    float fD3 = F.c.d(this.f12071m);
                    float fE2 = F.c.e(this.f12071m);
                    float fD4 = F.f.d(this.f12072n) + F.c.d(this.f12071m);
                    float fB2 = F.f.b(this.f12072n) + F.c.e(this.f12071m);
                    float f12 = this.f12070l;
                    long jA3 = Q3.l.a(f12, f12);
                    long jA4 = Q3.l.a(F.a.b(jA3), F.a.c(jA3));
                    F.e eVar3 = new F.e(fD3, fE2, fD4, fB2, jA4, jA4, jA4, jA4);
                    if (mG == null) {
                        mG = androidx.compose.ui.graphics.C.g();
                    } else {
                        ((C0726i) mG).e();
                    }
                    ((C0726i) mG).b(eVar3);
                    this.k = eVar3;
                    this.j = mG;
                }
            } else {
                float fD5 = F.c.d(this.f12071m);
                float fE3 = F.c.e(this.f12071m);
                float fD6 = F.f.d(this.f12072n) + F.c.d(this.f12071m);
                float fB3 = F.f.b(this.f12072n) + F.c.e(this.f12071m);
                float f13 = this.f12070l;
                long jA5 = Q3.l.a(f13, f13);
                long jA6 = Q3.l.a(F.a.b(jA5), F.a.c(jA5));
                F.e eVar4 = new F.e(fD5, fE3, fD6, fB3, jA6, jA6, jA6, jA6);
                if (mG == null) {
                    mG = androidx.compose.ui.graphics.C.g();
                } else {
                    ((C0726i) mG).e();
                }
                ((C0726i) mG).b(eVar4);
                this.k = eVar4;
                this.j = mG;
            }
        } else {
            float fD7 = F.c.d(this.f12071m);
            float fE4 = F.c.e(this.f12071m);
            float fD8 = F.f.d(this.f12072n) + F.c.d(this.f12071m);
            float fB4 = F.f.b(this.f12072n) + F.c.e(this.f12071m);
            float f14 = this.f12070l;
            long jA7 = Q3.l.a(f14, f14);
            long jA8 = Q3.l.a(F.a.b(jA7), F.a.c(jA7));
            F.e eVar5 = new F.e(fD7, fE4, fD8, fB4, jA8, jA8, jA8, jA8);
            if (mG == null) {
                mG = androidx.compose.ui.graphics.C.g();
            } else {
                ((C0726i) mG).e();
            }
            ((C0726i) mG).b(eVar5);
            this.k = eVar5;
            this.j = mG;
        }
        interfaceC0735s.o(mG);
    }

    public final Outline b() {
        e();
        if (this.f12073o && this.f12063b) {
            return this.c;
        }
        return null;
    }

    public final boolean c(long j) {
        androidx.compose.ui.graphics.C c;
        if (!this.f12073o || (c = this.f12075q) == null) {
            return true;
        }
        float fD = F.c.d(j);
        float fE = F.c.e(j);
        if (c instanceof androidx.compose.ui.graphics.K) {
            F.d dVar = ((androidx.compose.ui.graphics.K) c).f11126e;
            return dVar.f1555a <= fD && fD < dVar.c && dVar.f1556b <= fE && fE < dVar.f1557d;
        }
        if (!(c instanceof androidx.compose.ui.graphics.L)) {
            if (c instanceof androidx.compose.ui.graphics.J) {
                return F.j(((androidx.compose.ui.graphics.J) c).f11125e, fD, fE);
            }
            throw new NoWhenBranchMatchedException();
        }
        F.e eVar = ((androidx.compose.ui.graphics.L) c).f11127e;
        float f10 = eVar.f1558a;
        long j2 = eVar.f1562f;
        long j3 = eVar.f1564h;
        long j9 = eVar.f1563g;
        float f11 = eVar.f1560d;
        float f12 = eVar.f1559b;
        float f13 = eVar.c;
        long j10 = eVar.f1561e;
        if (fD < f10 || fD >= f13 || fE < f12 || fE >= f11) {
            return false;
        }
        if (F.a.b(j2) + F.a.b(j10) <= eVar.b()) {
            if (F.a.b(j9) + F.a.b(j3) <= eVar.b()) {
                if (F.a.c(j3) + F.a.c(j10) <= eVar.a()) {
                    if (F.a.c(j9) + F.a.c(j2) <= eVar.a()) {
                        float fB = F.a.b(j10) + f10;
                        float fC = F.a.c(j10) + f12;
                        float fB2 = f13 - F.a.b(j2);
                        float fC2 = F.a.c(j2) + f12;
                        float fB3 = f13 - F.a.b(j9);
                        float fC3 = f11 - F.a.c(j9);
                        float fC4 = f11 - F.a.c(j3);
                        float fB4 = f10 + F.a.b(j3);
                        if (fD < fB && fE < fC) {
                            return F.k(fD, fE, fB, fC, eVar.f1561e);
                        }
                        if (fD < fB4 && fE > fC4) {
                            return F.k(fD, fE, fB4, fC4, eVar.f1564h);
                        }
                        if (fD > fB2 && fE < fC2) {
                            return F.k(fD, fE, fB2, fC2, eVar.f1562f);
                        }
                        if (fD <= fB3 || fE <= fC3) {
                            return true;
                        }
                        return F.k(fD, fE, fB3, fC3, eVar.f1563g);
                    }
                }
            }
        }
        C0726i c0726iG = androidx.compose.ui.graphics.C.g();
        c0726iG.b(eVar);
        return F.j(c0726iG, fD, fE);
    }

    public final boolean d(androidx.compose.ui.graphics.W w, float f10, boolean z10, float f11, LayoutDirection layoutDirection, T.b bVar) {
        this.c.setAlpha(f10);
        boolean zB = kotlin.jvm.internal.h.b(this.f12065e, w);
        boolean z11 = !zB;
        if (!zB) {
            this.f12065e = w;
            this.f12068h = true;
        }
        boolean z12 = z10 || f11 > CropImageView.DEFAULT_ASPECT_RATIO;
        if (this.f12073o != z12) {
            this.f12073o = z12;
            this.f12068h = true;
        }
        if (this.f12074p != layoutDirection) {
            this.f12074p = layoutDirection;
            this.f12068h = true;
        }
        if (!kotlin.jvm.internal.h.b(this.f12062a, bVar)) {
            this.f12062a = bVar;
            this.f12068h = true;
        }
        return z11;
    }

    public final void e() {
        if (this.f12068h) {
            this.f12071m = F.c.f1550b;
            long j = this.f12064d;
            this.f12072n = j;
            this.f12070l = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f12067g = null;
            this.f12068h = false;
            this.f12069i = false;
            boolean z10 = this.f12073o;
            Outline outline = this.c;
            if (!z10 || F.f.d(j) <= CropImageView.DEFAULT_ASPECT_RATIO || F.f.b(this.f12064d) <= CropImageView.DEFAULT_ASPECT_RATIO) {
                outline.setEmpty();
                return;
            }
            this.f12063b = true;
            androidx.compose.ui.graphics.C cA = this.f12065e.a(this.f12064d, this.f12074p, this.f12062a);
            this.f12075q = cA;
            if (cA instanceof androidx.compose.ui.graphics.K) {
                F.d dVar = ((androidx.compose.ui.graphics.K) cA).f11126e;
                float f10 = dVar.f1555a;
                float f11 = dVar.f1556b;
                this.f12071m = p000a.a.b(f10, f11);
                this.f12072n = com.bumptech.glide.d.a(dVar.g(), dVar.d());
                outline.setRect(p078fc.b.X(f10), p078fc.b.X(f11), p078fc.b.X(dVar.c), p078fc.b.X(dVar.f1557d));
                return;
            }
            if (!(cA instanceof androidx.compose.ui.graphics.L)) {
                if (cA instanceof androidx.compose.ui.graphics.J) {
                    f(((androidx.compose.ui.graphics.J) cA).f11125e);
                    return;
                }
                return;
            }
            F.e eVar = ((androidx.compose.ui.graphics.L) cA).f11127e;
            float fB = F.a.b(eVar.f1561e);
            float f12 = eVar.f1558a;
            float f13 = eVar.f1559b;
            this.f12071m = p000a.a.b(f12, f13);
            this.f12072n = com.bumptech.glide.d.a(eVar.b(), eVar.a());
            if (com.bumptech.glide.c.A(eVar)) {
                this.c.setRoundRect(p078fc.b.X(f12), p078fc.b.X(f13), p078fc.b.X(eVar.c), p078fc.b.X(eVar.f1560d), fB);
                this.f12070l = fB;
                return;
            }
            C0726i c0726iG = this.f12066f;
            if (c0726iG == null) {
                c0726iG = androidx.compose.ui.graphics.C.g();
                this.f12066f = c0726iG;
            }
            c0726iG.e();
            c0726iG.b(eVar);
            f(c0726iG);
        }
    }

    public final void f(androidx.compose.ui.graphics.M m2) {
        int i3 = Build.VERSION.SDK_INT;
        Outline outline = this.c;
        if (i3 <= 28 && !((C0726i) m2).f11241a.isConvex()) {
            this.f12063b = false;
            outline.setEmpty();
            this.f12069i = true;
        } else {
            if (!(m2 instanceof C0726i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C0726i) m2).f11241a);
            this.f12069i = !outline.canClip();
        }
        this.f12067g = m2;
    }
}
