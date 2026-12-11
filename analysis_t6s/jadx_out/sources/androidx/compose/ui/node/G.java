package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends androidx.compose.ui.layout.V implements androidx.compose.ui.layout.G, InterfaceC0770b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11584f;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public T.a f11589m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f11591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11592p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11596t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f11598v;
    public boolean w;
    public final /* synthetic */ J x;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11585g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11586h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutNode$UsageByParent f11587i = LayoutNode$UsageByParent.NotUsed;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11590n = T.i.f4791b;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C f11593q = new C(this, 1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11594r = new androidx.compose.runtime.collection.d(new G[16]);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11595s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11597u = true;

    public G(J j) {
        this.x = j;
        this.f11598v = j.f11634o.f11615q;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        w0();
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.A(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        w0();
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.B(i3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        J j2 = this.x;
        B bP = j2.f11623a.p();
        if ((bP != null ? bP.f11548A.c : null) == LayoutNode$LayoutState.LookaheadMeasuring) {
            j2.f11624b = false;
        } else {
            B bP2 = j2.f11623a.p();
            if ((bP2 != null ? bP2.f11548A.c : null) == LayoutNode$LayoutState.LookaheadLayingOut) {
                j2.f11624b = false;
            }
        }
        B b10 = j2.f11623a;
        B bP3 = b10.p();
        if (bP3 != null) {
            J j3 = bP3.f11548A;
            if (this.f11587i != LayoutNode$UsageByParent.NotUsed && !b10.f11576y) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i3 = F.f11581a[j3.c.ordinal()];
            if (i3 == 1 || i3 == 2) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else {
                if (i3 != 3 && i3 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j3.c);
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            }
            this.f11587i = layoutNode$UsageByParent;
        } else {
            this.f11587i = LayoutNode$UsageByParent.NotUsed;
        }
        B b11 = j2.f11623a;
        if (b11.w == LayoutNode$UsageByParent.NotUsed) {
            b11.d();
        }
        y0(j);
        return this;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void J(Function1 function1) {
        androidx.compose.runtime.collection.d dVarS = this.x.f11623a.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                G g3 = ((B) objArr[i10]).f11548A.f11635p;
                kotlin.jvm.internal.h.d(g3);
                function1.invoke(g3);
                i10++;
            } while (i10 < i3);
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void N() {
        B.M(this.x.f11623a, false, 3);
    }

    @Override // androidx.compose.ui.layout.V
    public final int P(AbstractC0744a abstractC0744a) {
        J j = this.x;
        B bP = j.f11623a.p();
        LayoutNode$LayoutState layoutNode$LayoutState = bP != null ? bP.f11548A.c : null;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.LookaheadMeasuring;
        C c = this.f11593q;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            c.c = true;
        } else {
            B bP2 = j.f11623a.p();
            if ((bP2 != null ? bP2.f11548A.c : null) == LayoutNode$LayoutState.LookaheadLayingOut) {
                c.f11700d = true;
            }
        }
        this.j = true;
        M mM0 = j.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        int iP = mM0.P(abstractC0744a);
        this.j = false;
        return iP;
    }

    @Override // androidx.compose.ui.layout.V
    public final int T() {
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.T();
    }

    @Override // androidx.compose.ui.layout.V
    public final int W() {
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.W();
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final AbstractC0769a a() {
        return this.f11593q;
    }

    @Override // androidx.compose.ui.layout.V
    public final void a0(final long j, float f10, Function1 function1) {
        final J j2 = this.x;
        B b10 = j2.f11623a;
        B b11 = j2.f11623a;
        if (b10.f11556I) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        j2.c = LayoutNode$LayoutState.LookaheadLayingOut;
        this.k = true;
        this.w = false;
        if (!T.i.b(j, this.f11590n)) {
            if (j2.f11632m || j2.f11631l) {
                j2.f11629h = true;
            }
            u0();
        }
        final f0 f0VarB = E.B(b11);
        if (j2.f11629h || !this.f11592p) {
            j2.c(false);
            this.f11593q.f11703g = false;
            h0 snapshotObserver = ((androidx.compose.ui.platform.r) f0VarB).getSnapshotObserver();
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeAt$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m316invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m316invoke() {
                    M mM0;
                    androidx.compose.ui.layout.U placementScope = null;
                    if (E.w(j2.f11623a)) {
                        Y y6 = j2.a().k;
                        if (y6 != null) {
                            placementScope = y6.f11644h;
                        }
                    } else {
                        Y y10 = j2.a().k;
                        if (y10 != null && (mM0 = y10.M0()) != null) {
                            placementScope = mM0.f11644h;
                        }
                    }
                    if (placementScope == null) {
                        placementScope = ((androidx.compose.ui.platform.r) f0VarB).getPlacementScope();
                    }
                    J j3 = j2;
                    long j9 = j;
                    M mM1 = j3.a().M0();
                    kotlin.jvm.internal.h.d(mM1);
                    androidx.compose.ui.layout.U.f(placementScope, mM1, j9);
                }
            };
            snapshotObserver.getClass();
            if (b11.f11559d != null) {
                snapshotObserver.b(b11, snapshotObserver.f11730g, aVar);
            } else {
                snapshotObserver.b(b11, snapshotObserver.f11729f, aVar);
            }
        } else {
            M mM0 = j2.a().M0();
            kotlin.jvm.internal.h.d(mM0);
            long j3 = mM0.f11486e;
            long jK = ve.a.k(((int) (j >> 32)) + ((int) (j3 >> 32)), ((int) (j & 4294967295L)) + ((int) (j3 & 4294967295L)));
            Y y6 = mM0.f11645i;
            if (!T.i.b(mM0.j, jK)) {
                mM0.j = jK;
                G g3 = y6.f11682i.f11548A.f11635p;
                if (g3 != null) {
                    g3.u0();
                }
                L.A0(y6);
            }
            x0();
        }
        this.f11590n = j;
        this.f11591o = function1;
        j2.c = LayoutNode$LayoutState.Idle;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        w0();
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.d(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final InterfaceC0770b i() {
        J j;
        B bP = this.x.f11623a.p();
        if (bP == null || (j = bP.f11548A) == null) {
            return null;
        }
        return j.f11635p;
    }

    public final void o0() {
        boolean z10 = this.f11592p;
        this.f11592p = true;
        J j = this.x;
        if (!z10 && j.f11628g) {
            B.M(j.f11623a, true, 2);
        }
        androidx.compose.runtime.collection.d dVarS = j.f11623a.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b10 = (B) objArr[i10];
                if (b10.q() != Integer.MAX_VALUE) {
                    G g3 = b10.f11548A.f11635p;
                    kotlin.jvm.internal.h.d(g3);
                    g3.o0();
                    B.P(b10);
                }
                i10++;
            } while (i10 < i3);
        }
    }

    public final void p0() {
        if (this.f11592p) {
            int i3 = 0;
            this.f11592p = false;
            androidx.compose.runtime.collection.d dVarS = this.x.f11623a.s();
            int i10 = dVarS.c;
            if (i10 > 0) {
                Object[] objArr = dVarS.f10719a;
                do {
                    G g3 = ((B) objArr[i3]).f11548A.f11635p;
                    kotlin.jvm.internal.h.d(g3);
                    g3.p0();
                    i3++;
                } while (i3 < i10);
            }
        }
    }

    @Override // androidx.compose.ui.layout.V, androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        return this.f11598v;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void r() {
        androidx.compose.runtime.collection.d dVarS;
        int i3;
        this.f11596t = true;
        C c = this.f11593q;
        c.i();
        final J j = this.x;
        boolean z10 = j.f11629h;
        B b10 = j.f11623a;
        if (z10 && (i3 = (dVarS = b10.s()).c) > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                J j2 = b11.f11548A;
                if (j2.f11628g && b11.o() == LayoutNode$UsageByParent.InMeasureBlock) {
                    G g3 = j2.f11635p;
                    kotlin.jvm.internal.h.d(g3);
                    G g10 = j2.f11635p;
                    T.a aVar = g10 != null ? g10.f11589m : null;
                    kotlin.jvm.internal.h.d(aVar);
                    if (g3.y0(aVar.f4778a)) {
                        B.M(b10, false, 3);
                    }
                }
                i10++;
            } while (i10 < i3);
        }
        final C0785q c0785q = x().f11746J;
        kotlin.jvm.internal.h.d(c0785q);
        if (j.f11630i || (!this.j && !c0785q.f11643g && j.f11629h)) {
            j.f11629h = false;
            LayoutNode$LayoutState layoutNode$LayoutState = j.c;
            j.c = LayoutNode$LayoutState.LookaheadLayingOut;
            f0 f0VarB = E.B(b10);
            j.d(false);
            h0 snapshotObserver = ((androidx.compose.ui.platform.r) f0VarB).getSnapshotObserver();
            p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m315invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m315invoke() {
                    J j3 = this.this$0.x;
                    int i11 = 0;
                    j3.j = 0;
                    androidx.compose.runtime.collection.d dVarS2 = j3.f11623a.s();
                    int i12 = dVarS2.c;
                    if (i12 > 0) {
                        Object[] objArr2 = dVarS2.f10719a;
                        int i13 = 0;
                        do {
                            G g11 = ((B) objArr2[i13]).f11548A.f11635p;
                            kotlin.jvm.internal.h.d(g11);
                            g11.f11585g = g11.f11586h;
                            g11.f11586h = Integer.MAX_VALUE;
                            if (g11.f11587i == LayoutNode$UsageByParent.InLayoutBlock) {
                                g11.f11587i = LayoutNode$UsageByParent.NotUsed;
                            }
                            i13++;
                        } while (i13 < i12);
                    }
                    this.this$0.J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((InterfaceC0770b) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0770b interfaceC0770b) {
                            interfaceC0770b.a().f11700d = false;
                        }
                    });
                    C0785q c0785q2 = this.this$0.x().f11746J;
                    if (c0785q2 != null) {
                        boolean z11 = c0785q2.f11643g;
                        androidx.compose.runtime.collection.a aVar3 = (androidx.compose.runtime.collection.a) j.f11623a.l();
                        int i14 = aVar3.f10714a.c;
                        for (int i15 = 0; i15 < i14; i15++) {
                            M mM0 = ((Y) ((B) aVar3.get(i15)).f11577z.f11667d).M0();
                            if (mM0 != null) {
                                mM0.f11643g = z11;
                            }
                        }
                    }
                    c0785q.x0().b();
                    if (this.this$0.x().f11746J != null) {
                        androidx.compose.runtime.collection.a aVar4 = (androidx.compose.runtime.collection.a) j.f11623a.l();
                        int i16 = aVar4.f10714a.c;
                        for (int i17 = 0; i17 < i16; i17++) {
                            M mM1 = ((Y) ((B) aVar4.get(i17)).f11577z.f11667d).M0();
                            if (mM1 != null) {
                                mM1.f11643g = false;
                            }
                        }
                    }
                    androidx.compose.runtime.collection.d dVarS3 = this.this$0.x.f11623a.s();
                    int i18 = dVarS3.c;
                    if (i18 > 0) {
                        Object[] objArr3 = dVarS3.f10719a;
                        do {
                            G g12 = ((B) objArr3[i11]).f11548A.f11635p;
                            kotlin.jvm.internal.h.d(g12);
                            int i19 = g12.f11585g;
                            int i20 = g12.f11586h;
                            if (i19 != i20 && i20 == Integer.MAX_VALUE) {
                                g12.p0();
                            }
                            i11++;
                        } while (i11 < i18);
                    }
                    this.this$0.J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.4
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
            snapshotObserver.getClass();
            if (b10.f11559d != null) {
                snapshotObserver.b(b10, snapshotObserver.f11731h, aVar2);
            } else {
                snapshotObserver.b(b10, snapshotObserver.f11728e, aVar2);
            }
            j.c = layoutNode$LayoutState;
            if (j.f11631l && c0785q.f11643g) {
                requestLayout();
            }
            j.f11630i = false;
        }
        if (c.f11700d) {
            c.f11701e = true;
        }
        if (c.f11699b && c.f()) {
            c.h();
        }
        this.f11596t = false;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final void requestLayout() {
        B b10 = this.x.f11623a;
        C0792y c0792y = B.f11544J;
        b10.L(false);
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final boolean s() {
        return this.f11592p;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        w0();
        M mM0 = this.x.a().M0();
        kotlin.jvm.internal.h.d(mM0);
        return mM0.t(i3);
    }

    public final void u0() {
        androidx.compose.runtime.collection.d dVarS;
        int i3;
        J j = this.x;
        if (j.f11633n <= 0 || (i3 = (dVarS = j.f11623a.s()).c) <= 0) {
            return;
        }
        Object[] objArr = dVarS.f10719a;
        int i10 = 0;
        do {
            B b10 = (B) objArr[i10];
            J j2 = b10.f11548A;
            if ((j2.f11631l || j2.f11632m) && !j2.f11626e) {
                b10.L(false);
            }
            G g3 = j2.f11635p;
            if (g3 != null) {
                g3.u0();
            }
            i10++;
        } while (i10 < i3);
    }

    public final void w0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        J j = this.x;
        B.M(j.f11623a, false, 3);
        B b10 = j.f11623a;
        B bP = b10.p();
        if (bP == null || b10.w != LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        int i3 = F.f11581a[bP.f11548A.c.ordinal()];
        if (i3 != 2) {
            layoutNode$UsageByParent = i3 != 3 ? bP.w : LayoutNode$UsageByParent.InLayoutBlock;
        } else {
            layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
        }
        b10.w = layoutNode$UsageByParent;
    }

    @Override // androidx.compose.ui.node.InterfaceC0770b
    public final r x() {
        return (r) this.x.f11623a.f11577z.c;
    }

    public final void x0() {
        J j;
        LayoutNode$LayoutState layoutNode$LayoutState;
        this.w = true;
        B bP = this.x.f11623a.p();
        if (!this.f11592p) {
            o0();
            if (this.f11584f && bP != null) {
                bP.L(false);
            }
        }
        if (bP == null) {
            this.f11586h = 0;
        } else if (!this.f11584f && ((layoutNode$LayoutState = (j = bP.f11548A).c) == LayoutNode$LayoutState.LayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut)) {
            if (this.f11586h != Integer.MAX_VALUE) {
                throw new IllegalStateException("Place was called on a node which was placed already");
            }
            int i3 = j.j;
            this.f11586h = i3;
            j.j = i3 + 1;
        }
        r();
    }

    public final boolean y0(final long j) {
        final J j2 = this.x;
        B b10 = j2.f11623a;
        B b11 = j2.f11623a;
        if (b10.f11556I) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        B bP = b10.p();
        b11.f11576y = b11.f11576y || (bP != null && bP.f11576y);
        if (!b11.f11548A.f11628g) {
            T.a aVar = this.f11589m;
            if (aVar == null ? false : T.a.c(aVar.f4778a, j)) {
                f0 f0Var = b11.j;
                if (f0Var != null) {
                    ((androidx.compose.ui.platform.r) f0Var).i(b11, true);
                }
                b11.S();
                return false;
            }
        }
        this.f11589m = new T.a(j);
        f0(j);
        this.f11593q.f11702f = false;
        J(new Function1() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0770b) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0770b interfaceC0770b) {
                interfaceC0770b.a().c = false;
            }
        });
        long jA = this.f11588l ? this.c : F0.a.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f11588l = true;
        M mM0 = j2.a().M0();
        if (!(mM0 != null)) {
            throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
        }
        j2.c = LayoutNode$LayoutState.LookaheadMeasuring;
        j2.f11628g = false;
        h0 snapshotObserver = ((androidx.compose.ui.platform.r) E.B(b11)).getSnapshotObserver();
        p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m319invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m319invoke() {
                M mM1 = j2.a().M0();
                kotlin.jvm.internal.h.d(mM1);
                mM1.C(j);
            }
        };
        snapshotObserver.getClass();
        if (b11.f11559d != null) {
            snapshotObserver.b(b11, snapshotObserver.f11726b, aVar2);
        } else {
            snapshotObserver.b(b11, snapshotObserver.c, aVar2);
        }
        j2.f11629h = true;
        j2.f11630i = true;
        if (E.w(b11)) {
            j2.f11626e = true;
            j2.f11627f = true;
        } else {
            j2.f11625d = true;
        }
        j2.c = LayoutNode$LayoutState.Idle;
        e0(F0.a.a(mM0.f11483a, mM0.f11484b));
        return (((int) (jA >> 32)) == mM0.f11483a && ((int) (4294967295L & jA)) == mM0.f11484b) ? false : true;
    }
}
