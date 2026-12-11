package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I extends androidx.compose.ui.layout.V implements androidx.compose.ui.layout.G, InterfaceC0770b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Function1 f11601A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f11602B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f11603C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p051dc.a f11604D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final /* synthetic */ J f11605E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11606f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11609i;
    public boolean j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f11612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f11615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C f11618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11620v;
    public boolean w;
    public final p051dc.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f11621y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f11622z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11607g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11608h = Integer.MAX_VALUE;
    public LayoutNode$UsageByParent k = LayoutNode$UsageByParent.NotUsed;

    public I(final J j) {
        this.f11605E = j;
        long j2 = T.i.f4791b;
        this.f11611m = j2;
        this.f11614p = true;
        this.f11618t = new C(this, 0);
        this.f11619u = new androidx.compose.runtime.collection.d(new I[16]);
        this.f11620v = true;
        this.x = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m317invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m317invoke() {
                J j3 = this.this$0.f11605E;
                int i3 = 0;
                j3.k = 0;
                androidx.compose.runtime.collection.d dVarS = j3.f11623a.s();
                int i10 = dVarS.c;
                if (i10 > 0) {
                    Object[] objArr = dVarS.f10719a;
                    int i11 = 0;
                    do {
                        I i12 = ((B) objArr[i11]).f11548A.f11634o;
                        i12.f11607g = i12.f11608h;
                        i12.f11608h = Integer.MAX_VALUE;
                        i12.f11617s = false;
                        if (i12.k == LayoutNode$UsageByParent.InLayoutBlock) {
                            i12.k = LayoutNode$UsageByParent.NotUsed;
                        }
                        i11++;
                    } while (i11 < i10);
                }
                this.this$0.J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0770b) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0770b interfaceC0770b) {
                        interfaceC0770b.a().f11700d = false;
                    }
                });
                this.this$0.x().x0().b();
                B b10 = this.this$0.f11605E.f11623a;
                androidx.compose.runtime.collection.d dVarS2 = b10.s();
                int i13 = dVarS2.c;
                if (i13 > 0) {
                    Object[] objArr2 = dVarS2.f10719a;
                    do {
                        B b11 = (B) objArr2[i3];
                        if (b11.f11548A.f11634o.f11607g != b11.q()) {
                            b10.G();
                            b10.v();
                            if (b11.q() == Integer.MAX_VALUE) {
                                b11.f11548A.f11634o.u0();
                            }
                        }
                        i3++;
                    } while (i3 < i13);
                }
                this.this$0.J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0770b) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0770b interfaceC0770b) {
                        interfaceC0770b.a().f11701e = interfaceC0770b.a().f11700d;
                    }
                });
            }
        };
        this.f11602B = j2;
        this.f11604D = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m318invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m318invoke() {
                androidx.compose.ui.layout.U placementScope;
                Y y6 = j.a().k;
                if (y6 == null || (placementScope = y6.f11644h) == null) {
                    placementScope = ((androidx.compose.ui.platform.r) E.B(j.f11623a)).getPlacementScope();
                }
                I i3 = this;
                J j3 = j;
                Function1 function1 = i3.f11601A;
                if (function1 == null) {
                    Y yA = j3.a();
                    long j9 = i3.f11602B;
                    float f10 = i3.f11603C;
                    placementScope.getClass();
                    androidx.compose.ui.layout.U.e(yA, j9, f10);
                    return;
                }
                Y yA2 = j3.a();
                long j10 = i3.f11602B;
                float f11 = i3.f11603C;
                placementScope.getClass();
                androidx.compose.ui.layout.U.l(yA2, j10, f11, function1);
            }
        };
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        x0();
        return this.f11605E.a().A(i3);
    }

    public final void A0(long j, float f10, Function1 function1) {
        J j2 = this.f11605E;
        B b10 = j2.f11623a;
        if (b10.f11556I) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        j2.c = LayoutNode$LayoutState.LayingOut;
        this.f11611m = j;
        this.f11613o = f10;
        this.f11612n = function1;
        this.j = true;
        this.f11622z = false;
        f0 f0VarB = E.B(b10);
        if (j2.f11626e || !this.f11616r) {
            this.f11618t.f11703g = false;
            j2.c(false);
            this.f11601A = function1;
            this.f11602B = j;
            this.f11603C = f10;
            h0 snapshotObserver = ((androidx.compose.ui.platform.r) f0VarB).getSnapshotObserver();
            snapshotObserver.b(b10, snapshotObserver.f11729f, this.f11604D);
            this.f11601A = null;
        } else {
            Y yA = j2.a();
            long j3 = yA.f11486e;
            int i3 = T.i.c;
            yA.Z0(ve.a.k(((int) (j >> 32)) + ((int) (j3 >> 32)), ((int) (j & 4294967295L)) + ((int) (j3 & 4294967295L))), f10, function1);
            y0();
        }
        j2.c = LayoutNode$LayoutState.Idle;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        x0();
        return this.f11605E.a().B(i3);
    }

    public final boolean B0(long j) {
        J j2 = this.f11605E;
        B b10 = j2.f11623a;
        if (b10.f11556I) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        f0 f0VarB = E.B(b10);
        B bP = b10.p();
        boolean z10 = true;
        b10.f11576y = b10.f11576y || (bP != null && bP.f11576y);
        if (!b10.f11548A.f11625d && T.a.c(this.f11485d, j)) {
            ((androidx.compose.ui.platform.r) f0VarB).i(b10, false);
            b10.S();
            return false;
        }
        this.f11618t.f11702f = false;
        J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0770b) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0770b interfaceC0770b) {
                interfaceC0770b.a().c = false;
            }
        });
        this.f11609i = true;
        long j3 = j2.a().c;
        f0(j);
        LayoutNode$LayoutState layoutNode$LayoutState = j2.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Idle;
        if (layoutNode$LayoutState != layoutNode$LayoutState2) {
            throw new IllegalStateException("layout state is not idle before measure starts");
        }
        LayoutNode$LayoutState layoutNode$LayoutState3 = LayoutNode$LayoutState.Measuring;
        j2.c = layoutNode$LayoutState3;
        j2.f11625d = false;
        j2.f11636q = j;
        h0 snapshotObserver = ((androidx.compose.ui.platform.r) E.B(b10)).getSnapshotObserver();
        snapshotObserver.b(b10, snapshotObserver.c, j2.f11637r);
        if (j2.c == layoutNode$LayoutState3) {
            j2.f11626e = true;
            j2.f11627f = true;
            j2.c = layoutNode$LayoutState2;
        }
        if (T.k.a(j2.a().c, j3) && j2.a().f11483a == this.f11483a && j2.a().f11484b == this.f11484b) {
            z10 = false;
        }
        e0(F0.a.a(j2.a().f11483a, j2.a().f11484b));
        return z10;
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        J j2 = this.f11605E;
        B b10 = j2.f11623a;
        LayoutNode$UsageByParent layoutNode$UsageByParent2 = b10.w;
        LayoutNode$UsageByParent layoutNode$UsageByParent3 = LayoutNode$UsageByParent.NotUsed;
        if (layoutNode$UsageByParent2 == layoutNode$UsageByParent3) {
            b10.d();
        }
        if (E.w(j2.f11623a)) {
            G g3 = j2.f11635p;
            kotlin.jvm.internal.h.d(g3);
            g3.f11587i = layoutNode$UsageByParent3;
            g3.C(j);
        }
        B b11 = j2.f11623a;
        B bP = b11.p();
        if (bP != null) {
            J j3 = bP.f11548A;
            if (this.k != layoutNode$UsageByParent3 && !b11.f11576y) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i3 = H.f11599a[j3.c.ordinal()];
            if (i3 == 1) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j3.c);
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            }
            this.k = layoutNode$UsageByParent;
        } else {
            this.k = layoutNode$UsageByParent3;
        }
        B0(j);
        return this;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void J(Function1 function1) {
        androidx.compose.runtime.collection.d dVarS = this.f11605E.f11623a.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                function1.invoke(((B) objArr[i10]).f11548A.f11634o);
                i10++;
            } while (i10 < i3);
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void N() {
        B.O(this.f11605E.f11623a, false, 3);
    }

    @Override // androidx.compose.ui.layout.V
    public final int P(AbstractC0744a abstractC0744a) {
        J j = this.f11605E;
        B b10 = j.f11623a;
        B bP = b10.p();
        LayoutNode$LayoutState layoutNode$LayoutState = bP != null ? bP.f11548A.c : null;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Measuring;
        C c = this.f11618t;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            c.c = true;
        } else {
            B bP2 = b10.p();
            if ((bP2 != null ? bP2.f11548A.c : null) == LayoutNode$LayoutState.LayingOut) {
                c.f11700d = true;
            }
        }
        this.f11610l = true;
        int iP = j.a().P(abstractC0744a);
        this.f11610l = false;
        return iP;
    }

    @Override // androidx.compose.ui.layout.V
    public final int T() {
        return this.f11605E.a().T();
    }

    @Override // androidx.compose.ui.layout.V
    public final int W() {
        return this.f11605E.a().W();
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final AbstractC0769a a() {
        return this.f11618t;
    }

    @Override // androidx.compose.ui.layout.V
    public final void a0(long j, float f10, Function1 function1) {
        androidx.compose.ui.layout.U placementScope;
        J j2 = this.f11605E;
        B b10 = j2.f11623a;
        this.f11617s = true;
        if (!T.i.b(j, this.f11611m)) {
            if (j2.f11632m || j2.f11631l) {
                j2.f11626e = true;
            }
            w0();
        }
        if (E.w(b10)) {
            Y y6 = j2.a().k;
            if (y6 == null || (placementScope = y6.f11644h) == null) {
                placementScope = ((androidx.compose.ui.platform.r) E.B(b10)).getPlacementScope();
            }
            G g3 = j2.f11635p;
            kotlin.jvm.internal.h.d(g3);
            B bP = b10.p();
            if (bP != null) {
                bP.f11548A.j = 0;
            }
            g3.f11586h = Integer.MAX_VALUE;
            androidx.compose.ui.layout.U.d(placementScope, g3, (int) (j >> 32), (int) (4294967295L & j));
        }
        G g10 = j2.f11635p;
        if (g10 != null && !g10.k) {
            throw new IllegalArgumentException("Error: Placement happened before lookahead.");
        }
        A0(j, f10, function1);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        x0();
        return this.f11605E.a().d(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final InterfaceC0770b i() {
        J j;
        B bP = this.f11605E.f11623a.p();
        if (bP == null || (j = bP.f11548A) == null) {
            return null;
        }
        return j.f11634o;
    }

    public final List o0() {
        B b10 = this.f11605E.f11623a;
        b10.Z();
        boolean z10 = this.f11620v;
        androidx.compose.runtime.collection.d dVar = this.f11619u;
        if (!z10) {
            return dVar.e();
        }
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (dVar.c <= i10) {
                    dVar.b(b11.f11548A.f11634o);
                } else {
                    dVar.o(i10, b11.f11548A.f11634o);
                }
                i10++;
            } while (i10 < i3);
        }
        dVar.n(((androidx.compose.runtime.collection.a) b10.l()).f10714a.c, dVar.c);
        this.f11620v = false;
        return dVar.e();
    }

    public final void p0() {
        boolean z10 = this.f11616r;
        this.f11616r = true;
        B b10 = this.f11605E.f11623a;
        if (!z10) {
            J j = b10.f11548A;
            if (j.f11625d) {
                B.O(b10, true, 2);
            } else if (j.f11628g) {
                B.M(b10, true, 2);
            }
        }
        U u3 = b10.f11577z;
        Y y6 = ((r) u3.c).j;
        for (Y y10 = (Y) u3.f11667d; !kotlin.jvm.internal.h.b(y10, y6) && y10 != null; y10 = y10.j) {
            if (y10.f11695z) {
                y10.T0();
            }
        }
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (b11.q() != Integer.MAX_VALUE) {
                    b11.f11548A.f11634o.p0();
                    B.P(b11);
                }
                i10++;
            } while (i10 < i3);
        }
    }

    @Override // androidx.compose.ui.layout.V, androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        return this.f11615q;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void r() {
        androidx.compose.runtime.collection.d dVarS;
        int i3;
        boolean zB0;
        this.w = true;
        C c = this.f11618t;
        c.i();
        J j = this.f11605E;
        B b10 = j.f11623a;
        if (j.f11626e && (i3 = (dVarS = b10.s()).c) > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                J j2 = b11.f11548A;
                if (j2.f11625d) {
                    I i11 = j2.f11634o;
                    if (i11.k == LayoutNode$UsageByParent.InMeasureBlock) {
                        T.a aVar = i11.f11609i ? new T.a(i11.f11485d) : null;
                        if (aVar != null) {
                            if (b11.w == LayoutNode$UsageByParent.NotUsed) {
                                b11.d();
                            }
                            zB0 = b11.f11548A.f11634o.B0(aVar.f4778a);
                        } else {
                            zB0 = false;
                        }
                        if (zB0) {
                            B.O(b10, false, 3);
                        }
                    }
                }
                i10++;
            } while (i10 < i3);
        }
        if (j.f11627f || (!this.f11610l && !x().f11643g && j.f11626e)) {
            j.f11626e = false;
            LayoutNode$LayoutState layoutNode$LayoutState = j.c;
            j.c = LayoutNode$LayoutState.LayingOut;
            j.d(false);
            h0 snapshotObserver = ((androidx.compose.ui.platform.r) E.B(b10)).getSnapshotObserver();
            snapshotObserver.b(b10, snapshotObserver.f11728e, this.x);
            j.c = layoutNode$LayoutState;
            if (x().f11643g && j.f11631l) {
                requestLayout();
            }
            j.f11627f = false;
        }
        if (c.f11700d) {
            c.f11701e = true;
        }
        if (c.f11699b && c.f()) {
            c.h();
        }
        this.w = false;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void requestLayout() {
        B b10 = this.f11605E.f11623a;
        C0792y c0792y = B.f11544J;
        b10.N(false);
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final boolean s() {
        return this.f11616r;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        x0();
        return this.f11605E.a().t(i3);
    }

    public final void u0() {
        if (this.f11616r) {
            int i3 = 0;
            this.f11616r = false;
            androidx.compose.runtime.collection.d dVarS = this.f11605E.f11623a.s();
            int i10 = dVarS.c;
            if (i10 > 0) {
                Object[] objArr = dVarS.f10719a;
                do {
                    ((B) objArr[i3]).f11548A.f11634o.u0();
                    i3++;
                } while (i3 < i10);
            }
        }
    }

    public final void w0() {
        androidx.compose.runtime.collection.d dVarS;
        int i3;
        J j = this.f11605E;
        if (j.f11633n <= 0 || (i3 = (dVarS = j.f11623a.s()).c) <= 0) {
            return;
        }
        Object[] objArr = dVarS.f10719a;
        int i10 = 0;
        do {
            B b10 = (B) objArr[i10];
            J j2 = b10.f11548A;
            if ((j2.f11631l || j2.f11632m) && !j2.f11626e) {
                b10.N(false);
            }
            j2.f11634o.w0();
            i10++;
        } while (i10 < i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final r x() {
        return (r) this.f11605E.f11623a.f11577z.c;
    }

    public final void x0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        B b10 = this.f11605E.f11623a;
        B.O(b10, false, 3);
        B bP = b10.p();
        if (bP == null || b10.w != LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        int i3 = H.f11599a[bP.f11548A.c.ordinal()];
        if (i3 != 1) {
            layoutNode$UsageByParent = i3 != 2 ? bP.w : LayoutNode$UsageByParent.InLayoutBlock;
        } else {
            layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
        }
        b10.w = layoutNode$UsageByParent;
    }

    public final void y0() {
        this.f11622z = true;
        B b10 = this.f11605E.f11623a;
        B bP = b10.p();
        float f10 = x().f11692u;
        U u3 = b10.f11577z;
        Y y6 = (Y) u3.f11667d;
        r rVar = (r) u3.c;
        while (y6 != rVar) {
            kotlin.jvm.internal.h.e(y6, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0790w c0790w = (C0790w) y6;
            f10 += c0790w.f11692u;
            y6 = c0790w.j;
        }
        if (f10 != this.f11621y) {
            this.f11621y = f10;
            if (bP != null) {
                bP.G();
            }
            if (bP != null) {
                bP.v();
            }
        }
        if (!this.f11616r) {
            if (bP != null) {
                bP.v();
            }
            p0();
            if (this.f11606f && bP != null) {
                bP.N(false);
            }
        }
        if (bP == null) {
            this.f11608h = 0;
        } else if (!this.f11606f) {
            J j = bP.f11548A;
            if (j.c == LayoutNode$LayoutState.LayingOut) {
                if (this.f11608h != Integer.MAX_VALUE) {
                    throw new IllegalStateException("Place was called on a node which was placed already");
                }
                int i3 = j.k;
                this.f11608h = i3;
                j.k = i3 + 1;
            }
        }
        r();
    }
}
