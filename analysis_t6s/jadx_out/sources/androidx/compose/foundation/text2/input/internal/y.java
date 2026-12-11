package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.z f9701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9702b;
    public final C0455f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.i f9703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9705f;

    public y(C c, androidx.compose.ui.text.z zVar, float f10, C0455f c0455f) {
        this.f9701a = zVar;
        this.f9702b = f10;
        this.c = c0455f;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                androidx.compose.foundation.text2.input.i iVarC = c.c();
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                this.f9703d = iVarC;
                androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarC;
                this.f9704e = jVar.f9709b;
                this.f9705f = jVar.f9708a.toString();
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    public final int a() {
        long j = this.f9704e;
        int i3 = androidx.compose.ui.text.A.c;
        int i10 = (int) (j & 4294967295L);
        while (true) {
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) this.f9703d;
            if (i10 >= jVar.f9708a.length()) {
                return jVar.f9708a.length();
            }
            int length = this.f9705f.length() - 1;
            if (i10 <= length) {
                length = i10;
            }
            long jO = this.f9701a.o(length);
            int i11 = androidx.compose.ui.text.A.c;
            int i12 = (int) (jO & 4294967295L);
            if (i12 > i10) {
                return i12;
            }
            i10++;
        }
    }

    public final int b() {
        long j = this.f9704e;
        int i3 = androidx.compose.ui.text.A.c;
        for (int i10 = (int) (j & 4294967295L); i10 > 0; i10--) {
            int length = this.f9705f.length() - 1;
            if (i10 <= length) {
                length = i10;
            }
            long jO = this.f9701a.o(length);
            int i11 = androidx.compose.ui.text.A.c;
            int i12 = (int) (jO >> 32);
            if (i12 < i10) {
                return i12;
            }
        }
        return 0;
    }

    public final boolean c() {
        long j = this.f9704e;
        int i3 = androidx.compose.ui.text.A.c;
        return this.f9701a.m((int) (j & 4294967295L)) == ResolvedTextDirection.Ltr;
    }

    public final int d(androidx.compose.ui.text.z zVar, int i3) {
        long j = this.f9704e;
        int i10 = androidx.compose.ui.text.A.c;
        int i11 = (int) (j & 4294967295L);
        C0455f c0455f = this.c;
        if (Float.isNaN(c0455f.f8706b)) {
            c0455f.f8706b = zVar.c(i11).f1555a;
        }
        int iG = zVar.g(i11);
        androidx.compose.ui.text.i iVar = zVar.f12469b;
        int i12 = iG + i3;
        if (i12 < 0) {
            return 0;
        }
        if (i12 >= iVar.f12275f) {
            return this.f9705f.length();
        }
        float fE = zVar.e(i12) - 1;
        float f10 = c0455f.f8706b;
        return ((!c() || f10 < zVar.j(i12)) && (c() || f10 > zVar.i(i12))) ? iVar.b(p000a.a.b(f10, fE)) : zVar.f(i12, true);
    }

    public final int e(int i3) {
        long j = ((androidx.compose.foundation.text2.input.j) this.f9703d).f9709b;
        int i10 = androidx.compose.ui.text.A.c;
        androidx.compose.ui.text.z zVar = this.f9701a;
        androidx.compose.ui.text.i iVar = zVar.f12469b;
        F.d dVarJ = zVar.c((int) (j & 4294967295L)).j(CropImageView.DEFAULT_ASPECT_RATIO, this.f9702b * i3);
        float f10 = dVarJ.f1556b;
        float fE = zVar.e(zVar.h(f10));
        float fAbs = Math.abs(f10 - fE);
        float f11 = dVarJ.f1557d;
        return fAbs > Math.abs(f11 - fE) ? iVar.b(dVarJ.f()) : iVar.b(p000a.a.b(dVarJ.f1555a, f11));
    }

    public final void f() {
        this.c.f8706b = Float.NaN;
        String str = this.f9705f;
        if (str.length() > 0) {
            int iP = AbstractC0498e.p(str, androidx.compose.ui.text.A.e(this.f9704e));
            if (iP == androidx.compose.ui.text.A.e(this.f9704e) && iP != str.length()) {
                iP = AbstractC0498e.p(str, iP + 1);
            }
            k(iP);
        }
    }

    public final void g() {
        this.c.f8706b = Float.NaN;
        String str = this.f9705f;
        if (str.length() > 0) {
            int iQ = AbstractC0498e.q(str, androidx.compose.ui.text.A.f(this.f9704e));
            if (iQ == androidx.compose.ui.text.A.f(this.f9704e) && iQ != 0) {
                iQ = AbstractC0498e.q(str, iQ - 1);
            }
            k(iQ);
        }
    }

    public final void h() {
        this.c.f8706b = Float.NaN;
        if (this.f9705f.length() > 0) {
            int iE = androidx.compose.ui.text.A.e(this.f9704e);
            androidx.compose.ui.text.z zVar = this.f9701a;
            k(zVar.f(zVar.g(iE), true));
        }
    }

    public final void i() {
        this.c.f8706b = Float.NaN;
        if (this.f9705f.length() > 0) {
            int iF = androidx.compose.ui.text.A.f(this.f9704e);
            androidx.compose.ui.text.z zVar = this.f9701a;
            k(zVar.k(zVar.g(iF)));
        }
    }

    public final void j() {
        if (this.f9705f.length() > 0) {
            long j = ((androidx.compose.foundation.text2.input.j) this.f9703d).f9709b;
            int i3 = androidx.compose.ui.text.A.c;
            this.f9704e = androidx.compose.ui.text.x.b((int) (j >> 32), (int) (this.f9704e & 4294967295L));
        }
    }

    public final void k(int i3) {
        this.f9704e = androidx.compose.ui.text.x.b(i3, i3);
    }
}
