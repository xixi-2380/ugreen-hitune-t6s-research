package androidx.compose.ui.node;

import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.layout.AbstractC0744a;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends Y {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C4.u f11744K;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final m0 f11745I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public C0785q f11746J;

    static {
        C4.u uVarF = androidx.compose.ui.graphics.C.f();
        int i3 = C0737u.f11264g;
        uVarF.p(C0737u.c);
        uVarF.x(1.0f);
        uVarF.y(1);
        f11744K = uVarF;
    }

    public r(B b10) {
        super(b10);
        m0 m0Var = new m0();
        m0Var.f11759d = 0;
        this.f11745I = m0Var;
        m0Var.f11763h = this;
        this.f11746J = b10.f11559d != null ? new C0785q(this) : null;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        C0780l c0780l = this.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.d((Y) b10.f11577z.f11667d, b10.k(), i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        C0780l c0780l = this.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.b((Y) b10.f11577z.f11667d, b10.k(), i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        f0(j);
        B b10 = this.f11682i;
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                ((B) objArr[i10]).f11548A.f11634o.k = LayoutNode$UsageByParent.NotUsed;
                i10++;
            } while (i10 < i3);
        }
        b1(b10.f11570q.a(this, b10.k(), j));
        W0();
        return this;
    }

    @Override // androidx.compose.ui.node.Y
    public final void J0() {
        if (this.f11746J == null) {
            this.f11746J = new C0785q(this);
        }
    }

    @Override // androidx.compose.ui.node.Y
    public final M M0() {
        return this.f11746J;
    }

    @Override // androidx.compose.ui.node.Y
    public final androidx.compose.ui.o O0() {
        return this.f11745I;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c A[EDGE_INSN: B:51:0x00c2->B:75:0x010c BREAK  A[LOOP:1: B:42:0x00aa->B:72:0x0101]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0111 A[LOOP:0: B:26:0x0058->B:78:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0117 A[EDGE_INSN: B:81:0x0117->B:79:0x0117 BREAK  A[LOOP:0: B:26:0x0058->B:78:0x0111], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // androidx.compose.ui.node.Y
    public final void S0(X x, long j, C0784p c0784p, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        d0 d0Var;
        long j2 = j;
        B b10 = this.f11682i;
        X x8 = x;
        if (!x8.e(b10)) {
            z12 = z11;
            z13 = false;
        } else if (p000a.a.Q(j2) && ((d0Var = this.f11681A) == null || !this.f11684m || d0Var.g(j2))) {
            z12 = z11;
            z13 = true;
        } else if (z10) {
            float fF0 = F0(j2, N0());
            if (Float.isInfinite(fF0) || Float.isNaN(fF0)) {
                z12 = z11;
                z13 = false;
            } else {
                z13 = true;
                z12 = false;
            }
        } else {
            z12 = z11;
            z13 = false;
        }
        if (z13) {
            int i3 = c0784p.c;
            androidx.compose.runtime.collection.d dVarR = b10.r();
            int i10 = dVarR.c;
            if (i10 > 0) {
                Object[] objArr = dVarR.f10719a;
                int i11 = i10 - 1;
                loop0: while (true) {
                    B b11 = (B) objArr[i11];
                    if (b11.B()) {
                        x8.d(b11, j2, c0784p, z10, z12);
                        long jA = c0784p.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) < CropImageView.DEFAULT_ASPECT_RATIO && ((int) (jA & 4294967295L)) != 0) {
                            androidx.compose.ui.o oVarQ0 = ((Y) b11.f11577z.f11667d).Q0(E.r(16));
                            if (oVarQ0 == null || !oVarQ0.f11766m) {
                                break;
                            }
                            androidx.compose.ui.o oVar = oVarQ0.f11757a;
                            if (!oVar.f11766m) {
                                throw new IllegalStateException("visitLocalDescendants called on an unattached node");
                            }
                            if ((oVar.f11759d & 16) == 0) {
                                break;
                            }
                            androidx.compose.ui.o oVar2 = oVar.f11761f;
                            while (true) {
                                if (oVar2 == null) {
                                    break loop0;
                                }
                                if ((oVar2.c & 16) != 0) {
                                    ?? E6 = oVar2;
                                    ?? dVar = 0;
                                    while (E6 != 0) {
                                        if (E6 instanceof j0) {
                                            if (((j0) E6).u0()) {
                                                c0784p.c = c0784p.f11743d - 1;
                                                break;
                                            }
                                        } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                                            androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                            int i12 = 0;
                                            while (oVar3 != null) {
                                                if ((oVar3.c & 16) != 0) {
                                                    i12++;
                                                    if (i12 == 1) {
                                                        E6 = E6;
                                                        dVar = dVar;
                                                        dVar = dVar;
                                                        E6 = oVar3;
                                                    } else {
                                                        if (dVar == 0) {
                                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                        }
                                                        if (E6 != 0) {
                                                            dVar.b(E6);
                                                            E6 = 0;
                                                        }
                                                        dVar.b(oVar3);
                                                    }
                                                } else {
                                                    E6 = E6;
                                                    dVar = dVar;
                                                }
                                                oVar3 = oVar3.f11761f;
                                                E6 = E6;
                                                dVar = dVar;
                                            }
                                            if (i12 == 1) {
                                                E6 = E6;
                                                dVar = dVar;
                                            } else {
                                                E6 = E6;
                                                dVar = dVar;
                                            }
                                        }
                                        E6 = E.e(dVar);
                                    }
                                }
                                oVar2 = oVar2.f11761f;
                            }
                            i11--;
                            if (i11 < 0) {
                                break;
                                break;
                            } else {
                                x8 = x;
                                j2 = j;
                            }
                        } else {
                            i11--;
                            if (i11 < 0) {
                                break;
                            }
                            x8 = x;
                            j2 = j;
                        }
                    } else {
                        i11--;
                        if (i11 < 0) {
                            break;
                            break;
                        } else {
                            x8 = x;
                            j2 = j;
                        }
                    }
                }
            }
            c0784p.c = i3;
        }
    }

    @Override // androidx.compose.ui.node.Y
    public final void Y0(InterfaceC0735s interfaceC0735s) {
        B b10 = this.f11682i;
        f0 f0VarB = E.B(b10);
        androidx.compose.runtime.collection.d dVarR = b10.r();
        int i3 = dVarR.c;
        if (i3 > 0) {
            Object[] objArr = dVarR.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (b11.B()) {
                    b11.h(interfaceC0735s);
                }
                i10++;
            } while (i10 < i3);
        }
        if (((androidx.compose.ui.platform.r) f0VarB).getShowLayoutBounds()) {
            H0(interfaceC0735s, f11744K);
        }
    }

    @Override // androidx.compose.ui.layout.V
    public final void a0(long j, float f10, Function1 function1) {
        Z0(j, f10, function1);
        if (this.f11642f) {
            return;
        }
        X0();
        this.f11682i.f11548A.f11634o.y0();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        C0780l c0780l = this.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.e((Y) b10.f11577z.f11667d, b10.k(), i3);
    }

    @Override // androidx.compose.ui.node.L
    public final int o0(AbstractC0744a abstractC0744a) {
        C0785q c0785q = this.f11746J;
        if (c0785q != null) {
            return c0785q.o0(abstractC0744a);
        }
        I i3 = this.f11682i.f11548A.f11634o;
        C c = i3.f11618t;
        if (!i3.f11610l) {
            J j = i3.f11605E;
            if (j.c == LayoutNode$LayoutState.Measuring) {
                c.f11702f = true;
                if (c.f11699b) {
                    j.f11626e = true;
                    j.f11627f = true;
                }
            } else {
                c.f11703g = true;
            }
        }
        i3.x().f11643g = true;
        i3.r();
        i3.x().f11643g = false;
        Integer num = (Integer) c.f11705i.get(abstractC0744a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        C0780l c0780l = this.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.c((Y) b10.f11577z.f11667d, b10.k(), i3);
    }
}
