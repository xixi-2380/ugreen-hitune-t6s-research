package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.text.input.C0854a;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9401b;
    public final androidx.compose.ui.text.z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.input.q f9402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f9403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.text.input.w f9406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.foundation.text.J f9407i;

    public K(androidx.compose.ui.text.input.w wVar, androidx.compose.ui.text.input.q qVar, androidx.compose.foundation.text.J j, Q q3) {
        androidx.compose.ui.text.f fVar = wVar.f12344a;
        long j2 = wVar.f12345b;
        androidx.compose.ui.text.z zVar = j != null ? j.f9217a : null;
        this.f9400a = fVar;
        this.f9401b = j2;
        this.c = zVar;
        this.f9402d = qVar;
        this.f9403e = q3;
        this.f9404f = j2;
        this.f9405g = fVar;
        this.f9406h = wVar;
        this.f9407i = j;
    }

    public final List a(Function1 function1) {
        if (!androidx.compose.ui.text.A.c(this.f9404f)) {
            return kotlin.collections.t.b0(new C0854a("", 0), new androidx.compose.ui.text.input.v(androidx.compose.ui.text.A.f(this.f9404f), androidx.compose.ui.text.A.f(this.f9404f)));
        }
        androidx.compose.ui.text.input.h hVar = (androidx.compose.ui.text.input.h) function1.invoke(this);
        if (hVar != null) {
            return kotlin.reflect.full.a.H(hVar);
        }
        return null;
    }

    public final Integer b() {
        androidx.compose.ui.text.z zVar = this.c;
        if (zVar == null) {
            return null;
        }
        int iE = androidx.compose.ui.text.A.e(this.f9404f);
        androidx.compose.ui.text.input.q qVar = this.f9402d;
        return Integer.valueOf(qVar.e(zVar.f(zVar.g(qVar.g(iE)), true)));
    }

    public final Integer c() {
        int length;
        androidx.compose.ui.text.z zVar = this.c;
        if (zVar == null) {
            return null;
        }
        int iN = n();
        while (true) {
            androidx.compose.ui.text.f fVar = this.f9400a;
            if (iN < fVar.f12237a.length()) {
                int length2 = this.f9405g.f12237a.length() - 1;
                if (iN <= length2) {
                    length2 = iN;
                }
                long jO = zVar.o(length2);
                int i3 = androidx.compose.ui.text.A.c;
                int i10 = (int) (jO & 4294967295L);
                if (i10 > iN) {
                    length = this.f9402d.e(i10);
                    break;
                }
                iN++;
            } else {
                length = fVar.f12237a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer d() {
        int iE;
        androidx.compose.ui.text.z zVar = this.c;
        if (zVar == null) {
            return null;
        }
        for (int iN = n(); iN > 0; iN--) {
            int length = this.f9405g.f12237a.length() - 1;
            if (iN <= length) {
                length = iN;
            }
            long jO = zVar.o(length);
            int i3 = androidx.compose.ui.text.A.c;
            int i10 = (int) (jO >> 32);
            if (i10 < iN) {
                iE = this.f9402d.e(i10);
                return Integer.valueOf(iE);
            }
        }
        iE = 0;
        return Integer.valueOf(iE);
    }

    public final boolean e() {
        androidx.compose.ui.text.z zVar = this.c;
        return (zVar != null ? zVar.m(n()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int f(androidx.compose.ui.text.z zVar, int i3) {
        int iN = n();
        Q q3 = this.f9403e;
        if (q3.f9431a == null) {
            q3.f9431a = Float.valueOf(zVar.c(iN).f1555a);
        }
        int iG = zVar.g(iN);
        androidx.compose.ui.text.i iVar = zVar.f12469b;
        int i10 = iG + i3;
        if (i10 < 0) {
            return 0;
        }
        if (i10 >= iVar.f12275f) {
            return this.f9405g.f12237a.length();
        }
        float fE = zVar.e(i10) - 1;
        Float f10 = q3.f9431a;
        kotlin.jvm.internal.h.d(f10);
        float fFloatValue = f10.floatValue();
        if ((e() && fFloatValue >= zVar.j(i10)) || (!e() && fFloatValue <= zVar.i(i10))) {
            return zVar.f(i10, true);
        }
        return this.f9402d.e(iVar.b(p000a.a.b(f10.floatValue(), fE)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int g(androidx.compose.foundation.text.J j, int i3) {
        F.d dVarY;
        InterfaceC0759p interfaceC0759p = j.f9218b;
        androidx.compose.ui.text.z zVar = j.f9217a;
        if (interfaceC0759p == null) {
            dVarY = F.d.f1554e;
        } else {
            InterfaceC0759p interfaceC0759p2 = j.c;
            dVarY = interfaceC0759p2 != null ? interfaceC0759p2.y(interfaceC0759p, true) : null;
            if (dVarY == null) {
                dVarY = F.d.f1554e;
            }
        }
        long j2 = this.f9406h.f12345b;
        int i10 = androidx.compose.ui.text.A.c;
        int i11 = (int) (j2 & 4294967295L);
        androidx.compose.ui.text.input.q qVar = this.f9402d;
        F.d dVarC = zVar.c(qVar.g(i11));
        return qVar.e(zVar.f12469b.b(p000a.a.b(dVarC.f1555a, (F.f.b(dVarY.e()) * i3) + dVarC.f1556b)));
    }

    public final void h() {
        this.f9403e.f9431a = null;
        androidx.compose.ui.text.f fVar = this.f9405g;
        String str = fVar.f12237a;
        String str2 = fVar.f12237a;
        if (str.length() > 0) {
            int iP = AbstractC0498e.p(str2, androidx.compose.ui.text.A.e(this.f9404f));
            if (iP == androidx.compose.ui.text.A.e(this.f9404f) && iP != str2.length()) {
                iP = AbstractC0498e.p(str2, iP + 1);
            }
            m(iP, iP);
        }
    }

    public final void i() {
        this.f9403e.f9431a = null;
        androidx.compose.ui.text.f fVar = this.f9405g;
        String str = fVar.f12237a;
        String str2 = fVar.f12237a;
        if (str.length() > 0) {
            int iQ = AbstractC0498e.q(str2, androidx.compose.ui.text.A.f(this.f9404f));
            if (iQ == androidx.compose.ui.text.A.f(this.f9404f) && iQ != 0) {
                iQ = AbstractC0498e.q(str2, iQ - 1);
            }
            m(iQ, iQ);
        }
    }

    public final void j() {
        Integer numB;
        this.f9403e.f9431a = null;
        if (this.f9405g.f12237a.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        m(iIntValue, iIntValue);
    }

    public final void k() {
        Integer numValueOf = null;
        this.f9403e.f9431a = null;
        if (this.f9405g.f12237a.length() > 0) {
            androidx.compose.ui.text.z zVar = this.c;
            if (zVar != null) {
                int iF = androidx.compose.ui.text.A.f(this.f9404f);
                androidx.compose.ui.text.input.q qVar = this.f9402d;
                numValueOf = Integer.valueOf(qVar.e(zVar.k(zVar.g(qVar.g(iF)))));
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                m(iIntValue, iIntValue);
            }
        }
    }

    public final void l() {
        if (this.f9405g.f12237a.length() > 0) {
            int i3 = androidx.compose.ui.text.A.c;
            this.f9404f = androidx.compose.ui.text.x.b((int) (this.f9401b >> 32), (int) (this.f9404f & 4294967295L));
        }
    }

    public final void m(int i3, int i10) {
        this.f9404f = androidx.compose.ui.text.x.b(i3, i10);
    }

    public final int n() {
        long j = this.f9404f;
        int i3 = androidx.compose.ui.text.A.c;
        return this.f9402d.g((int) (j & 4294967295L));
    }
}
