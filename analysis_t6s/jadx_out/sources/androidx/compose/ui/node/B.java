package androidx.compose.ui.node;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0711v;
import androidx.compose.runtime.InterfaceC0679h;
import androidx.compose.runtime.InterfaceC0712w;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.R0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC0679h, androidx.compose.ui.layout.X, g0, InterfaceC0776h, e0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0792y f11544J = new C0792y("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final p051dc.a f11545K = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNode$Companion$Constructor$1
        @Override // p051dc.a
        public final B invoke() {
            return new B(3);
        }
    };

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0791x f11546L = new C0791x();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final A4.f f11547M = new A4.f(6);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final J f11548A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public androidx.compose.ui.layout.C f11549B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Y f11550C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f11551D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public androidx.compose.ui.p f11552E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Function1 f11553F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Function1 f11554G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f11555H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f11556I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11558b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B f11559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0780l f11561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.runtime.collection.d f11562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B f11564i;
    public f0 j;
    public androidx.compose.ui.viewinterop.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11566m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.semantics.k f11567n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.ui.layout.H f11570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0780l f11571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public T.b f11572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LayoutDirection f11573t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public R0 f11574u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public InterfaceC0712w f11575v;
    public LayoutNode$UsageByParent w;
    public LayoutNode$UsageByParent x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final U f11577z;

    public B(int i3) {
        this((i3 & 1) == 0, androidx.compose.ui.semantics.n.f12128a.addAndGet(1));
    }

    public static boolean H(B b10) {
        I i3 = b10.f11548A.f11634o;
        T.a aVar = i3.f11609i ? new T.a(i3.f11485d) : null;
        if (aVar == null) {
            b10.getClass();
            return false;
        }
        if (b10.w == LayoutNode$UsageByParent.NotUsed) {
            b10.d();
        }
        return b10.f11548A.f11634o.B0(aVar.f4778a);
    }

    public static void M(B b10, boolean z10, int i3) {
        B bP;
        if ((i3 & 1) != 0) {
            z10 = false;
        }
        boolean z11 = (i3 & 2) != 0;
        if (b10.f11559d == null) {
            throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        f0 f0Var = b10.j;
        if (f0Var == null || b10.f11566m || b10.f11557a) {
            return;
        }
        ((androidx.compose.ui.platform.r) f0Var).w(b10, true, z10, z11);
        G g3 = b10.f11548A.f11635p;
        kotlin.jvm.internal.h.d(g3);
        J j = g3.x;
        B bP2 = j.f11623a.p();
        LayoutNode$UsageByParent layoutNode$UsageByParent = j.f11623a.w;
        if (bP2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        while (bP2.w == layoutNode$UsageByParent && (bP = bP2.p()) != null) {
            bP2 = bP;
        }
        int i10 = F.f11582b[layoutNode$UsageByParent.ordinal()];
        if (i10 == 1) {
            if (bP2.f11559d != null) {
                M(bP2, z10, 2);
                return;
            } else {
                O(bP2, z10, 2);
                return;
            }
        }
        if (i10 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (bP2.f11559d != null) {
            bP2.L(z10);
        } else {
            bP2.N(z10);
        }
    }

    public static void O(B b10, boolean z10, int i3) {
        f0 f0Var;
        B bP;
        if ((i3 & 1) != 0) {
            z10 = false;
        }
        boolean z11 = (i3 & 2) != 0;
        if (b10.f11566m || b10.f11557a || (f0Var = b10.j) == null) {
            return;
        }
        ((androidx.compose.ui.platform.r) f0Var).w(b10, false, z10, z11);
        B b11 = b10.f11548A.f11634o.f11605E.f11623a;
        B bP2 = b11.p();
        LayoutNode$UsageByParent layoutNode$UsageByParent = b11.w;
        if (bP2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        while (bP2.w == layoutNode$UsageByParent && (bP = bP2.p()) != null) {
            bP2 = bP;
        }
        int i10 = H.f11600b[layoutNode$UsageByParent.ordinal()];
        if (i10 == 1) {
            O(bP2, z10, 2);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            bP2.N(z10);
        }
    }

    public static void P(B b10) {
        J j = b10.f11548A;
        if (A.f11543a[j.c.ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + j.c);
        }
        if (j.f11628g) {
            M(b10, true, 2);
            return;
        }
        if (j.f11629h) {
            b10.L(true);
        }
        if (j.f11625d) {
            O(b10, true, 2);
        } else if (j.f11626e) {
            b10.N(true);
        }
    }

    public final boolean A() {
        return this.j != null;
    }

    public final boolean B() {
        return this.f11548A.f11634o.f11616r;
    }

    public final Boolean C() {
        G g3 = this.f11548A.f11635p;
        if (g3 != null) {
            return Boolean.valueOf(g3.f11592p);
        }
        return null;
    }

    public final void D() {
        B bP;
        if (this.w == LayoutNode$UsageByParent.NotUsed) {
            e();
        }
        G g3 = this.f11548A.f11635p;
        kotlin.jvm.internal.h.d(g3);
        try {
            g3.f11584f = true;
            if (!g3.k) {
                throw new IllegalStateException("replace() called on item that was not placed");
            }
            g3.w = false;
            boolean z10 = g3.f11592p;
            g3.a0(g3.f11590n, CropImageView.DEFAULT_ASPECT_RATIO, null);
            if (z10 && !g3.w && (bP = g3.x.f11623a.p()) != null) {
                bP.L(false);
            }
            g3.f11584f = false;
        } catch (Throwable th) {
            g3.f11584f = false;
            throw th;
        }
    }

    public final void E(int i3, int i10, int i11) {
        if (i3 == i10) {
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i3 > i10 ? i3 + i12 : i3;
            int i14 = i3 > i10 ? i10 + i12 : (i10 + i11) - 2;
            C0780l c0780l = this.f11561f;
            androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) c0780l.f11735b;
            p051dc.a aVar = (p051dc.a) c0780l.c;
            Object objM = dVar.m(i13);
            aVar.invoke();
            ((androidx.compose.runtime.collection.d) c0780l.f11735b).a(i14, (B) objM);
            aVar.invoke();
        }
        G();
        z();
        x();
    }

    public final void F(B b10) {
        if (b10.f11548A.f11633n > 0) {
            J j = this.f11548A;
            j.b(j.f11633n - 1);
        }
        if (this.j != null) {
            b10.g();
        }
        b10.f11564i = null;
        ((Y) b10.f11577z.f11667d).k = null;
        if (b10.f11557a) {
            this.f11560e--;
            androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) b10.f11561f.f11735b;
            int i3 = dVar.c;
            if (i3 > 0) {
                Object[] objArr = dVar.f10719a;
                int i10 = 0;
                do {
                    ((Y) ((B) objArr[i10]).f11577z.f11667d).k = null;
                    i10++;
                } while (i10 < i3);
            }
        }
        z();
        G();
    }

    public final void G() {
        if (!this.f11557a) {
            this.f11569p = true;
            return;
        }
        B bP = p();
        if (bP != null) {
            bP.G();
        }
    }

    public final void I() {
        C0780l c0780l = this.f11561f;
        int i3 = ((androidx.compose.runtime.collection.d) c0780l.f11735b).c;
        while (true) {
            i3--;
            if (-1 >= i3) {
                ((androidx.compose.runtime.collection.d) c0780l.f11735b).f();
                ((p051dc.a) c0780l.c).invoke();
                return;
            }
            F((B) ((androidx.compose.runtime.collection.d) c0780l.f11735b).f10719a[i3]);
        }
    }

    public final void J(int i3, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(d1.m(i10, "count (", ") must be greater than 0").toString());
        }
        int i11 = (i10 + i3) - 1;
        if (i3 > i11) {
            return;
        }
        while (true) {
            C0780l c0780l = this.f11561f;
            Object objM = ((androidx.compose.runtime.collection.d) c0780l.f11735b).m(i11);
            ((p051dc.a) c0780l.c).invoke();
            F((B) objM);
            if (i11 == i3) {
                return;
            } else {
                i11--;
            }
        }
    }

    public final void K() {
        B bP;
        if (this.w == LayoutNode$UsageByParent.NotUsed) {
            e();
        }
        I i3 = this.f11548A.f11634o;
        i3.getClass();
        try {
            i3.f11606f = true;
            if (!i3.j) {
                throw new IllegalStateException("replace called on unplaced item");
            }
            boolean z10 = i3.f11616r;
            i3.A0(i3.f11611m, i3.f11613o, i3.f11612n);
            if (z10 && !i3.f11622z && (bP = i3.f11605E.f11623a.p()) != null) {
                bP.N(false);
            }
            i3.f11606f = false;
        } catch (Throwable th) {
            i3.f11606f = false;
            throw th;
        }
    }

    public final void L(boolean z10) {
        f0 f0Var;
        if (this.f11557a || (f0Var = this.j) == null) {
            return;
        }
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) f0Var;
        if (rVar.f11991E.n(this, z10)) {
            rVar.A(null);
        }
    }

    public final void N(boolean z10) {
        f0 f0Var;
        if (this.f11557a || (f0Var = this.j) == null) {
            return;
        }
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) f0Var;
        if (rVar.f11991E.p(this, z10)) {
            rVar.A(null);
        }
    }

    public final void Q() {
        int i3;
        U u3 = this.f11577z;
        androidx.compose.ui.o oVar = (m0) u3.f11668e;
        for (androidx.compose.ui.o oVar2 = (m0) u3.f11668e; oVar2 != null; oVar2 = oVar2.f11760e) {
            if (oVar2.f11766m) {
                oVar2.I0();
            }
        }
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) u3.f11670g;
        if (dVar != null && (i3 = dVar.c) > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                androidx.compose.ui.n nVar = (androidx.compose.ui.n) objArr[i10];
                if (nVar instanceof SuspendPointerInputElement) {
                    dVar.o(i10, new ForceUpdateElement((S) nVar));
                }
                i10++;
            } while (i10 < i3);
        }
        for (androidx.compose.ui.o oVar3 = oVar; oVar3 != null; oVar3 = oVar3.f11760e) {
            if (oVar3.f11766m) {
                oVar3.K0();
            }
        }
        while (oVar != null) {
            if (oVar.f11766m) {
                oVar.E0();
            }
            oVar = oVar.f11760e;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return A();
    }

    public final void S() {
        androidx.compose.runtime.collection.d dVarS = s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b10 = (B) objArr[i10];
                LayoutNode$UsageByParent layoutNode$UsageByParent = b10.x;
                b10.w = layoutNode$UsageByParent;
                if (layoutNode$UsageByParent != LayoutNode$UsageByParent.NotUsed) {
                    b10.S();
                }
                i10++;
            } while (i10 < i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public final void T(InterfaceC0712w interfaceC0712w) {
        this.f11575v = interfaceC0712w;
        androidx.compose.runtime.R0 r3 = AbstractC0801d0.f11932e;
        androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) interfaceC0712w;
        fVar.getClass();
        U((T.b) C0663c.L(fVar, r3));
        LayoutDirection layoutDirection = (LayoutDirection) C0663c.L(fVar, AbstractC0801d0.k);
        if (this.f11573t != layoutDirection) {
            this.f11573t = layoutDirection;
            x();
            B bP = p();
            if (bP != null) {
                bP.v();
            }
            w();
        }
        Y((R0) C0663c.L(fVar, AbstractC0801d0.f11941p));
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) this.f11577z.f11669f;
        if ((oVar.f11759d & 32768) != 0) {
            while (oVar != null) {
                if ((oVar.c & 32768) != 0) {
                    ?? E6 = oVar;
                    ?? dVar = 0;
                    while (E6 != 0) {
                        if (E6 instanceof InterfaceC0777i) {
                            androidx.compose.ui.o oVar2 = ((androidx.compose.ui.o) ((InterfaceC0777i) E6)).f11757a;
                            if (oVar2.f11766m) {
                                E.j(oVar2);
                            } else {
                                oVar2.j = true;
                            }
                        } else if ((E6.c & 32768) != 0 && (E6 instanceof AbstractC0779k)) {
                            androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                            int i3 = 0;
                            while (oVar3 != null) {
                                if ((oVar3.c & 32768) != 0) {
                                    i3++;
                                    if (i3 == 1) {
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
                            if (i3 == 1) {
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
                if ((oVar.f11759d & 32768) == 0) {
                    return;
                } else {
                    oVar = oVar.f11761f;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void U(T.b bVar) {
        if (kotlin.jvm.internal.h.b(this.f11572s, bVar)) {
            return;
        }
        this.f11572s = bVar;
        x();
        B bP = p();
        if (bP != null) {
            bP.v();
        }
        w();
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) this.f11577z.f11669f;
        if ((oVar.f11759d & 16) != 0) {
            while (oVar != null) {
                if ((oVar.c & 16) != 0) {
                    ?? E6 = oVar;
                    ?? dVar = 0;
                    while (E6 != 0) {
                        if (E6 instanceof j0) {
                            ((j0) E6).e0();
                        } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                            androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                            int i3 = 0;
                            E6 = E6;
                            dVar = dVar;
                            while (oVar2 != null) {
                                if ((oVar2.c & 16) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        dVar = dVar;
                                        E6 = oVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (E6 != 0) {
                                            dVar.b(E6);
                                            E6 = 0;
                                        }
                                        dVar.b(oVar2);
                                    }
                                }
                                oVar2 = oVar2.f11761f;
                                E6 = E6;
                                dVar = dVar;
                            }
                            if (i3 == 1) {
                            }
                        }
                        E6 = E.e(dVar);
                    }
                }
                if ((oVar.f11759d & 16) == 0) {
                    return;
                } else {
                    oVar = oVar.f11761f;
                }
            }
        }
    }

    public final void V(B b10) {
        if (kotlin.jvm.internal.h.b(b10, this.f11559d)) {
            return;
        }
        this.f11559d = b10;
        if (b10 != null) {
            J j = this.f11548A;
            if (j.f11635p == null) {
                j.f11635p = new G(j);
            }
            U u3 = this.f11577z;
            Y y6 = ((r) u3.c).j;
            for (Y y10 = (Y) u3.f11667d; !kotlin.jvm.internal.h.b(y10, y6) && y10 != null; y10 = y10.j) {
                y10.J0();
            }
        }
        x();
    }

    public final void W(androidx.compose.ui.layout.H h10) {
        if (kotlin.jvm.internal.h.b(this.f11570q, h10)) {
            return;
        }
        this.f11570q = h10;
        ((C0682i0) this.f11571r.c).setValue(h10);
        x();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void X(androidx.compose.ui.p pVar) {
        boolean z10;
        androidx.compose.runtime.collection.d dVar;
        if (this.f11557a && this.f11552E != androidx.compose.ui.m.f11532a) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.f11556I) {
            throw new IllegalArgumentException("modifier is updated when deactivated");
        }
        this.f11552E = pVar;
        U u3 = this.f11577z;
        r rVar = (r) u3.c;
        androidx.compose.ui.o oVar = (m0) u3.f11668e;
        B b10 = (B) u3.f11666b;
        androidx.compose.ui.o oVar2 = (androidx.compose.ui.o) u3.f11669f;
        androidx.compose.ui.o oVarB = W.f11673a;
        if (oVar2 == oVarB) {
            throw new IllegalStateException("padChain called on already padded chain");
        }
        oVar2.f11760e = oVarB;
        oVarB.f11761f = oVar2;
        androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) u3.f11670g;
        int i3 = 0;
        int i10 = dVar2 != null ? dVar2.c : 0;
        final androidx.compose.runtime.collection.d dVar3 = (androidx.compose.runtime.collection.d) u3.f11671h;
        if (dVar3 == null) {
            dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.n[16]);
        }
        int i11 = dVar3.c;
        if (i11 < 16) {
            i11 = 16;
        }
        androidx.compose.runtime.collection.d dVar4 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.p[i11]);
        dVar4.b(pVar);
        Function1 function1 = null;
        while (true) {
            z10 = true;
            if (!dVar4.k()) {
                break;
            }
            androidx.compose.ui.p pVar2 = (androidx.compose.ui.p) dVar4.m(dVar4.c - 1);
            if (pVar2 instanceof androidx.compose.ui.j) {
                androidx.compose.ui.j jVar = (androidx.compose.ui.j) pVar2;
                dVar4.b(jVar.f11451b);
                dVar4.b(jVar.f11450a);
            } else if (pVar2 instanceof androidx.compose.ui.n) {
                dVar3.b(pVar2);
            } else {
                if (function1 == null) {
                    function1 = new Function1() { // from class: androidx.compose.ui.node.NodeChainKt$fillVector$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(androidx.compose.ui.n nVar) {
                            dVar3.b(nVar);
                            return Boolean.TRUE;
                        }
                    };
                }
                pVar2.m(function1);
                function1 = function1;
            }
        }
        if (dVar3.c == i10) {
            androidx.compose.ui.o oVar3 = oVarB.f11761f;
            int i12 = 0;
            while (oVar3 != null && i12 < i10) {
                if (dVar2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                androidx.compose.ui.n nVar = (androidx.compose.ui.n) dVar2.f10719a[i12];
                androidx.compose.ui.n nVar2 = (androidx.compose.ui.n) dVar3.f10719a[i12];
                int iA = W.a(nVar, nVar2);
                if (iA == 0) {
                    oVar3 = oVar3.f11760e;
                    break;
                }
                if (iA == 1) {
                    U.l(nVar, nVar2, oVar3);
                }
                oVar3 = oVar3.f11761f;
                i12++;
            }
            androidx.compose.ui.o oVar4 = oVar3;
            if (i12 >= i10) {
                z10 = false;
                dVar = dVar3;
            } else {
                if (dVar2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                if (oVar4 == null) {
                    throw new IllegalStateException("structuralUpdate requires a non-null tail");
                }
                dVar = dVar3;
                u3.j(i12, dVar2, dVar, oVar4, b10.A());
            }
        } else if (!b10.A() && i10 == 0) {
            for (int i13 = 0; i13 < dVar3.c; i13++) {
                oVarB = U.b((androidx.compose.ui.n) dVar3.f10719a[i13], oVarB);
            }
            for (androidx.compose.ui.o oVar5 = oVar.f11760e; oVar5 != null && oVar5 != W.f11673a; oVar5 = oVar5.f11760e) {
                i3 |= oVar5.c;
                oVar5.f11759d = i3;
            }
            dVar = dVar3;
        } else if (dVar3.c != 0) {
            if (dVar2 == null) {
                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.n[16]);
            }
            dVar = dVar3;
            u3.j(0, dVar2, dVar, oVarB, b10.A());
        } else {
            if (dVar2 == null) {
                throw new IllegalStateException("expected prior modifier list to be non-empty");
            }
            androidx.compose.ui.o oVar6 = oVarB.f11761f;
            for (int i14 = 0; oVar6 != null && i14 < dVar2.c; i14++) {
                oVar6 = U.d(oVar6).f11761f;
            }
            B bP = b10.p();
            rVar.k = bP != null ? (r) bP.f11577z.c : null;
            u3.f11667d = rVar;
            z10 = false;
            dVar = dVar3;
        }
        u3.f11670g = dVar;
        if (dVar2 != null) {
            dVar2.f();
        } else {
            dVar2 = null;
        }
        u3.f11671h = dVar2;
        V v3 = W.f11673a;
        androidx.compose.ui.o oVar7 = v3.f11761f;
        if (oVar7 != null) {
            oVar = oVar7;
        }
        oVar.f11760e = null;
        v3.f11761f = null;
        v3.f11759d = -1;
        v3.f11763h = null;
        if (oVar == v3) {
            throw new IllegalStateException("trimChain did not update the head");
        }
        u3.f11669f = oVar;
        if (z10) {
            u3.k();
        }
        this.f11548A.e();
        if (u3.h(512) && this.f11559d == null) {
            V(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void Y(R0 r3) {
        if (kotlin.jvm.internal.h.b(this.f11574u, r3)) {
            return;
        }
        this.f11574u = r3;
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) this.f11577z.f11669f;
        if ((oVar.f11759d & 16) != 0) {
            while (oVar != null) {
                if ((oVar.c & 16) != 0) {
                    ?? E6 = oVar;
                    ?? dVar = 0;
                    while (E6 != 0) {
                        if (E6 instanceof j0) {
                            ((j0) E6).x0();
                        } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                            androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                            int i3 = 0;
                            E6 = E6;
                            dVar = dVar;
                            while (oVar2 != null) {
                                if ((oVar2.c & 16) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        dVar = dVar;
                                        E6 = oVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (E6 != 0) {
                                            dVar.b(E6);
                                            E6 = 0;
                                        }
                                        dVar.b(oVar2);
                                    }
                                }
                                oVar2 = oVar2.f11761f;
                                E6 = E6;
                                dVar = dVar;
                            }
                            if (i3 == 1) {
                            }
                        }
                        E6 = E.e(dVar);
                    }
                }
                if ((oVar.f11759d & 16) == 0) {
                    return;
                } else {
                    oVar = oVar.f11761f;
                }
            }
        }
    }

    public final void Z() {
        if (this.f11560e <= 0 || !this.f11563h) {
            return;
        }
        int i3 = 0;
        this.f11563h = false;
        androidx.compose.runtime.collection.d dVar = this.f11562g;
        if (dVar == null) {
            dVar = new androidx.compose.runtime.collection.d(new B[16]);
            this.f11562g = dVar;
        }
        dVar.f();
        androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) this.f11561f.f11735b;
        int i10 = dVar2.c;
        if (i10 > 0) {
            Object[] objArr = dVar2.f10719a;
            do {
                B b10 = (B) objArr[i3];
                if (b10.f11557a) {
                    dVar.c(dVar.c, b10.s());
                } else {
                    dVar.b(b10);
                }
                i3++;
            } while (i3 < i10);
        }
        J j = this.f11548A;
        j.f11634o.f11620v = true;
        G g3 = j.f11635p;
        if (g3 != null) {
            g3.f11595s = true;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void a() {
        androidx.compose.ui.viewinterop.c cVar = this.k;
        if (cVar != null) {
            cVar.a();
        }
        androidx.compose.ui.layout.C c = this.f11549B;
        if (c != null) {
            c.e(true);
        }
        this.f11556I = true;
        Q();
        if (A()) {
            y();
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void b() {
        if (!A()) {
            throw new IllegalArgumentException("onReuse is only expected on attached node");
        }
        androidx.compose.ui.viewinterop.c cVar = this.k;
        if (cVar != null) {
            cVar.b();
        }
        androidx.compose.ui.layout.C c = this.f11549B;
        if (c != null) {
            c.e(false);
        }
        if (this.f11556I) {
            this.f11556I = false;
            y();
        } else {
            Q();
        }
        this.f11558b = androidx.compose.ui.semantics.n.f12128a.addAndGet(1);
        U u3 = this.f11577z;
        for (androidx.compose.ui.o oVar = (androidx.compose.ui.o) u3.f11669f; oVar != null; oVar = oVar.f11761f) {
            oVar.D0();
        }
        u3.i();
        P(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(f0 f0Var) {
        B b10;
        if (this.j != null) {
            throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + f(0)).toString());
        }
        B b11 = this.f11564i;
        if (b11 != null && !kotlin.jvm.internal.h.b(b11.j, f0Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(f0Var);
            sb2.append(") than the parent's owner(");
            B bP = p();
            sb2.append(bP != null ? bP.j : null);
            sb2.append("). This tree: ");
            sb2.append(f(0));
            sb2.append(" Parent tree: ");
            B b12 = this.f11564i;
            sb2.append(b12 != null ? b12.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        B bP2 = p();
        J j = this.f11548A;
        if (bP2 == null) {
            j.f11634o.f11616r = true;
            G g3 = j.f11635p;
            if (g3 != null) {
                g3.f11592p = true;
            }
        }
        U u3 = this.f11577z;
        ((Y) u3.f11667d).k = bP2 != null ? (r) bP2.f11577z.c : null;
        this.j = f0Var;
        this.f11565l = (bP2 != null ? bP2.f11565l : -1) + 1;
        if (u3.h(8)) {
            y();
        }
        f0Var.getClass();
        if (this.c) {
            V(this);
        } else {
            B b13 = this.f11564i;
            if (b13 == null || (b10 = b13.f11559d) == null) {
                b10 = this.f11559d;
            }
            V(b10);
        }
        if (!this.f11556I) {
            for (androidx.compose.ui.o oVar = (androidx.compose.ui.o) u3.f11669f; oVar != null; oVar = oVar.f11761f) {
                oVar.D0();
            }
        }
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) this.f11561f.f11735b;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                ((B) objArr[i10]).c(f0Var);
                i10++;
            } while (i10 < i3);
        }
        if (!this.f11556I) {
            u3.i();
        }
        x();
        if (bP2 != null) {
            bP2.x();
        }
        Y y6 = ((r) u3.c).j;
        for (Y y10 = (Y) u3.f11667d; !kotlin.jvm.internal.h.b(y10, y6) && y10 != null; y10 = y10.j) {
            y10.g1(y10.f11685n, true);
            d0 d0Var = y10.f11681A;
            if (d0Var != null) {
                d0Var.invalidate();
            }
        }
        Function1 function1 = this.f11553F;
        if (function1 != null) {
            function1.invoke(f0Var);
        }
        j.e();
        if (this.f11556I) {
            return;
        }
        androidx.compose.ui.o oVar2 = (androidx.compose.ui.o) u3.f11669f;
        if ((oVar2.f11759d & 7168) != 0) {
            while (oVar2 != null) {
                int i11 = oVar2.c;
                if (((i11 & 4096) != 0) | (((i11 & 1024) != 0) | ((i11 & 2048) != 0) ? 1 : 0)) {
                    E.g(oVar2);
                }
                oVar2 = oVar2.f11761f;
            }
        }
    }

    public final void d() {
        this.x = this.w;
        this.w = LayoutNode$UsageByParent.NotUsed;
        androidx.compose.runtime.collection.d dVarS = s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b10 = (B) objArr[i10];
                if (b10.w != LayoutNode$UsageByParent.NotUsed) {
                    b10.d();
                }
                i10++;
            } while (i10 < i3);
        }
    }

    public final void e() {
        this.x = this.w;
        this.w = LayoutNode$UsageByParent.NotUsed;
        androidx.compose.runtime.collection.d dVarS = s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b10 = (B) objArr[i10];
                if (b10.w == LayoutNode$UsageByParent.InLayoutBlock) {
                    b10.e();
                }
                i10++;
            } while (i10 < i3);
        }
    }

    public final String f(int i3) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        androidx.compose.runtime.collection.d dVarS = s();
        int i11 = dVarS.c;
        if (i11 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i12 = 0;
            do {
                sb2.append(((B) objArr[i12]).f(i3 + 1));
                i12++;
            } while (i12 < i11);
        }
        String string = sb2.toString();
        if (i3 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void g() {
        C c;
        f0 f0Var = this.j;
        if (f0Var == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            B bP = p();
            sb2.append(bP != null ? bP.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        U u3 = this.f11577z;
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) u3.f11669f;
        androidx.compose.ui.o oVar2 = (m0) u3.f11668e;
        if ((oVar.f11759d & 1024) != 0) {
            for (androidx.compose.ui.o oVar3 = oVar2; oVar3 != null; oVar3 = oVar3.f11760e) {
                if ((oVar3.c & 1024) != 0) {
                    androidx.compose.runtime.collection.d dVar = null;
                    androidx.compose.ui.o oVarE = oVar3;
                    while (oVarE != null) {
                        if (oVarE instanceof androidx.compose.ui.focus.w) {
                            androidx.compose.ui.focus.w wVar = (androidx.compose.ui.focus.w) oVarE;
                            if (wVar.O0().isFocused()) {
                                ((androidx.compose.ui.focus.l) ((androidx.compose.ui.platform.r) E.B(this)).getFocusOwner()).b(true, false);
                                wVar.Q0();
                            }
                        } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                            int i3 = 0;
                            for (androidx.compose.ui.o oVar4 = ((AbstractC0779k) oVarE).f11733o; oVar4 != null; oVar4 = oVar4.f11761f) {
                                if ((oVar4.c & 1024) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        oVarE = oVar4;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (oVarE != null) {
                                            dVar.b(oVarE);
                                            oVarE = null;
                                        }
                                        dVar.b(oVar4);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        oVarE = E.e(dVar);
                    }
                }
            }
        }
        B bP2 = p();
        J j = this.f11548A;
        if (bP2 != null) {
            bP2.v();
            bP2.x();
            I i10 = j.f11634o;
            LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
            i10.k = layoutNode$UsageByParent;
            G g3 = j.f11635p;
            if (g3 != null) {
                g3.f11587i = layoutNode$UsageByParent;
            }
        }
        C c10 = j.f11634o.f11618t;
        c10.f11699b = true;
        c10.c = false;
        c10.f11701e = false;
        c10.f11700d = false;
        c10.f11702f = false;
        c10.f11703g = false;
        c10.f11704h = null;
        G g10 = j.f11635p;
        if (g10 != null && (c = g10.f11593q) != null) {
            c.f11699b = true;
            c.c = false;
            c.f11701e = false;
            c.f11700d = false;
            c.f11702f = false;
            c.f11703g = false;
            c.f11704h = null;
        }
        Function1 function1 = this.f11554G;
        if (function1 != null) {
            function1.invoke(f0Var);
        }
        if (u3.h(8)) {
            y();
        }
        for (androidx.compose.ui.o oVar5 = oVar2; oVar5 != null; oVar5 = oVar5.f11760e) {
            if (oVar5.f11766m) {
                oVar5.K0();
            }
        }
        this.f11566m = true;
        androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) this.f11561f.f11735b;
        int i11 = dVar2.c;
        if (i11 > 0) {
            Object[] objArr = dVar2.f10719a;
            int i12 = 0;
            do {
                ((B) objArr[i12]).g();
                i12++;
            } while (i12 < i11);
        }
        this.f11566m = false;
        while (oVar2 != null) {
            if (oVar2.f11766m) {
                oVar2.E0();
            }
            oVar2 = oVar2.f11760e;
        }
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) f0Var;
        C0780l c0780l = rVar.f11991E.f11653b;
        ((C0780l) c0780l.f11735b).f(this);
        ((C0780l) c0780l.c).f(this);
        rVar.f12047v = true;
        this.j = null;
        V(null);
        this.f11565l = 0;
        I i13 = j.f11634o;
        i13.f11608h = Integer.MAX_VALUE;
        i13.f11607g = Integer.MAX_VALUE;
        i13.f11616r = false;
        G g11 = j.f11635p;
        if (g11 != null) {
            g11.f11586h = Integer.MAX_VALUE;
            g11.f11585g = Integer.MAX_VALUE;
            g11.f11592p = false;
        }
    }

    public final void h(InterfaceC0735s interfaceC0735s) {
        ((Y) this.f11577z.f11667d).G0(interfaceC0735s);
    }

    public final void i() {
        if (this.f11559d != null) {
            M(this, false, 1);
        } else {
            O(this, false, 1);
        }
        I i3 = this.f11548A.f11634o;
        T.a aVar = i3.f11609i ? new T.a(i3.f11485d) : null;
        if (aVar != null) {
            f0 f0Var = this.j;
            if (f0Var != null) {
                ((androidx.compose.ui.platform.r) f0Var).s(this, aVar.f4778a);
                return;
            }
            return;
        }
        f0 f0Var2 = this.j;
        if (f0Var2 != null) {
            ((androidx.compose.ui.platform.r) f0Var2).r(true);
        }
    }

    public final List j() {
        G g3 = this.f11548A.f11635p;
        kotlin.jvm.internal.h.d(g3);
        androidx.compose.runtime.collection.d dVar = g3.f11594r;
        J j = g3.x;
        j.f11623a.l();
        if (!g3.f11595s) {
            return dVar.e();
        }
        B b10 = j.f11623a;
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (dVar.c <= i10) {
                    G g10 = b11.f11548A.f11635p;
                    kotlin.jvm.internal.h.d(g10);
                    dVar.b(g10);
                } else {
                    G g11 = b11.f11548A.f11635p;
                    kotlin.jvm.internal.h.d(g11);
                    dVar.o(i10, g11);
                }
                i10++;
            } while (i10 < i3);
        }
        dVar.n(((androidx.compose.runtime.collection.a) b10.l()).f10714a.c, dVar.c);
        g3.f11595s = false;
        return dVar.e();
    }

    public final List k() {
        return this.f11548A.f11634o.o0();
    }

    public final List l() {
        return s().e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.semantics.k] */
    public final androidx.compose.ui.semantics.k m() {
        if (!this.f11577z.h(8) || this.f11567n != null) {
            return this.f11567n;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = new androidx.compose.ui.semantics.k();
        h0 snapshotObserver = ((androidx.compose.ui.platform.r) E.B(this)).getSnapshotObserver();
        snapshotObserver.b(this, snapshotObserver.f11727d, new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNode$collapsedSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m314invoke();
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.o] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v11 */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.o] */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8 */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v10 */
            /* JADX WARN: Type inference failed for: r4v11 */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
            /* JADX WARN: Type inference failed for: r4v4 */
            /* JADX WARN: Type inference failed for: r4v5 */
            /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
            /* JADX WARN: Type inference failed for: r4v8 */
            /* JADX WARN: Type inference failed for: r4v9 */
            /* JADX WARN: Type inference failed for: r5v11 */
            /* JADX WARN: Type inference failed for: r5v7, types: [T, androidx.compose.ui.semantics.k] */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m314invoke() {
                U u3 = this.this$0.f11577z;
                Ref$ObjectRef<androidx.compose.ui.semantics.k> ref$ObjectRef2 = ref$ObjectRef;
                if ((((androidx.compose.ui.o) u3.f11669f).f11759d & 8) != 0) {
                    for (androidx.compose.ui.o oVar = (m0) u3.f11668e; oVar != null; oVar = oVar.f11760e) {
                        if ((oVar.c & 8) != 0) {
                            ?? E6 = oVar;
                            ?? dVar = 0;
                            while (E6 != 0) {
                                if (E6 instanceof l0) {
                                    l0 l0Var = (l0) E6;
                                    if (l0Var.y()) {
                                        ?? kVar = new androidx.compose.ui.semantics.k();
                                        ref$ObjectRef2.element = kVar;
                                        kVar.c = true;
                                    }
                                    if (l0Var.y0()) {
                                        ref$ObjectRef2.element.f12127b = true;
                                    }
                                    l0Var.w0(ref$ObjectRef2.element);
                                } else if ((E6.c & 8) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                                    int i3 = 0;
                                    while (oVar2 != null) {
                                        if ((oVar2.c & 8) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                E6 = E6;
                                                dVar = dVar;
                                                dVar = dVar;
                                                E6 = oVar2;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar.b(oVar2);
                                            }
                                        } else {
                                            E6 = E6;
                                            dVar = dVar;
                                        }
                                        oVar2 = oVar2.f11761f;
                                        E6 = E6;
                                        dVar = dVar;
                                    }
                                    if (i3 == 1) {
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
                    }
                }
            }
        });
        T t3 = ref$ObjectRef.element;
        this.f11567n = (androidx.compose.ui.semantics.k) t3;
        return (androidx.compose.ui.semantics.k) t3;
    }

    public final List n() {
        return ((androidx.compose.runtime.collection.d) this.f11561f.f11735b).e();
    }

    public final LayoutNode$UsageByParent o() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        G g3 = this.f11548A.f11635p;
        return (g3 == null || (layoutNode$UsageByParent = g3.f11587i) == null) ? LayoutNode$UsageByParent.NotUsed : layoutNode$UsageByParent;
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void onRelease() {
        androidx.compose.ui.viewinterop.c cVar = this.k;
        if (cVar != null) {
            cVar.onRelease();
        }
        androidx.compose.ui.layout.C c = this.f11549B;
        if (c != null) {
            c.onRelease();
        }
        U u3 = this.f11577z;
        Y y6 = ((r) u3.c).j;
        for (Y y10 = (Y) u3.f11667d; !kotlin.jvm.internal.h.b(y10, y6) && y10 != null; y10 = y10.j) {
            y10.f11683l = true;
            y10.f11694y.invoke();
            if (y10.f11681A != null) {
                y10.g1(null, false);
            }
        }
    }

    public final B p() {
        B b10 = this.f11564i;
        while (b10 != null && b10.f11557a) {
            b10 = b10.f11564i;
        }
        return b10;
    }

    public final int q() {
        return this.f11548A.f11634o.f11608h;
    }

    public final androidx.compose.runtime.collection.d r() {
        boolean z10 = this.f11569p;
        androidx.compose.runtime.collection.d dVar = this.f11568o;
        if (z10) {
            dVar.f();
            dVar.c(dVar.c, s());
            Object[] objArr = dVar.f10719a;
            int i3 = dVar.c;
            A4.f comparator = f11547M;
            kotlin.jvm.internal.h.g(comparator, "comparator");
            Arrays.sort(objArr, 0, i3, comparator);
            this.f11569p = false;
        }
        return dVar;
    }

    public final androidx.compose.runtime.collection.d s() {
        Z();
        if (this.f11560e == 0) {
            return (androidx.compose.runtime.collection.d) this.f11561f.f11735b;
        }
        androidx.compose.runtime.collection.d dVar = this.f11562g;
        kotlin.jvm.internal.h.d(dVar);
        return dVar;
    }

    public final void t(long j, C0784p c0784p, boolean z10, boolean z11) {
        U u3 = this.f11577z;
        ((Y) u3.f11667d).R0(Y.f11679G, ((Y) u3.f11667d).L0(j), c0784p, z10, z11);
    }

    public final String toString() {
        return androidx.compose.ui.platform.F.m(this) + " children: " + ((androidx.compose.runtime.collection.a) l()).f10714a.c + " measurePolicy: " + this.f11570q;
    }

    public final void u(int i3, B b10) {
        if (b10.f11564i != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(b10);
            sb2.append(" because it already has a parent. This tree: ");
            sb2.append(f(0));
            sb2.append(" Other tree: ");
            B b11 = b10.f11564i;
            sb2.append(b11 != null ? b11.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        if (b10.j != null) {
            throw new IllegalStateException(("Cannot insert " + b10 + " because it already has an owner. This tree: " + f(0) + " Other tree: " + b10.f(0)).toString());
        }
        b10.f11564i = this;
        C0780l c0780l = this.f11561f;
        ((androidx.compose.runtime.collection.d) c0780l.f11735b).a(i3, b10);
        ((p051dc.a) c0780l.c).invoke();
        G();
        if (b10.f11557a) {
            this.f11560e++;
        }
        z();
        f0 f0Var = this.j;
        if (f0Var != null) {
            b10.c(f0Var);
        }
        if (b10.f11548A.f11633n > 0) {
            J j = this.f11548A;
            j.b(j.f11633n + 1);
        }
    }

    public final void v() {
        if (this.f11551D) {
            U u3 = this.f11577z;
            Y y6 = (r) u3.c;
            Y y10 = ((Y) u3.f11667d).k;
            this.f11550C = null;
            while (!kotlin.jvm.internal.h.b(y6, y10)) {
                if ((y6 != null ? y6.f11681A : null) != null) {
                    this.f11550C = y6;
                    break;
                }
                y6 = y6 != null ? y6.k : null;
            }
        }
        Y y11 = this.f11550C;
        if (y11 != null && y11.f11681A == null) {
            throw new IllegalStateException("layer was not set");
        }
        if (y11 != null) {
            y11.T0();
            return;
        }
        B bP = p();
        if (bP != null) {
            bP.v();
        }
    }

    public final void w() {
        U u3 = this.f11577z;
        Y y6 = (Y) u3.f11667d;
        r rVar = (r) u3.c;
        while (y6 != rVar) {
            kotlin.jvm.internal.h.e(y6, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0790w c0790w = (C0790w) y6;
            d0 d0Var = c0790w.f11681A;
            if (d0Var != null) {
                d0Var.invalidate();
            }
            y6 = c0790w.j;
        }
        d0 d0Var2 = ((r) u3.c).f11681A;
        if (d0Var2 != null) {
            d0Var2.invalidate();
        }
    }

    public final void x() {
        if (this.f11559d != null) {
            M(this, false, 3);
        } else {
            O(this, false, 3);
        }
    }

    public final void y() {
        this.f11567n = null;
        ((androidx.compose.ui.platform.r) E.B(this)).x();
    }

    public final void z() {
        B b10;
        if (this.f11560e > 0) {
            this.f11563h = true;
        }
        if (!this.f11557a || (b10 = this.f11564i) == null) {
            return;
        }
        b10.z();
    }

    public B(boolean z10, int i3) {
        this.f11557a = z10;
        this.f11558b = i3;
        this.f11561f = new C0780l(new androidx.compose.runtime.collection.d(new B[16]), new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNode$_foldedChildren$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m313invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m313invoke() {
                J j = this.this$0.f11548A;
                j.f11634o.f11620v = true;
                G g3 = j.f11635p;
                if (g3 != null) {
                    g3.f11595s = true;
                }
            }
        });
        this.f11568o = new androidx.compose.runtime.collection.d(new B[16]);
        this.f11569p = true;
        this.f11570q = f11544J;
        this.f11571r = new C0780l(this);
        this.f11572s = E.f11580a;
        this.f11573t = LayoutDirection.Ltr;
        this.f11574u = f11546L;
        InterfaceC0712w.f10990m1.getClass();
        this.f11575v = C0711v.f10987b;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
        this.w = layoutNode$UsageByParent;
        this.x = layoutNode$UsageByParent;
        this.f11577z = new U(this);
        this.f11548A = new J(this);
        this.f11551D = true;
        this.f11552E = androidx.compose.ui.m.f11532a;
    }
}
