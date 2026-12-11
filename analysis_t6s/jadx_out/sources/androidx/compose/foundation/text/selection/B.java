package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.InterfaceC0759p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements androidx.compose.foundation.text.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9365a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9366b;
    public final /* synthetic */ Object c;

    public B(N n6, boolean z10) {
        this.c = n6;
        this.f9366b = z10;
    }

    @Override // androidx.compose.foundation.text.z
    public final void a() {
        C0521n c0521nF;
        C0516i c0516i;
        InterfaceC0759p interfaceC0759pC;
        androidx.compose.foundation.text.J jD;
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                boolean z10 = this.f9366b;
                if ((z10 ? (F.c) c.f9377n.getValue() : (F.c) c.f9378o.getValue()) != null && (c0521nF = c.f()) != null) {
                    InterfaceC0518k interfaceC0518kC = c.c(z10 ? c0521nF.f9461a : c0521nF.f9462b);
                    if (interfaceC0518kC != null && (interfaceC0759pC = (c0516i = (C0516i) interfaceC0518kC).c()) != null) {
                        long jA = c0516i.a(c0521nF, z10);
                        if (!p000a.a.Z(jA)) {
                            c.f9380q.setValue(new F.c(c.i().e(interfaceC0759pC, AbstractC0526t.a(jA))));
                            c.f9379p.setValue(z10 ? Handle.SelectionStart : Handle.SelectionEnd);
                            c.l(false);
                            break;
                        }
                    }
                }
                break;
            default:
                N n6 = (N) this.c;
                boolean z11 = this.f9366b;
                N.a(n6, z11 ? Handle.SelectionStart : Handle.SelectionEnd);
                long jA2 = AbstractC0526t.a(n6.i(z11));
                androidx.compose.foundation.text.I i3 = n6.f9413d;
                if (i3 != null && (jD = i3.d()) != null) {
                    long jE = jD.e(jA2);
                    n6.k = jE;
                    n6.f9422o.setValue(new F.c(jE));
                    n6.f9420m = F.c.f1550b;
                    n6.f9423p = -1;
                    androidx.compose.foundation.text.I i10 = n6.f9413d;
                    if (i10 != null) {
                        i10.f9211q.setValue(Boolean.TRUE);
                    }
                    n6.o(false);
                    break;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void b(long j) {
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                if (c.d() == null) {
                    return;
                }
                C0521n c0521nF = c.f();
                kotlin.jvm.internal.h.d(c0521nF);
                boolean z10 = this.f9366b;
                Object obj = c.f9367a.c.get(Long.valueOf((z10 ? c0521nF.f9461a : c0521nF.f9462b).c));
                if (obj == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
                }
                C0516i c0516i = (C0516i) ((InterfaceC0518k) obj);
                InterfaceC0759p interfaceC0759pC = c0516i.c();
                if (interfaceC0759pC == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.");
                }
                long jA = c0516i.a(c0521nF, z10);
                if (p000a.a.Z(jA)) {
                    return;
                }
                c.f9375l.setValue(new F.c(c.i().e(interfaceC0759pC, AbstractC0526t.a(jA))));
                c.f9376m.setValue(new F.c(F.c.f1550b));
                return;
            default:
                return;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void c() {
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                c.l(true);
                c.f9379p.setValue(null);
                c.f9380q.setValue(null);
                break;
            default:
                N n6 = (N) this.c;
                N.a(n6, null);
                n6.f9422o.setValue(null);
                n6.o(true);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void d(long j) {
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                Handle handleD = c.d();
                C0682i0 c0682i0 = c.f9375l;
                C0682i0 c0682i1 = c.f9376m;
                if (handleD != null) {
                    c0682i1.setValue(new F.c(F.c.g(((F.c) c0682i1.getValue()).f1553a, j)));
                    long jG = F.c.g(((F.c) c0682i0.getValue()).f1553a, ((F.c) c0682i1.getValue()).f1553a);
                    long j2 = ((F.c) c0682i0.getValue()).f1553a;
                    C0522o c0522o = C0523p.f9469h;
                    c.getClass();
                    if (c.n(jG, j2, this.f9366b, c0522o)) {
                        c0682i0.setValue(new F.c(jG));
                        c0682i1.setValue(new F.c(F.c.f1550b));
                    }
                    break;
                }
                break;
            default:
                N n6 = (N) this.c;
                long jG2 = F.c.g(n6.f9420m, j);
                n6.f9420m = jG2;
                n6.f9422o.setValue(new F.c(F.c.g(n6.k, jG2)));
                androidx.compose.ui.text.input.w wVarJ = n6.j();
                F.c cVarH = n6.h();
                kotlin.jvm.internal.h.d(cVarH);
                N.b(n6, wVarJ, cVarH.f1553a, false, this.f9366b, C0523p.f9469h, true);
                n6.o(false);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void onCancel() {
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                c.l(true);
                c.f9379p.setValue(null);
                c.f9380q.setValue(null);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void onStop() {
        switch (this.f9365a) {
            case 0:
                C c = (C) this.c;
                c.l(true);
                c.f9379p.setValue(null);
                c.f9380q.setValue(null);
                break;
            default:
                N n6 = (N) this.c;
                N.a(n6, null);
                n6.f9422o.setValue(null);
                n6.o(true);
                break;
        }
    }

    public B(boolean z10, C c) {
        this.f9366b = z10;
        this.c = c;
    }

    private final void e() {
    }

    private final void f(long j) {
    }
}
