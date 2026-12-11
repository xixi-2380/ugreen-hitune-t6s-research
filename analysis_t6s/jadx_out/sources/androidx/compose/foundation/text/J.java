package androidx.compose.foundation.text;

import androidx.compose.ui.layout.InterfaceC0759p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.z f9217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0759p f9218b;
    public InterfaceC0759p c;

    public J(androidx.compose.ui.text.z zVar) {
        this.f9217a = zVar;
    }

    public final long a(long j) {
        F.d dVarY;
        InterfaceC0759p interfaceC0759p = this.f9218b;
        F.d dVar = F.d.f1554e;
        if (interfaceC0759p != null) {
            if (interfaceC0759p.j()) {
                InterfaceC0759p interfaceC0759p2 = this.c;
                dVarY = interfaceC0759p2 != null ? interfaceC0759p2.y(interfaceC0759p, true) : null;
            } else {
                dVarY = dVar;
            }
            if (dVarY != null) {
                dVar = dVarY;
            }
        }
        float fD = F.c.d(j);
        float fD2 = dVar.f1555a;
        if (fD >= fD2) {
            float fD3 = F.c.d(j);
            fD2 = dVar.c;
            if (fD3 <= fD2) {
                fD2 = F.c.d(j);
            }
        }
        float fE = F.c.e(j);
        float fE2 = dVar.f1556b;
        if (fE >= fE2) {
            float fE3 = F.c.e(j);
            fE2 = dVar.f1557d;
            if (fE3 <= fE2) {
                fE2 = F.c.e(j);
            }
        }
        return p000a.a.b(fD2, fE2);
    }

    public final int b(long j, boolean z10) {
        if (z10) {
            j = a(j);
        }
        return this.f9217a.f12469b.b(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fE = F.c.e(jD);
        androidx.compose.ui.text.z zVar = this.f9217a;
        int iH = zVar.h(fE);
        return F.c.d(jD) >= zVar.i(iH) && F.c.d(jD) <= zVar.j(iH);
    }

    public final long d(long j) {
        InterfaceC0759p interfaceC0759p;
        InterfaceC0759p interfaceC0759p2 = this.f9218b;
        if (interfaceC0759p2 == null) {
            return j;
        }
        if (!interfaceC0759p2.j()) {
            interfaceC0759p2 = null;
        }
        if (interfaceC0759p2 == null || (interfaceC0759p = this.c) == null) {
            return j;
        }
        InterfaceC0759p interfaceC0759p3 = interfaceC0759p.j() ? interfaceC0759p : null;
        return interfaceC0759p3 == null ? j : interfaceC0759p2.e(interfaceC0759p3, j);
    }

    public final long e(long j) {
        InterfaceC0759p interfaceC0759p;
        InterfaceC0759p interfaceC0759p2 = this.f9218b;
        if (interfaceC0759p2 == null) {
            return j;
        }
        if (!interfaceC0759p2.j()) {
            interfaceC0759p2 = null;
        }
        if (interfaceC0759p2 == null || (interfaceC0759p = this.c) == null) {
            return j;
        }
        InterfaceC0759p interfaceC0759p3 = interfaceC0759p.j() ? interfaceC0759p : null;
        return interfaceC0759p3 == null ? j : interfaceC0759p3.e(interfaceC0759p2, j);
    }
}
