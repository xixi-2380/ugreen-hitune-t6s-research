package androidx.compose.foundation.text2.input.internal;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.InterfaceC0759p;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f9550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function2 f9551b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f9552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f9554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f9555g;

    public A() {
        x xVar = new x();
        this.f9550a = xVar;
        this.c = xVar;
        T t3 = T.c;
        this.f9552d = C0663c.J(null, t3);
        this.f9553e = C0663c.J(null, t3);
        this.f9554f = C0663c.J(null, t3);
        this.f9555g = C0663c.J(new T.e(0), T.f10671f);
    }

    public final long a(long j) {
        F.d dVarY;
        InterfaceC0759p interfaceC0759pD = d();
        F.d dVar = F.d.f1554e;
        if (interfaceC0759pD != null) {
            if (interfaceC0759pD.j()) {
                InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.f9554f.getValue();
                dVarY = interfaceC0759p != null ? interfaceC0759p.y(interfaceC0759pD, true) : null;
            } else {
                dVarY = dVar;
            }
            if (dVarY != null) {
                dVar = dVarY;
            }
        }
        return AbstractC0529c.b(j, dVar);
    }

    public final androidx.compose.ui.text.z b() {
        return (androidx.compose.ui.text.z) this.c.getValue();
    }

    public final int c(long j, boolean z10) {
        androidx.compose.ui.text.z zVarB = b();
        if (zVarB == null) {
            return -1;
        }
        if (z10) {
            j = a(j);
        }
        return zVarB.f12469b.b(AbstractC0529c.d(this, j));
    }

    public final InterfaceC0759p d() {
        return (InterfaceC0759p) this.f9552d.getValue();
    }

    public final boolean e(long j) {
        androidx.compose.ui.text.z zVarB = b();
        if (zVarB == null) {
            return false;
        }
        long jD = AbstractC0529c.d(this, a(j));
        int iH = zVarB.h(F.c.e(jD));
        return F.c.d(jD) >= zVarB.i(iH) && F.c.d(jD) <= zVarB.j(iH);
    }
}
