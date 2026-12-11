package androidx.core.view;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class I0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f12709b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f12710a;

    static {
        B0 y0Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            y0Var = new A0();
        } else if (i3 >= 30) {
            y0Var = new z0();
        } else {
            y0Var = i3 >= 29 ? new y0() : new x0();
        }
        f12709b = y0Var.b().f12715a.a().f12715a.b().f12715a.c();
    }

    public I0(L0 l3) {
        this.f12710a = l3;
    }

    public L0 a() {
        return this.f12710a;
    }

    public L0 b() {
        return this.f12710a;
    }

    public L0 c() {
        return this.f12710a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        I0 i3 = (I0) obj;
        return p() == i3.p() && o() == i3.o() && Objects.equals(l(), i3.l()) && Objects.equals(j(), i3.j()) && Objects.equals(f(), i3.f());
    }

    public C0885m f() {
        return null;
    }

    public p093h0.c g(int i3) {
        return p093h0.c.f30714e;
    }

    public p093h0.c h(int i3) {
        if ((i3 & 8) == 0) {
            return p093h0.c.f30714e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
    }

    public p093h0.c i() {
        return l();
    }

    public p093h0.c j() {
        return p093h0.c.f30714e;
    }

    public p093h0.c k() {
        return l();
    }

    public p093h0.c l() {
        return p093h0.c.f30714e;
    }

    public p093h0.c m() {
        return l();
    }

    public L0 n(int i3, int i10, int i11, int i12) {
        return f12709b;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q(int i3) {
        return true;
    }

    public void d(View view) {
    }

    public void e(L0 l3) {
    }

    public void r(p093h0.c[] cVarArr) {
    }

    public void s(p093h0.c cVar) {
    }

    public void t(L0 l3) {
    }

    public void u(p093h0.c cVar) {
    }

    public void v(int i3) {
    }
}
