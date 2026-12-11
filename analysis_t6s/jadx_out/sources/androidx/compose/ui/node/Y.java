package androidx.compose.ui.node;

import android.view.View;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.C0813j0;
import androidx.compose.ui.platform.D0;
import androidx.compose.ui.platform.T0;
import androidx.compose.ui.platform.U0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y extends L implements androidx.compose.ui.layout.G, InterfaceC0759p, g0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Function1 f11674B = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Y) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(Y y6) {
            if (y6.R()) {
                C0786s c0786s = y6.w;
                if (c0786s == null) {
                    y6.h1(true);
                    return;
                }
                C0786s c0786s2 = Y.f11677E;
                c0786s2.getClass();
                c0786s2.f11747a = c0786s.f11747a;
                c0786s2.f11748b = c0786s.f11748b;
                c0786s2.c = c0786s.c;
                c0786s2.f11749d = c0786s.f11749d;
                c0786s2.f11750e = c0786s.f11750e;
                c0786s2.f11751f = c0786s.f11751f;
                y6.h1(true);
                if (c0786s2.f11747a == c0786s.f11747a && c0786s2.f11748b == c0786s.f11748b && c0786s2.c == c0786s.c && c0786s2.f11749d == c0786s.f11749d && c0786s2.f11750e == c0786s.f11750e && c0786s2.f11751f == c0786s.f11751f) {
                    return;
                }
                B b10 = y6.f11682i;
                J j = b10.f11548A;
                if (j.f11633n > 0) {
                    if (j.f11632m || j.f11631l) {
                        b10.N(false);
                    }
                    j.f11634o.w0();
                }
                f0 f0Var = b10.j;
                if (f0Var != null) {
                    androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) f0Var;
                    ((androidx.compose.runtime.collection.d) rVar.f11991E.f11654d.f11735b).b(b10);
                    b10.f11555H = true;
                    rVar.A(null);
                }
            }
        }
    };

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Function1 f11675C = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1
        public final void invoke(Y y6) {
            d0 d0Var = y6.f11681A;
            if (d0Var != null) {
                d0Var.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Y) obj);
            return kotlin.m.f33901a;
        }
    };

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final androidx.compose.ui.graphics.T f11676D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C0786s f11677E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final float[] f11678F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C0772d f11679G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C0772d f11680H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public d0 f11681A;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f11682i;
    public Y j;
    public Y k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f11685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public T.b f11686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutDirection f11687p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.ui.layout.I f11689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinkedHashMap f11690s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11692u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public F.b f11693v;
    public C0786s w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f11695z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11688q = 0.8f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11691t = T.i.f4791b;
    public final Function1 x = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InterfaceC0735s) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(final InterfaceC0735s interfaceC0735s) {
            if (!this.this$0.f11682i.B()) {
                this.this$0.f11695z = true;
                return;
            }
            h0 snapshotObserver = ((androidx.compose.ui.platform.r) E.B(this.this$0.f11682i)).getSnapshotObserver();
            final Y y6 = this.this$0;
            snapshotObserver.b(y6, Y.f11675C, new p051dc.a() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m321invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m321invoke() {
                    Y y10 = y6;
                    InterfaceC0735s interfaceC0735s2 = interfaceC0735s;
                    Function1 function1 = Y.f11674B;
                    y10.I0(interfaceC0735s2);
                }
            });
            this.this$0.f11695z = false;
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p051dc.a f11694y = new p051dc.a() { // from class: androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1
        {
            super(0);
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m324invoke();
            return kotlin.m.f33901a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m324invoke() {
            Y y6 = this.this$0.k;
            if (y6 != null) {
                y6.T0();
            }
        }
    };

    static {
        androidx.compose.ui.graphics.T t3 = new androidx.compose.ui.graphics.T();
        t3.f11132b = 1.0f;
        t3.c = 1.0f;
        t3.f11133d = 1.0f;
        long j = androidx.compose.ui.graphics.E.f11111a;
        t3.f11136g = j;
        t3.f11137h = j;
        t3.j = 8.0f;
        t3.k = androidx.compose.ui.graphics.c0.f11162b;
        t3.f11139l = androidx.compose.ui.graphics.C.f11108a;
        t3.f11141n = F.f.c;
        t3.f11142o = new T.c(1.0f, 1.0f);
        f11676D = t3;
        f11677E = new C0786s();
        f11678F = androidx.compose.ui.graphics.I.a();
        f11679G = new C0772d(1);
        f11680H = new C0772d(2);
    }

    public Y(B b10) {
        this.f11682i = b10;
        this.f11686o = b10.f11572s;
        this.f11687p = b10.f11573t;
    }

    public static Y d1(InterfaceC0759p interfaceC0759p) {
        Y y6;
        androidx.compose.ui.layout.E e10 = interfaceC0759p instanceof androidx.compose.ui.layout.E ? (androidx.compose.ui.layout.E) interfaceC0759p : null;
        if (e10 != null && (y6 = e10.f11470a.f11645i) != null) {
            return y6;
        }
        kotlin.jvm.internal.h.e(interfaceC0759p, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (Y) interfaceC0759p;
    }

    @Override // androidx.compose.ui.node.L
    public final void B0() {
        a0(this.f11691t, this.f11692u, this.f11685n);
    }

    public final void C0(Y y6, F.b bVar, boolean z10) {
        if (y6 == this) {
            return;
        }
        Y y10 = this.k;
        if (y10 != null) {
            y10.C0(y6, bVar, z10);
        }
        long j = this.f11691t;
        int i3 = T.i.c;
        float f10 = (int) (j >> 32);
        bVar.f1547b -= f10;
        bVar.f1548d -= f10;
        float f11 = (int) (j & 4294967295L);
        bVar.c -= f11;
        bVar.f1549e -= f11;
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            d0Var.a(bVar, true);
            if (this.f11684m && z10) {
                long j2 = this.c;
                bVar.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long D0(Y y6, long j) {
        if (y6 == this) {
            return j;
        }
        Y y10 = this.k;
        return (y10 == null || kotlin.jvm.internal.h.b(y6, y10)) ? L0(j) : L0(y10.D0(y6, j));
    }

    public final long E0(long j) {
        return com.bumptech.glide.d.a(Math.max(CropImageView.DEFAULT_ASPECT_RATIO, (F.f.d(j) - W()) / 2.0f), Math.max(CropImageView.DEFAULT_ASPECT_RATIO, (F.f.b(j) - T()) / 2.0f));
    }

    public final float F0(long j, long j2) {
        if (W() >= F.f.d(j2) && T() >= F.f.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jE0 = E0(j2);
        float fD = F.f.d(jE0);
        float fB = F.f.b(jE0);
        float fD2 = F.c.d(j);
        float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, fD2 < CropImageView.DEFAULT_ASPECT_RATIO ? -fD2 : fD2 - W());
        float fE = F.c.e(j);
        long jB = p000a.a.b(fMax, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, fE < CropImageView.DEFAULT_ASPECT_RATIO ? -fE : fE - T()));
        if ((fD > CropImageView.DEFAULT_ASPECT_RATIO || fB > CropImageView.DEFAULT_ASPECT_RATIO) && F.c.d(jB) <= fD && F.c.e(jB) <= fB) {
            return (F.c.e(jB) * F.c.e(jB)) + (F.c.d(jB) * F.c.d(jB));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void G0(InterfaceC0735s interfaceC0735s) {
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            d0Var.f(interfaceC0735s);
            return;
        }
        long j = this.f11691t;
        int i3 = T.i.c;
        float f10 = (int) (j >> 32);
        float f11 = (int) (j & 4294967295L);
        interfaceC0735s.g(f10, f11);
        I0(interfaceC0735s);
        interfaceC0735s.g(-f10, -f11);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final InterfaceC0759p H() {
        if (!O0().f11766m) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        V0();
        return ((Y) this.f11682i.f11577z.f11667d).k;
    }

    public final void H0(InterfaceC0735s interfaceC0735s, C4.u uVar) {
        long j = this.c;
        interfaceC0735s.getClass();
        interfaceC0735s.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, uVar);
    }

    public final void I0(InterfaceC0735s interfaceC0735s) {
        InterfaceC0735s interfaceC0735s2;
        androidx.compose.ui.o oVarP0 = P0(4);
        if (oVarP0 == null) {
            Y0(interfaceC0735s);
            return;
        }
        B b10 = this.f11682i;
        b10.getClass();
        D sharedDrawScope = ((androidx.compose.ui.platform.r) E.B(b10)).getSharedDrawScope();
        long jG0 = F0.a.g0(this.c);
        sharedDrawScope.getClass();
        androidx.compose.runtime.collection.d dVar = null;
        while (oVarP0 != null) {
            if (oVarP0 instanceof InterfaceC0781m) {
                interfaceC0735s2 = interfaceC0735s;
                sharedDrawScope.d(interfaceC0735s2, jG0, this, (InterfaceC0781m) oVarP0);
            } else {
                interfaceC0735s2 = interfaceC0735s;
                if ((oVarP0.c & 4) != 0 && (oVarP0 instanceof AbstractC0779k)) {
                    int i3 = 0;
                    for (androidx.compose.ui.o oVar = ((AbstractC0779k) oVarP0).f11733o; oVar != null; oVar = oVar.f11761f) {
                        if ((oVar.c & 4) != 0) {
                            i3++;
                            if (i3 == 1) {
                                oVarP0 = oVar;
                            } else {
                                if (dVar == null) {
                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                }
                                if (oVarP0 != null) {
                                    dVar.b(oVarP0);
                                    oVarP0 = null;
                                }
                                dVar.b(oVar);
                            }
                        }
                    }
                    if (i3 == 1) {
                    }
                }
                interfaceC0735s = interfaceC0735s2;
            }
            oVarP0 = E.e(dVar);
            interfaceC0735s = interfaceC0735s2;
        }
    }

    public abstract void J0();

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long K(long j) {
        if (!O0().f11766m) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        V0();
        for (Y y6 = this; y6 != null; y6 = y6.k) {
            j = y6.e1(j);
        }
        return j;
    }

    public final Y K0(Y y6) {
        B bP = y6.f11682i;
        B b10 = this.f11682i;
        if (bP == b10) {
            androidx.compose.ui.o oVarO0 = y6.O0();
            androidx.compose.ui.o oVar = O0().f11757a;
            if (!oVar.f11766m) {
                throw new IllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.o oVar2 = oVar.f11760e; oVar2 != null; oVar2 = oVar2.f11760e) {
                if ((oVar2.c & 2) != 0 && oVar2 == oVarO0) {
                    return y6;
                }
            }
            return this;
        }
        while (bP.f11565l > b10.f11565l) {
            bP = bP.p();
            kotlin.jvm.internal.h.d(bP);
        }
        B bP2 = b10;
        while (bP2.f11565l > bP.f11565l) {
            bP2 = bP2.p();
            kotlin.jvm.internal.h.d(bP2);
        }
        while (bP != bP2) {
            bP = bP.p();
            bP2 = bP2.p();
            if (bP == null || bP2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (bP2 != b10) {
            if (bP != y6.f11682i) {
                return (r) bP.f11577z.c;
            }
            return y6;
        }
        return this;
    }

    public final long L0(long j) {
        long j2 = this.f11691t;
        float fD = F.c.d(j);
        int i3 = T.i.c;
        long jB = p000a.a.b(fD - ((int) (j2 >> 32)), F.c.e(j) - ((int) (j2 & 4294967295L)));
        d0 d0Var = this.f11681A;
        return d0Var != null ? d0Var.d(jB, true) : jB;
    }

    public abstract M M0();

    public final long N0() {
        return this.f11686o.v0(this.f11682i.f11574u.c());
    }

    public abstract androidx.compose.ui.o O0();

    public final androidx.compose.ui.o P0(int i3) {
        boolean zR = E.r(i3);
        androidx.compose.ui.o oVarO0 = O0();
        if (!zR && (oVarO0 = oVarO0.f11760e) == null) {
            return null;
        }
        for (androidx.compose.ui.o oVarQ0 = Q0(zR); oVarQ0 != null && (oVarQ0.f11759d & i3) != 0; oVarQ0 = oVarQ0.f11761f) {
            if ((oVarQ0.c & i3) != 0) {
                return oVarQ0;
            }
            if (oVarQ0 == oVarO0) {
                return null;
            }
        }
        return null;
    }

    public final androidx.compose.ui.o Q0(boolean z10) {
        androidx.compose.ui.o oVarO0;
        U u3 = this.f11682i.f11577z;
        if (((Y) u3.f11667d) == this) {
            return (androidx.compose.ui.o) u3.f11669f;
        }
        if (!z10) {
            Y y6 = this.k;
            if (y6 != null) {
                return y6.O0();
            }
            return null;
        }
        Y y10 = this.k;
        if (y10 == null || (oVarO0 = y10.O0()) == null) {
            return null;
        }
        return oVarO0.f11761f;
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return (this.f11681A == null || this.f11683l || !this.f11682i.A()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (androidx.compose.ui.node.E.n(r18.a(), androidx.compose.ui.node.E.a(r9, r20)) > 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R0(androidx.compose.ui.node.X r15, long r16, androidx.compose.ui.node.C0784p r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.Y.R0(androidx.compose.ui.node.X, long, androidx.compose.ui.node.p, boolean, boolean):void");
    }

    public void S0(X x, long j, C0784p c0784p, boolean z10, boolean z11) {
        Y y6 = this.j;
        if (y6 != null) {
            y6.R0(x, y6.L0(j), c0784p, z10, z11);
        }
    }

    public final void T0() {
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            d0Var.invalidate();
            return;
        }
        Y y6 = this.k;
        if (y6 != null) {
            y6.T0();
        }
    }

    public final boolean U0() {
        if (this.f11681A != null && this.f11688q <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        Y y6 = this.k;
        if (y6 != null) {
            return y6.U0();
        }
        return false;
    }

    public final void V0() {
        J j = this.f11682i.f11548A;
        LayoutNode$LayoutState layoutNode$LayoutState = j.f11623a.f11548A.c;
        if (layoutNode$LayoutState == LayoutNode$LayoutState.LayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut) {
            if (j.f11634o.w) {
                j.d(true);
            } else {
                j.c(true);
            }
        }
        if (layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut) {
            G g3 = j.f11635p;
            if (g3 == null || !g3.f11596t) {
                j.c(true);
            } else {
                j.d(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void W0() {
        androidx.compose.ui.o oVarO0;
        boolean zR = E.r(128);
        androidx.compose.ui.o oVarQ0 = Q0(zR);
        if (oVarQ0 == null || (oVarQ0.f11757a.f11759d & 128) == 0) {
            return;
        }
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                if (!zR) {
                    oVarO0 = O0().f11760e;
                    if (oVarO0 == null) {
                    }
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    gVarH.c();
                }
                oVarO0 = O0();
                for (androidx.compose.ui.o oVarQ1 = Q0(zR); oVarQ1 != null && (oVarQ1.f11759d & 128) != 0; oVarQ1 = oVarQ1.f11761f) {
                    if ((oVarQ1.c & 128) != 0) {
                        ?? E6 = oVarQ1;
                        ?? dVar = 0;
                        while (E6 != 0) {
                            if (E6 instanceof InterfaceC0787t) {
                                ((InterfaceC0787t) E6).h(this.c);
                            } else if ((E6.c & 128) != 0 && (E6 instanceof AbstractC0779k)) {
                                androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                                int i3 = 0;
                                E6 = E6;
                                dVar = dVar;
                                while (oVar != null) {
                                    if ((oVar.c & 128) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            dVar = dVar;
                                            E6 = oVar;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (E6 != 0) {
                                                dVar.b(E6);
                                                E6 = 0;
                                            }
                                            dVar.b(oVar);
                                        }
                                    }
                                    oVar = oVar.f11761f;
                                    E6 = E6;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            E6 = E.e(dVar);
                        }
                    }
                    if (oVarQ1 == oVarO0) {
                        break;
                    }
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void X0() {
        boolean zR = E.r(128);
        androidx.compose.ui.o oVarO0 = O0();
        if (!zR && (oVarO0 = oVarO0.f11760e) == null) {
            return;
        }
        for (androidx.compose.ui.o oVarQ0 = Q0(zR); oVarQ0 != null && (oVarQ0.f11759d & 128) != 0; oVarQ0 = oVarQ0.f11761f) {
            if ((oVarQ0.c & 128) != 0) {
                ?? E6 = oVarQ0;
                ?? dVar = 0;
                while (E6 != 0) {
                    if (E6 instanceof InterfaceC0787t) {
                        ((InterfaceC0787t) E6).q(this);
                    } else if ((E6.c & 128) != 0 && (E6 instanceof AbstractC0779k)) {
                        androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                        int i3 = 0;
                        E6 = E6;
                        dVar = dVar;
                        while (oVar != null) {
                            if ((oVar.c & 128) != 0) {
                                i3++;
                                if (i3 == 1) {
                                    dVar = dVar;
                                    E6 = oVar;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                    }
                                    if (E6 != 0) {
                                        dVar.b(E6);
                                        E6 = 0;
                                    }
                                    dVar.b(oVar);
                                }
                            }
                            oVar = oVar.f11761f;
                            E6 = E6;
                            dVar = dVar;
                        }
                        if (i3 == 1) {
                        }
                    }
                    E6 = E.e(dVar);
                }
            }
            if (oVarQ0 == oVarO0) {
                return;
            }
        }
    }

    public abstract void Y0(InterfaceC0735s interfaceC0735s);

    public final void Z0(long j, float f10, Function1 function1) {
        g1(function1, false);
        if (!T.i.b(this.f11691t, j)) {
            this.f11691t = j;
            B b10 = this.f11682i;
            b10.f11548A.f11634o.w0();
            d0 d0Var = this.f11681A;
            if (d0Var != null) {
                d0Var.j(j);
            } else {
                Y y6 = this.k;
                if (y6 != null) {
                    y6.T0();
                }
            }
            L.A0(this);
            f0 f0Var = b10.j;
            if (f0Var != null) {
                ((androidx.compose.ui.platform.r) f0Var).v(b10);
            }
        }
        this.f11692u = f10;
    }

    public final void a1(F.b bVar, boolean z10, boolean z11) {
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            if (this.f11684m) {
                if (z11) {
                    long jN0 = N0();
                    float fD = F.f.d(jN0) / 2.0f;
                    float fB = F.f.b(jN0) / 2.0f;
                    long j = this.c;
                    bVar.a(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z10) {
                    long j2 = this.c;
                    bVar.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            d0Var.a(bVar, false);
        }
        long j3 = this.f11691t;
        int i3 = T.i.c;
        float f10 = (int) (j3 >> 32);
        bVar.f1547b += f10;
        bVar.f1548d += f10;
        float f11 = (int) (j3 & 4294967295L);
        bVar.c += f11;
        bVar.f1549e += f11;
    }

    @Override // T.b
    public final float b() {
        return this.f11682i.f11572s.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void b1(androidx.compose.ui.layout.I i3) {
        androidx.compose.ui.layout.I i10 = this.f11689r;
        if (i3 != i10) {
            this.f11689r = i3;
            B b10 = this.f11682i;
            if (i10 == null || i3.e() != i10.e() || i3.getHeight() != i10.getHeight()) {
                int iE = i3.e();
                int height = i3.getHeight();
                d0 d0Var = this.f11681A;
                if (d0Var != null) {
                    d0Var.e(F0.a.a(iE, height));
                } else {
                    Y y6 = this.k;
                    if (y6 != null) {
                        y6.T0();
                    }
                }
                e0(F0.a.a(iE, height));
                h1(false);
                boolean zR = E.r(4);
                androidx.compose.ui.o oVarO0 = O0();
                if (zR || (oVarO0 = oVarO0.f11760e) != null) {
                    for (androidx.compose.ui.o oVarQ0 = Q0(zR); oVarQ0 != null && (oVarQ0.f11759d & 4) != 0; oVarQ0 = oVarQ0.f11761f) {
                        if ((oVarQ0.c & 4) != 0) {
                            ?? E6 = oVarQ0;
                            ?? dVar = 0;
                            while (E6 != 0) {
                                if (E6 instanceof InterfaceC0781m) {
                                    ((InterfaceC0781m) E6).a0();
                                } else if ((E6.c & 4) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                                    int i11 = 0;
                                    E6 = E6;
                                    dVar = dVar;
                                    while (oVar != null) {
                                        if ((oVar.c & 4) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                dVar = dVar;
                                                E6 = oVar;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar.b(oVar);
                                            }
                                        }
                                        oVar = oVar.f11761f;
                                        E6 = E6;
                                        dVar = dVar;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                E6 = E.e(dVar);
                            }
                        }
                        if (oVarQ0 == oVarO0) {
                            break;
                        }
                    }
                }
                f0 f0Var = b10.j;
                if (f0Var != null) {
                    ((androidx.compose.ui.platform.r) f0Var).v(b10);
                }
            }
            LinkedHashMap linkedHashMap = this.f11690s;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && i3.a().isEmpty()) || kotlin.jvm.internal.h.b(i3.a(), this.f11690s)) {
                return;
            }
            b10.f11548A.f11634o.f11618t.g();
            LinkedHashMap linkedHashMap2 = this.f11690s;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f11690s = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i3.a());
        }
    }

    public final void c1(final androidx.compose.ui.o oVar, final X x, final long j, final C0784p c0784p, final boolean z10, final boolean z11, final float f10) {
        if (oVar == null) {
            S0(x, j, c0784p, z10, z11);
            return;
        }
        if (!x.c(oVar)) {
            c1(E.d(oVar, x.b()), x, j, c0784p, z10, z11, f10);
            return;
        }
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m325invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m325invoke() {
                Y y6 = this.this$0;
                androidx.compose.ui.o oVarD = E.d(oVar, x.b());
                X x8 = x;
                long j2 = j;
                C0784p c0784p2 = c0784p;
                boolean z12 = z10;
                boolean z13 = z11;
                float f11 = f10;
                Function1 function1 = Y.f11674B;
                y6.c1(oVarD, x8, j2, c0784p2, z12, z13, f11);
            }
        };
        if (c0784p.c == kotlin.collections.t.a0(c0784p)) {
            c0784p.b(oVar, f10, z11, aVar);
            if (c0784p.c + 1 == kotlin.collections.t.a0(c0784p)) {
                c0784p.d();
                return;
            }
            return;
        }
        long jA = c0784p.a();
        int i3 = c0784p.c;
        c0784p.c = kotlin.collections.t.a0(c0784p);
        c0784p.b(oVar, f10, z11, aVar);
        if (c0784p.c + 1 < kotlin.collections.t.a0(c0784p) && E.n(jA, c0784p.a()) > 0) {
            int i10 = c0784p.c + 1;
            int i11 = i3 + 1;
            Object[] objArr = c0784p.f11741a;
            kotlin.collections.p.i0(objArr, i11, objArr, i10, c0784p.f11743d);
            long[] jArr = c0784p.f11742b;
            System.arraycopy(jArr, i10, jArr, i11, c0784p.f11743d - i10);
            c0784p.c = ((c0784p.f11743d + i3) - c0784p.c) - 1;
        }
        c0784p.d();
        c0784p.c = i3;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long e(InterfaceC0759p interfaceC0759p, long j) {
        if (interfaceC0759p instanceof androidx.compose.ui.layout.E) {
            long jE = ((androidx.compose.ui.layout.E) interfaceC0759p).e(this, p000a.a.b(-F.c.d(j), -F.c.e(j)));
            return p000a.a.b(-F.c.d(jE), -F.c.e(jE));
        }
        Y yD1 = d1(interfaceC0759p);
        yD1.V0();
        Y yK0 = K0(yD1);
        while (yD1 != yK0) {
            j = yD1.e1(j);
            yD1 = yD1.k;
            kotlin.jvm.internal.h.d(yD1);
        }
        return D0(yK0, j);
    }

    public final long e1(long j) {
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            j = d0Var.d(j, false);
        }
        long j2 = this.f11691t;
        float fD = F.c.d(j);
        int i3 = T.i.c;
        return p000a.a.b(fD + ((int) (j2 >> 32)), F.c.e(j) + ((int) (j2 & 4294967295L)));
    }

    public final void f1(Y y6, float[] fArr) {
        if (kotlin.jvm.internal.h.b(y6, this)) {
            return;
        }
        Y y10 = this.k;
        kotlin.jvm.internal.h.d(y10);
        y10.f1(y6, fArr);
        if (!T.i.b(this.f11691t, T.i.f4791b)) {
            float[] fArr2 = f11678F;
            androidx.compose.ui.graphics.I.d(fArr2);
            long j = this.f11691t;
            androidx.compose.ui.graphics.I.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            androidx.compose.ui.graphics.I.e(fArr, fArr2);
        }
        d0 d0Var = this.f11681A;
        if (d0Var != null) {
            d0Var.i(fArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    public final void g1(Function1 function1, boolean z10) {
        f0 f0Var;
        Reference referencePoll;
        C0813j0 u3;
        B b10 = this.f11682i;
        boolean z11 = (!z10 && this.f11685n == function1 && kotlin.jvm.internal.h.b(this.f11686o, b10.f11572s) && this.f11687p == b10.f11573t) ? false : true;
        this.f11685n = function1;
        this.f11686o = b10.f11572s;
        this.f11687p = b10.f11573t;
        boolean zA = b10.A();
        p051dc.a aVar = this.f11694y;
        Object obj = null;
        if (!zA || function1 == null) {
            d0 d0Var = this.f11681A;
            if (d0Var != null) {
                d0Var.destroy();
                b10.f11551D = true;
                aVar.invoke();
                if (O0().f11766m && (f0Var = b10.j) != null) {
                    ((androidx.compose.ui.platform.r) f0Var).v(b10);
                }
            }
            this.f11681A = null;
            this.f11695z = false;
            return;
        }
        if (this.f11681A != null) {
            if (z11) {
                h1(true);
                return;
            }
            return;
        }
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) E.B(b10);
        X1.b bVar = rVar.f12030m0;
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) bVar.f5600b;
        do {
            referencePoll = ((ReferenceQueue) bVar.c).poll();
            if (referencePoll != null) {
                ((androidx.compose.runtime.collection.d) bVar.f5600b).l(referencePoll);
            }
        } while (referencePoll != null);
        while (dVar.k()) {
            Object obj2 = ((Reference) dVar.m(dVar.c - 1)).get();
            if (obj2 != null) {
                obj = obj2;
                break;
            }
        }
        d0 t3 = (d0) obj;
        Function1 function2 = this.x;
        if (t3 != null) {
            t3.h(aVar, function2);
        } else if (rVar.isHardwareAccelerated() && rVar.f12001O) {
            try {
                t3 = new D0(rVar, function2, aVar);
            } catch (Throwable unused) {
                rVar.f12001O = false;
                if (rVar.f11988B == null) {
                    if (!T0.f11880t) {
                        androidx.compose.ui.platform.F.n(new View(rVar.getContext()));
                    }
                    if (T0.f11881u) {
                        u3 = new C0813j0(rVar.getContext());
                    } else {
                        u3 = new U0(rVar.getContext());
                    }
                    rVar.f11988B = u3;
                    rVar.addView(u3);
                }
                C0813j0 c0813j0 = rVar.f11988B;
                kotlin.jvm.internal.h.d(c0813j0);
                t3 = new T0(rVar, c0813j0, function2, aVar);
            }
        } else {
            if (rVar.f11988B == null) {
                if (!T0.f11880t) {
                    androidx.compose.ui.platform.F.n(new View(rVar.getContext()));
                }
                if (T0.f11881u) {
                    u3 = new C0813j0(rVar.getContext());
                } else {
                    u3 = new U0(rVar.getContext());
                }
                rVar.f11988B = u3;
                rVar.addView(u3);
            }
            C0813j0 c0813j1 = rVar.f11988B;
            kotlin.jvm.internal.h.d(c0813j1);
            t3 = new T0(rVar, c0813j1, function2, aVar);
        }
        t3.e(this.c);
        t3.j(this.f11691t);
        this.f11681A = t3;
        h1(true);
        b10.f11551D = true;
        aVar.invoke();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public final LayoutDirection getLayoutDirection() {
        return this.f11682i.f11573t;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final InterfaceC0759p h() {
        if (!O0().f11766m) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        V0();
        return this.k;
    }

    public final void h1(boolean z10) {
        f0 f0Var;
        d0 d0Var = this.f11681A;
        if (d0Var == null) {
            if (this.f11685n != null) {
                throw new IllegalStateException("null layer with a non-null layerBlock");
            }
            return;
        }
        final Function1 function1 = this.f11685n;
        if (function1 == null) {
            throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock");
        }
        androidx.compose.ui.graphics.T t3 = f11676D;
        t3.i(1.0f);
        t3.j(1.0f);
        t3.a(1.0f);
        t3.r(CropImageView.DEFAULT_ASPECT_RATIO);
        t3.k(CropImageView.DEFAULT_ASPECT_RATIO);
        long j = androidx.compose.ui.graphics.E.f11111a;
        t3.d(j);
        t3.p(j);
        if (t3.f11138i != CropImageView.DEFAULT_ASPECT_RATIO) {
            t3.f11131a |= 1024;
            t3.f11138i = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (t3.j != 8.0f) {
            t3.f11131a |= 2048;
            t3.j = 8.0f;
        }
        t3.q(androidx.compose.ui.graphics.c0.f11162b);
        t3.m(androidx.compose.ui.graphics.C.f11108a);
        t3.e(false);
        t3.h(null);
        t3.f11141n = F.f.c;
        t3.f11131a = 0;
        B b10 = this.f11682i;
        t3.f11142o = b10.f11572s;
        t3.f11141n = F0.a.g0(this.c);
        ((androidx.compose.ui.platform.r) E.B(b10)).getSnapshotObserver().b(this, f11674B, new p051dc.a() { // from class: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m326invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m326invoke() {
                function1.invoke(Y.f11676D);
            }
        });
        C0786s c0786s = this.w;
        if (c0786s == null) {
            c0786s = new C0786s();
            this.w = c0786s;
        }
        c0786s.f11747a = t3.f11132b;
        c0786s.f11748b = t3.c;
        c0786s.c = t3.f11134e;
        c0786s.f11749d = t3.f11138i;
        c0786s.f11750e = t3.j;
        c0786s.f11751f = t3.k;
        d0Var.c(t3, b10.f11573t, b10.f11572s);
        this.f11684m = t3.f11140m;
        this.f11688q = t3.f11133d;
        if (!z10 || (f0Var = b10.j) == null) {
            return;
        }
        ((androidx.compose.ui.platform.r) f0Var).v(b10);
    }

    @Override // T.b
    public final float i0() {
        return this.f11682i.f11572s.i0();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final boolean j() {
        return O0().f11766m;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long k() {
        return this.c;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long m(long j) {
        if (!O0().f11766m) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        InterfaceC0759p interfaceC0759pG = AbstractC0760q.g(this);
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) E.B(this.f11682i);
        rVar.y();
        return e(interfaceC0759pG, F.c.f(androidx.compose.ui.graphics.I.b(j, rVar.f11997K), AbstractC0760q.o(interfaceC0759pG)));
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final void p(InterfaceC0759p interfaceC0759p, float[] fArr) {
        Y yD1 = d1(interfaceC0759p);
        yD1.V0();
        Y yK0 = K0(yD1);
        androidx.compose.ui.graphics.I.d(fArr);
        while (!yD1.equals(yK0)) {
            d0 d0Var = yD1.f11681A;
            if (d0Var != null) {
                d0Var.b(fArr);
            }
            long j = yD1.f11691t;
            if (!T.i.b(j, T.i.f4791b)) {
                float[] fArr2 = f11678F;
                androidx.compose.ui.graphics.I.d(fArr2);
                androidx.compose.ui.graphics.I.f(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                androidx.compose.ui.graphics.I.e(fArr, fArr2);
            }
            yD1 = yD1.k;
            kotlin.jvm.internal.h.d(yD1);
        }
        f1(yK0, fArr);
    }

    @Override // androidx.compose.ui.node.L
    public final L p0() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.layout.V, androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        B b10 = this.f11682i;
        if (!b10.f11577z.h(64)) {
            return null;
        }
        O0();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        for (androidx.compose.ui.o oVar = (m0) b10.f11577z.f11668e; oVar != null; oVar = oVar.f11760e) {
            if ((oVar.c & 64) != 0) {
                ?? E6 = oVar;
                ?? dVar = 0;
                while (E6 != 0) {
                    if (E6 instanceof i0) {
                        ref$ObjectRef.element = ((i0) E6).A0(ref$ObjectRef.element);
                    } else if ((E6.c & 64) != 0 && (E6 instanceof AbstractC0779k)) {
                        androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                        int i3 = 0;
                        E6 = E6;
                        dVar = dVar;
                        while (oVar2 != null) {
                            if ((oVar2.c & 64) != 0) {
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
        }
        return ref$ObjectRef.element;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long u(long j) {
        long jK = K(j);
        androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) E.B(this.f11682i);
        rVar.y();
        return androidx.compose.ui.graphics.I.b(jK, rVar.f11996J);
    }

    @Override // androidx.compose.ui.node.L
    public final boolean u0() {
        return this.f11689r != null;
    }

    @Override // androidx.compose.ui.node.L
    public final B w0() {
        return this.f11682i;
    }

    @Override // androidx.compose.ui.node.L
    public final androidx.compose.ui.layout.I x0() {
        androidx.compose.ui.layout.I i3 = this.f11689r;
        if (i3 != null) {
            return i3;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final F.d y(InterfaceC0759p interfaceC0759p, boolean z10) {
        if (!O0().f11766m) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!interfaceC0759p.j()) {
            throw new IllegalStateException(("LayoutCoordinates " + interfaceC0759p + " is not attached!").toString());
        }
        Y yD1 = d1(interfaceC0759p);
        yD1.V0();
        Y yK0 = K0(yD1);
        F.b bVar = this.f11693v;
        if (bVar == null) {
            bVar = new F.b();
            bVar.f1547b = CropImageView.DEFAULT_ASPECT_RATIO;
            bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
            bVar.f1548d = CropImageView.DEFAULT_ASPECT_RATIO;
            bVar.f1549e = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f11693v = bVar;
        }
        bVar.f1547b = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f1548d = (int) (interfaceC0759p.k() >> 32);
        bVar.f1549e = (int) (interfaceC0759p.k() & 4294967295L);
        while (yD1 != yK0) {
            yD1.a1(bVar, z10, false);
            if (bVar.b()) {
                return F.d.f1554e;
            }
            yD1 = yD1.k;
            kotlin.jvm.internal.h.d(yD1);
        }
        C0(yK0, bVar, z10);
        return new F.d(bVar.f1547b, bVar.c, bVar.f1548d, bVar.f1549e);
    }

    @Override // androidx.compose.ui.node.L
    public final long y0() {
        return this.f11691t;
    }
}
