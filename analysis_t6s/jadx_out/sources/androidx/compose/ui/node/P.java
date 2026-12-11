package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f11652a;
    public boolean c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T.a f11658h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0780l f11653b = new C0780l(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0780l f11654d = new C0780l(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11655e = new androidx.compose.runtime.collection.d(new e0[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11656f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11657g = new androidx.compose.runtime.collection.d(new N[16]);

    public P(B b10) {
        this.f11652a = b10;
    }

    public static boolean g(B b10) {
        I i3 = b10.f11548A.f11634o;
        return i3.k == LayoutNode$UsageByParent.InMeasureBlock || i3.f11618t.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v6 */
    public final void a() {
        androidx.compose.ui.o oVar;
        androidx.compose.runtime.collection.d dVar = this.f11655e;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                U u3 = ((B) ((e0) objArr[i10])).f11577z;
                r rVar = (r) u3.c;
                boolean zR = E.r(128);
                if (zR) {
                    oVar = rVar.f11745I;
                } else {
                    oVar = rVar.f11745I.f11760e;
                    if (oVar != null) {
                    }
                    i10++;
                }
                Function1 function1 = Y.f11674B;
                for (androidx.compose.ui.o oVarQ0 = rVar.Q0(zR); oVarQ0 != null && (oVarQ0.f11759d & 128) != 0; oVarQ0 = oVarQ0.f11761f) {
                    if ((oVarQ0.c & 128) != 0) {
                        ?? E6 = oVarQ0;
                        ?? dVar2 = 0;
                        while (E6 != 0) {
                            if (E6 instanceof InterfaceC0787t) {
                                ((InterfaceC0787t) E6).q((r) u3.c);
                            } else if ((E6.c & 128) != 0 && (E6 instanceof AbstractC0779k)) {
                                androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                                int i11 = 0;
                                E6 = E6;
                                dVar2 = dVar2;
                                while (oVar2 != null) {
                                    if ((oVar2.c & 128) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            dVar2 = dVar2;
                                            E6 = oVar2;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (E6 != 0) {
                                                dVar2.b(E6);
                                                E6 = 0;
                                            }
                                            dVar2.b(oVar2);
                                        }
                                    }
                                    oVar2 = oVar2.f11761f;
                                    E6 = E6;
                                    dVar2 = dVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            E6 = E.e(dVar2);
                        }
                    }
                    if (oVarQ0 == oVar) {
                        break;
                    }
                }
                i10++;
            } while (i10 < i3);
        }
        dVar.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z10) {
        Object[] objArr;
        C0780l c0780l = this.f11654d;
        if (z10) {
            androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) c0780l.f11735b;
            dVar.f();
            B b10 = this.f11652a;
            dVar.b(b10);
            b10.f11555H = true;
        }
        androidx.compose.runtime.collection.d dVar2 = (androidx.compose.runtime.collection.d) c0780l.f11735b;
        Arrays.sort(dVar2.f10719a, 0, dVar2.c, c0.f11711b);
        int i3 = dVar2.c;
        B[] bArr = (B[]) c0780l.c;
        if (bArr == null || bArr.length < i3) {
            objArr = bArr;
            objArr = new B[Math.max(16, i3)];
        }
        objArr = bArr;
        c0780l.c = null;
        for (int i10 = 0; i10 < i3; i10++) {
            objArr[i10] = dVar2.f10719a[i10];
        }
        dVar2.f();
        for (int i11 = i3 - 1; -1 < i11; i11--) {
            B b11 = objArr[i11];
            kotlin.jvm.internal.h.d(b11);
            if (b11.f11555H) {
                C0780l.c(b11);
            }
        }
        c0780l.c = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final boolean c(B b10, T.a aVar) {
        boolean zY0;
        B b11 = b10.f11559d;
        J j = b10.f11548A;
        if (b11 == null) {
            return false;
        }
        if (aVar == null) {
            G g3 = j.f11635p;
            T.a aVar2 = g3 != null ? g3.f11589m : null;
            if (aVar2 == null || b11 == null) {
                zY0 = false;
            } else {
                kotlin.jvm.internal.h.d(g3);
                zY0 = g3.y0(aVar2.f4778a);
            }
        } else if (b11 != null) {
            G g10 = j.f11635p;
            kotlin.jvm.internal.h.d(g10);
            zY0 = g10.y0(aVar.f4778a);
        } else {
            zY0 = false;
        }
        B bP = b10.p();
        if (zY0 && bP != null) {
            if (bP.f11559d == null) {
                q(bP, false);
                return zY0;
            }
            if (b10.o() == LayoutNode$UsageByParent.InMeasureBlock) {
                o(bP, false);
                return zY0;
            }
            if (b10.o() == LayoutNode$UsageByParent.InLayoutBlock) {
                n(bP, false);
            }
        }
        return zY0;
    }

    public final boolean d(B b10, T.a aVar) {
        boolean zH;
        if (aVar != null) {
            if (b10.w == LayoutNode$UsageByParent.NotUsed) {
                b10.d();
            }
            zH = b10.f11548A.f11634o.B0(aVar.f4778a);
        } else {
            zH = B.H(b10);
        }
        B bP = b10.p();
        if (zH && bP != null) {
            LayoutNode$UsageByParent layoutNode$UsageByParent = b10.f11548A.f11634o.k;
            if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InMeasureBlock) {
                q(bP, false);
                return zH;
            }
            if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InLayoutBlock) {
                p(bP, false);
            }
        }
        return zH;
    }

    public final void e(B b10, boolean z10) {
        C0780l c0780l = this.f11653b;
        if (((TreeSet) ((C0780l) (z10 ? c0780l.f11735b : c0780l.c)).c).isEmpty()) {
            return;
        }
        if (!this.c) {
            throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        J j = b10.f11548A;
        if (z10 ? j.f11628g : j.f11625d) {
            throw new IllegalArgumentException("node not yet measured");
        }
        f(b10, z10);
    }

    public final void f(B b10, boolean z10) {
        G g3;
        C c;
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        C0780l c0780l = this.f11653b;
        boolean z11 = true;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if ((!z10 && g(b11)) || (z10 && (b11.o() == LayoutNode$UsageByParent.InMeasureBlock || ((g3 = b11.f11548A.f11635p) != null && (c = g3.f11593q) != null && c.f())))) {
                    boolean zW = E.w(b11);
                    J j = b11.f11548A;
                    if (zW && !z10) {
                        if (j.f11628g && ((TreeSet) ((C0780l) c0780l.f11735b).c).contains(b11)) {
                            k(b11, true, false);
                        } else {
                            e(b11, true);
                        }
                    }
                    if (z10 ? j.f11628g : j.f11625d) {
                        boolean zContains = ((TreeSet) ((C0780l) c0780l.f11735b).c).contains(b11);
                        if (!z10) {
                            zContains = zContains || ((TreeSet) ((C0780l) c0780l.c).c).contains(b11);
                        }
                        if (zContains) {
                            k(b11, z10, false);
                        }
                    }
                    if (!(z10 ? j.f11628g : j.f11625d)) {
                        f(b11, z10);
                    }
                }
                i10++;
            } while (i10 < i3);
        }
        J j2 = b10.f11548A;
        if (z10 ? j2.f11628g : j2.f11625d) {
            boolean zContains2 = ((TreeSet) ((C0780l) c0780l.f11735b).c).contains(b10);
            if (z10) {
                z11 = zContains2;
            } else if (!zContains2 && !((TreeSet) ((C0780l) c0780l.c).c).contains(b10)) {
                z11 = false;
            }
            if (z11) {
                k(b10, z10, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(p051dc.a aVar) {
        boolean z10;
        B b10;
        C0780l c0780l = this.f11653b;
        B b11 = this.f11652a;
        if (!b11.A()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!b11.B()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        boolean z11 = false;
        if (this.f11658h != null) {
            this.c = true;
            try {
                if (c0780l.d()) {
                    z10 = false;
                    while (true) {
                        boolean zD = c0780l.d();
                        C0780l c0780l2 = (C0780l) c0780l.f11735b;
                        if (!zD) {
                            break;
                        }
                        boolean zIsEmpty = ((TreeSet) c0780l2.c).isEmpty();
                        boolean z12 = !zIsEmpty;
                        if (zIsEmpty) {
                            C0780l c0780l3 = (C0780l) c0780l.c;
                            B b12 = (B) ((TreeSet) c0780l3.c).first();
                            c0780l3.f(b12);
                            b10 = b12;
                        } else {
                            b10 = (B) ((TreeSet) c0780l2.c).first();
                            c0780l2.f(b10);
                        }
                        boolean zK = k(b10, z12, true);
                        if (b10 == b11 && zK) {
                            z10 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    z10 = false;
                }
                this.c = false;
                z11 = z10;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
        a();
        return z11;
    }

    public final void i(B b10, long j) {
        boolean z10 = b10.f11556I;
        J j2 = b10.f11548A;
        if (z10) {
            return;
        }
        B b11 = this.f11652a;
        if (b10.equals(b11)) {
            throw new IllegalArgumentException("measureAndLayout called on root");
        }
        if (!b11.A()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!b11.B()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if (this.f11658h != null) {
            this.c = true;
            try {
                C0780l c0780l = this.f11653b;
                ((C0780l) c0780l.f11735b).f(b10);
                ((C0780l) c0780l.c).f(b10);
                boolean zC = c(b10, new T.a(j));
                if (b10.w == LayoutNode$UsageByParent.NotUsed) {
                    b10.d();
                }
                boolean zB0 = j2.f11634o.B0(j);
                B bP = b10.p();
                if (zB0 && bP != null) {
                    LayoutNode$UsageByParent layoutNode$UsageByParent = j2.f11634o.k;
                    if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InMeasureBlock) {
                        q(bP, false);
                    } else if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InLayoutBlock) {
                        p(bP, false);
                    }
                }
                if (zC || j2.f11629h) {
                    if (kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE)) {
                        b10.D();
                    }
                }
                if (j2.f11626e && b10.B()) {
                    b10.K();
                    ((androidx.compose.runtime.collection.d) this.f11654d.f11735b).b(b10);
                    b10.f11555H = true;
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
        a();
    }

    public final void j() {
        C0780l c0780l = this.f11653b;
        if (c0780l.d()) {
            B b10 = this.f11652a;
            if (!b10.A()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!b10.B()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.c) {
                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (this.f11658h != null) {
                this.c = true;
                try {
                    if (!((TreeSet) ((C0780l) c0780l.f11735b).c).isEmpty()) {
                        if (b10.f11559d != null) {
                            m(b10, true);
                        } else {
                            l(b10);
                        }
                    }
                    m(b10, false);
                } finally {
                    this.c = false;
                }
            }
        }
    }

    public final boolean k(B b10, boolean z10, boolean z11) {
        T.a aVar;
        boolean zC;
        boolean zD;
        androidx.compose.ui.layout.U placementScope;
        r rVar;
        B bP;
        G g3;
        C c;
        G g10;
        C c10;
        boolean z12 = b10.f11556I;
        J j = b10.f11548A;
        int i3 = 0;
        if (z12 || (!b10.B() && !j.f11634o.f11617s && ((!j.f11625d || !g(b10)) && !kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE) && ((!j.f11628g || (b10.o() != LayoutNode$UsageByParent.InMeasureBlock && ((g10 = j.f11635p) == null || (c10 = g10.f11593q) == null || !c10.f()))) && !j.f11634o.f11618t.f() && ((g3 = j.f11635p) == null || (c = g3.f11593q) == null || !c.f()))))) {
            return false;
        }
        boolean z13 = j.f11628g;
        B b11 = this.f11652a;
        if (z13 || j.f11625d) {
            if (b10 == b11) {
                aVar = this.f11658h;
                kotlin.jvm.internal.h.d(aVar);
            } else {
                aVar = null;
            }
            zC = (j.f11628g && z10) ? c(b10, aVar) : false;
            zD = d(b10, aVar);
        } else {
            zD = false;
            zC = false;
        }
        if (z11) {
            if ((zC || j.f11629h) && kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE) && z10) {
                b10.D();
            }
            if (j.f11626e && (b10 == b11 || ((bP = b10.p()) != null && bP.B() && j.f11634o.f11617s))) {
                if (b10 == b11) {
                    if (b10.w == LayoutNode$UsageByParent.NotUsed) {
                        b10.e();
                    }
                    B bP2 = b10.p();
                    if (bP2 == null || (rVar = (r) bP2.f11577z.c) == null || (placementScope = rVar.f11644h) == null) {
                        placementScope = ((androidx.compose.ui.platform.r) E.B(b10)).getPlacementScope();
                    }
                    androidx.compose.ui.layout.U.g(placementScope, j.f11634o, 0, 0);
                } else {
                    b10.K();
                }
                ((androidx.compose.runtime.collection.d) this.f11654d.f11735b).b(b10);
                b10.f11555H = true;
            }
        }
        androidx.compose.runtime.collection.d dVar = this.f11657g;
        if (dVar.k()) {
            int i10 = dVar.c;
            if (i10 > 0) {
                Object[] objArr = dVar.f10719a;
                do {
                    N n6 = (N) objArr[i3];
                    B b12 = n6.f11649a;
                    boolean z14 = n6.c;
                    if (b12.A()) {
                        if (n6.f11650b) {
                            o(b12, z14);
                        } else {
                            q(b12, z14);
                        }
                    }
                    i3++;
                } while (i3 < i10);
            }
            dVar.f();
        }
        return zD;
    }

    public final void l(B b10) {
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (g(b11)) {
                    if (E.w(b11)) {
                        m(b11, true);
                    } else {
                        l(b11);
                    }
                }
                i10++;
            } while (i10 < i3);
        }
    }

    public final void m(B b10, boolean z10) {
        T.a aVar;
        if (b10 == this.f11652a) {
            aVar = this.f11658h;
            kotlin.jvm.internal.h.d(aVar);
        } else {
            aVar = null;
        }
        if (z10) {
            c(b10, aVar);
        } else {
            d(b10, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[RETURN] */
    public final boolean n(B b10, boolean z10) {
        boolean zB;
        C0780l c0780l;
        J j = b10.f11548A;
        int i3 = O.f11651a[j.c.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                if ((j.f11628g && !j.f11629h) || z10) {
                    j.f11629h = true;
                    j.f11630i = true;
                    j.f11626e = true;
                    j.f11627f = true;
                    if (!b10.f11556I) {
                        B bP = b10.p();
                        zB = kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE);
                        c0780l = this.f11653b;
                        if (!zB && ((bP == null || !bP.f11548A.f11628g) && (bP == null || !bP.f11548A.f11629h))) {
                            c0780l.b(b10, true);
                        } else if (b10.B() && ((bP == null || !bP.f11548A.f11626e) && (bP == null || !bP.f11548A.f11625d))) {
                            c0780l.b(b10, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            } else if (i3 != 3) {
                if (i3 != 4 && i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (j.f11628g) {
                    j.f11629h = true;
                    j.f11630i = true;
                    j.f11626e = true;
                    j.f11627f = true;
                    if (!b10.f11556I) {
                        B bP2 = b10.p();
                        zB = kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE);
                        c0780l = this.f11653b;
                        if (!zB) {
                            if (b10.B()) {
                                c0780l.b(b10, false);
                            }
                        } else if (b10.B()) {
                            c0780l.b(b10, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                } else {
                    j.f11629h = true;
                    j.f11630i = true;
                    j.f11626e = true;
                    j.f11627f = true;
                    if (!b10.f11556I) {
                        B bP3 = b10.p();
                        zB = kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE);
                        c0780l = this.f11653b;
                        if (!zB) {
                            if (b10.B()) {
                                c0780l.b(b10, false);
                            }
                        } else if (b10.B()) {
                            c0780l.b(b10, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean o(B b10, boolean z10) {
        B bP;
        B bP2;
        G g3;
        C c;
        B b11 = b10.f11559d;
        J j = b10.f11548A;
        if (b11 == null) {
            throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i3 = O.f11651a[j.c.ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3 || i3 == 4) {
                this.f11657g.b(new N(b10, true, z10));
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!j.f11628g || z10) {
                    j.f11628g = true;
                    j.f11625d = true;
                    if (!b10.f11556I) {
                        boolean zB = kotlin.jvm.internal.h.b(b10.C(), Boolean.TRUE);
                        C0780l c0780l = this.f11653b;
                        if ((zB || (j.f11628g && (b10.o() == LayoutNode$UsageByParent.InMeasureBlock || !((g3 = j.f11635p) == null || (c = g3.f11593q) == null || !c.f())))) && ((bP = b10.p()) == null || !bP.f11548A.f11628g)) {
                            c0780l.b(b10, true);
                        } else if ((b10.B() || (j.f11625d && g(b10))) && ((bP2 = b10.p()) == null || !bP2.f11548A.f11625d)) {
                            c0780l.b(b10, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean p(B b10, boolean z10) {
        B bP;
        J j = b10.f11548A;
        int i3 = O.f11651a[j.c.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            if (z10 || b10.B() != j.f11634o.f11617s || (!j.f11625d && !j.f11626e)) {
                j.f11626e = true;
                j.f11627f = true;
                if (!b10.f11556I) {
                    if (j.f11634o.f11617s && (((bP = b10.p()) == null || !bP.f11548A.f11626e) && (bP == null || !bP.f11548A.f11625d))) {
                        this.f11653b.b(b10, false);
                    }
                    if (!this.c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean q(B b10, boolean z10) {
        B bP;
        J j = b10.f11548A;
        J j2 = b10.f11548A;
        int i3 = O.f11651a[j.c.ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                this.f11657g.b(new N(b10, false, z10));
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!j2.f11625d || z10) {
                    j2.f11625d = true;
                    if (!b10.f11556I) {
                        if ((b10.B() || (j2.f11625d && g(b10))) && ((bP = b10.p()) == null || !bP.f11548A.f11625d)) {
                            this.f11653b.b(b10, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void r(long j) {
        T.a aVar = this.f11658h;
        if (aVar == null ? false : T.a.c(aVar.f4778a, j)) {
            return;
        }
        if (this.c) {
            throw new IllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.f11658h = new T.a(j);
        B b10 = this.f11652a;
        B b11 = b10.f11559d;
        J j2 = b10.f11548A;
        if (b11 != null) {
            j2.f11628g = true;
        }
        j2.f11625d = true;
        this.f11653b.b(b10, b11 != null);
    }
}
