package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.foundation.text.selection.C0516i;
import androidx.compose.foundation.text.selection.C0520m;
import androidx.compose.foundation.text.selection.C0521n;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.node.D;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.node.L;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.o;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.v;
import androidx.compose.ui.text.y;
import androidx.compose.ui.text.z;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o implements InterfaceC0788u, InterfaceC0781m, l0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Function1 f9331A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0682i0 f9332B = C0663c.J(null, T.f10671f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.text.f f9333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B f9334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.ui.text.font.j f9335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Function1 f9336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9339t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9340u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List f9341v;
    public Function1 w;
    public g x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Object f9342y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f9343z;

    public l(androidx.compose.ui.text.f fVar, B b10, androidx.compose.ui.text.font.j jVar, Function1 function1, int i3, boolean z10, int i10, int i11, List list, Function1 function2, g gVar) {
        this.f9333n = fVar;
        this.f9334o = b10;
        this.f9335p = jVar;
        this.f9336q = function1;
        this.f9337r = i3;
        this.f9338s = z10;
        this.f9339t = i10;
        this.f9340u = i11;
        this.f9341v = list;
        this.w = function2;
        this.x = gVar;
    }

    public final void M0(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.f11766m) {
            if (z11 || (z10 && this.f9331A != null)) {
                E.u(this);
            }
            if (z11 || z12 || z13) {
                d dVarO0 = O0();
                androidx.compose.ui.text.f fVar = this.f9333n;
                B b10 = this.f9334o;
                androidx.compose.ui.text.font.j jVar = this.f9335p;
                int i3 = this.f9337r;
                boolean z14 = this.f9338s;
                int i10 = this.f9339t;
                int i11 = this.f9340u;
                List list = this.f9341v;
                dVarO0.f9284a = fVar;
                dVarO0.f9285b = b10;
                dVarO0.c = jVar;
                dVarO0.f9286d = i3;
                dVarO0.f9287e = z14;
                dVarO0.f9288f = i10;
                dVarO0.f9289g = i11;
                dVarO0.f9290h = list;
                dVarO0.f9292l = null;
                dVarO0.f9294n = null;
                dVarO0.f9296p = -1;
                dVarO0.f9295o = -1;
                E.t(this);
                E.s(this);
            }
            if (z10) {
                E.s(this);
            }
        }
    }

    public final d O0() {
        if (this.f9343z == null) {
            this.f9343z = new d(this.f9333n, this.f9334o, this.f9335p, this.f9337r, this.f9338s, this.f9339t, this.f9340u, this.f9341v);
        }
        d dVar = this.f9343z;
        kotlin.jvm.internal.h.d(dVar);
        return dVar;
    }

    public final d P0(T.b bVar) {
        d dVar;
        k kVarQ0 = Q0();
        if (kVarQ0 != null && kVarQ0.c && (dVar = kVarQ0.f9330d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarO0 = O0();
        dVarO0.c(bVar);
        return dVarO0;
    }

    public final k Q0() {
        return (k) this.f9332B.getValue();
    }

    public final boolean R0(Function1 function1, Function1 function2, g gVar) {
        boolean z10;
        if (kotlin.jvm.internal.h.b(this.f9336q, function1)) {
            z10 = false;
        } else {
            this.f9336q = function1;
            z10 = true;
        }
        if (!kotlin.jvm.internal.h.b(this.w, function2)) {
            this.w = function2;
            z10 = true;
        }
        if (kotlin.jvm.internal.h.b(this.x, gVar)) {
            return z10;
        }
        this.x = gVar;
        return true;
    }

    public final boolean S0(B b10, List list, int i3, int i10, boolean z10, androidx.compose.ui.text.font.j jVar, int i11) {
        boolean z11 = !this.f9334o.c(b10);
        this.f9334o = b10;
        if (!kotlin.jvm.internal.h.b(this.f9341v, list)) {
            this.f9341v = list;
            z11 = true;
        }
        if (this.f9340u != i3) {
            this.f9340u = i3;
            z11 = true;
        }
        if (this.f9339t != i10) {
            this.f9339t = i10;
            z11 = true;
        }
        if (this.f9338s != z10) {
            this.f9338s = z10;
            z11 = true;
        }
        if (!kotlin.jvm.internal.h.b(this.f9335p, jVar)) {
            this.f9335p = jVar;
            z11 = true;
        }
        if (this.f9337r == i11) {
            return z11;
        }
        this.f9337r = i11;
        return true;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return AbstractC0498e.m(P0(l3).d(l3.getLayoutDirection()).c());
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        C0521n c0521n;
        z zVar;
        G.b bVar = d10.f11578a;
        if (this.f11766m) {
            g gVar = this.x;
            boolean z10 = false;
            if (gVar != null && (c0521n = (C0521n) ((G) gVar.f9315b).a().get(Long.valueOf(gVar.f9314a))) != null) {
                C0520m c0520m = c0521n.f9462b;
                C0520m c0520m2 = c0521n.f9461a;
                boolean z11 = c0521n.c;
                int i3 = !z11 ? c0520m2.f9460b : c0520m.f9460b;
                int i10 = !z11 ? c0520m.f9460b : c0520m2.f9460b;
                if (i3 != i10) {
                    C0516i c0516i = gVar.f9317e;
                    int iB = (c0516i == null || (zVar = (z) c0516i.c.invoke()) == null) ? 0 : c0516i.b(zVar);
                    if (i3 > iB) {
                        i3 = iB;
                    }
                    if (i10 > iB) {
                        i10 = iB;
                    }
                    z zVar2 = gVar.f9316d.f9327b;
                    C0726i c0726iN = zVar2 != null ? zVar2.n(i3, i10) : null;
                    if (c0726iN != null) {
                        z zVar3 = gVar.f9316d.f9327b;
                        if (zVar3 == null || zVar3.f12468a.f12464f == 3 || !zVar3.d()) {
                            G.e.s0(d10, c0726iN, gVar.c, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                        } else {
                            float fD = F.f.d(bVar.c());
                            float fB = F.f.b(bVar.c());
                            A3.a aVar = bVar.f2093b;
                            long jF0 = aVar.F0();
                            aVar.B0().m();
                            ((A3.a) ((org.bouncycastle.jcajce.util.a) aVar.f49b).f36565b).B0().f(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fD, fB, 1);
                            G.e.s0(d10, c0726iN, gVar.c, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                            aVar.B0().h();
                            aVar.Q0(jF0);
                        }
                    }
                }
            }
            InterfaceC0735s interfaceC0735sB0 = bVar.f2093b.B0();
            z zVar4 = P0(d10).f9294n;
            if (zVar4 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            androidx.compose.ui.text.i iVar = zVar4.f12469b;
            if (zVar4.d() && this.f9337r != 3) {
                z10 = true;
            }
            if (z10) {
                long j = zVar4.c;
                F.d dVarC = p000a.b.c(F.c.f1550b, com.bumptech.glide.d.a((int) (j >> 32), (int) (j & 4294967295L)));
                interfaceC0735sB0.m();
                InterfaceC0735s.d(interfaceC0735sB0, dVarC);
            }
            try {
                v vVar = this.f9334o.f12170a;
                androidx.compose.ui.text.style.i iVar2 = vVar.f12452m;
                if (iVar2 == null) {
                    iVar2 = androidx.compose.ui.text.style.i.f12414b;
                }
                androidx.compose.ui.text.style.i iVar3 = iVar2;
                V v3 = vVar.f12453n;
                if (v3 == null) {
                    v3 = V.f11146d;
                }
                V v8 = v3;
                G.f fVar = vVar.f12455p;
                if (fVar == null) {
                    fVar = G.h.f2096a;
                }
                G.f fVar2 = fVar;
                AbstractC0734q abstractC0734qD = vVar.f12443a.d();
                if (abstractC0734qD != null) {
                    androidx.compose.ui.text.i.d(iVar, interfaceC0735sB0, abstractC0734qD, this.f9334o.f12170a.f12443a.a(), v8, iVar3, fVar2);
                } else {
                    long jB = C0737u.f11263f;
                    if (jB == jB) {
                        jB = this.f9334o.b() != jB ? this.f9334o.b() : C0737u.f11260b;
                    }
                    androidx.compose.ui.text.i.c(iVar, interfaceC0735sB0, jB, v8, iVar3, fVar2);
                }
                if (z10) {
                    interfaceC0735sB0.h();
                }
                List list = this.f9341v;
                if (list == null || list.isEmpty()) {
                    return;
                }
                d10.a();
            } catch (Throwable th) {
                if (z10) {
                    interfaceC0735sB0.h();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return P0(l3).a(i3, l3.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return AbstractC0498e.m(P0(l3).d(l3.getLayoutDirection()).b());
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return P0(l3).a(i3, l3.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, androidx.compose.ui.layout.G g3, long j2) {
        boolean z10;
        d dVarP0 = P0(j);
        LayoutDirection layoutDirection = j.getLayoutDirection();
        if (dVarP0.f9289g > 1) {
            b bVar = dVarP0.f9291i;
            B b10 = dVarP0.f9285b;
            T.b bVar2 = dVarP0.k;
            kotlin.jvm.internal.h.d(bVar2);
            b bVarT = com.bumptech.glide.e.t(bVar, layoutDirection, b10, bVar2, dVarP0.c);
            dVarP0.f9291i = bVarT;
            j2 = bVarT.a(dVarP0.f9289g, j2);
        }
        z zVar = dVarP0.f9294n;
        if (zVar == null) {
            dVarP0.f9294n = dVarP0.e(layoutDirection, j2, dVarP0.b(j2, layoutDirection));
            z10 = true;
        } else {
            y yVar = zVar.f12468a;
            androidx.compose.ui.text.i iVar = zVar.f12469b;
            if (iVar.f12271a.a()) {
                dVarP0.f9294n = dVarP0.e(layoutDirection, j2, dVarP0.b(j2, layoutDirection));
                z10 = true;
            } else {
                LayoutDirection layoutDirection2 = yVar.f12466h;
                long j3 = yVar.j;
                if (layoutDirection == layoutDirection2 && (T.a.c(j2, j3) || (T.a.i(j2) == T.a.i(j3) && T.a.h(j2) >= iVar.f12274e && !iVar.c))) {
                    z zVar2 = dVarP0.f9294n;
                    kotlin.jvm.internal.h.d(zVar2);
                    if (T.a.c(j2, zVar2.f12468a.j)) {
                        z10 = false;
                    } else {
                        z zVar3 = dVarP0.f9294n;
                        kotlin.jvm.internal.h.d(zVar3);
                        dVarP0.f9294n = dVarP0.e(layoutDirection, j2, zVar3.f12469b);
                    }
                } else {
                    dVarP0.f9294n = dVarP0.e(layoutDirection, j2, dVarP0.b(j2, layoutDirection));
                }
                z10 = true;
            }
        }
        z zVar4 = dVarP0.f9294n;
        if (zVar4 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        long j9 = zVar4.c;
        zVar4.f12469b.f12271a.a();
        if (z10) {
            E.y(this, 2).T0();
            Function1 function1 = this.f9336q;
            if (function1 != null) {
                function1.invoke(zVar4);
            }
            g gVar = this.x;
            if (gVar != null) {
                gVar.f9316d = j.a(gVar.f9316d, null, zVar4, 1);
            }
            this.f9342y = kotlin.collections.E.O(new Pair(AbstractC0745b.f11493a, Integer.valueOf(p078fc.b.X(zVar4.f12470d))), new Pair(AbstractC0745b.f11494b, Integer.valueOf(p078fc.b.X(zVar4.f12471e))));
        }
        Function1 function2 = this.w;
        if (function2 != null) {
            function2.invoke(zVar4.f12472f);
        }
        int i3 = (int) (j9 >> 32);
        int i10 = (int) (j9 & 4294967295L);
        final androidx.compose.ui.layout.V vC = g3.C(com.bumptech.glide.d.C(i3, i10));
        ?? r3 = this.f9342y;
        kotlin.jvm.internal.h.d(r3);
        return j.S(i3, i10, r3, new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                U.d(u3, vC, 0, 0);
            }
        });
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        Function1 function1 = this.f9331A;
        if (function1 == null) {
            function1 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(List<z> list) {
                    z zVar;
                    z zVar2 = this.this$0.O0().f9294n;
                    if (zVar2 != null) {
                        y yVar = zVar2.f12468a;
                        zVar = new z(new y(yVar.f12460a, B.e(this.this$0.f9334o, C0737u.f11263f, 0L, null, null, null, 0L, null, 0, 0L, 16777214), yVar.c, yVar.f12462d, yVar.f12463e, yVar.f12464f, yVar.f12465g, yVar.f12466h, yVar.f12467i, yVar.j), zVar2.f12469b, zVar2.c);
                        list.add(zVar);
                    } else {
                        zVar = null;
                    }
                    return Boolean.valueOf(zVar != null);
                }
            };
            this.f9331A = function1;
        }
        t.r(vVar, this.f9333n);
        k kVarQ0 = Q0();
        if (kVarQ0 != null) {
            androidx.compose.ui.text.f fVar = kVarQ0.f9329b;
            u uVar = r.f12160v;
            kotlin.reflect.y[] yVarArr = t.f12164a;
            kotlin.reflect.y yVar = yVarArr[12];
            uVar.a(vVar, fVar);
            boolean z10 = kVarQ0.c;
            u uVar2 = r.w;
            kotlin.reflect.y yVar2 = yVarArr[13];
            uVar2.a(vVar, Boolean.valueOf(z10));
        }
        Function1 function2 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.f fVar2) {
                l lVar = this.this$0;
                k kVarQ1 = lVar.Q0();
                if (kVarQ1 == null) {
                    k kVar = new k(lVar.f9333n, fVar2);
                    d dVar = new d(fVar2, lVar.f9334o, lVar.f9335p, lVar.f9337r, lVar.f9338s, lVar.f9339t, lVar.f9340u, lVar.f9341v);
                    dVar.c(lVar.O0().k);
                    kVar.f9330d = dVar;
                    lVar.f9332B.setValue(kVar);
                } else if (!kotlin.jvm.internal.h.b(fVar2, kVarQ1.f9329b)) {
                    kVarQ1.f9329b = fVar2;
                    d dVar2 = kVarQ1.f9330d;
                    if (dVar2 != null) {
                        B b10 = lVar.f9334o;
                        androidx.compose.ui.text.font.j jVar = lVar.f9335p;
                        int i3 = lVar.f9337r;
                        boolean z11 = lVar.f9338s;
                        int i10 = lVar.f9339t;
                        int i11 = lVar.f9340u;
                        List list = lVar.f9341v;
                        dVar2.f9284a = fVar2;
                        dVar2.f9285b = b10;
                        dVar2.c = jVar;
                        dVar2.f9286d = i3;
                        dVar2.f9287e = z11;
                        dVar2.f9288f = i10;
                        dVar2.f9289g = i11;
                        dVar2.f9290h = list;
                        dVar2.f9292l = null;
                        dVar2.f9294n = null;
                        dVar2.f9296p = -1;
                        dVar2.f9295o = -1;
                    }
                }
                E.u(this.this$0);
                return Boolean.TRUE;
            }
        };
        u uVar3 = androidx.compose.ui.semantics.j.f12113i;
        androidx.compose.ui.semantics.a aVar = new androidx.compose.ui.semantics.a(null, function2);
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
        kVar.d(uVar3, aVar);
        kVar.d(androidx.compose.ui.semantics.j.j, new androidx.compose.ui.semantics.a(null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            public final Boolean invoke(boolean z11) {
                if (this.this$0.Q0() == null) {
                    return Boolean.FALSE;
                }
                k kVarQ1 = this.this$0.Q0();
                if (kVarQ1 != null) {
                    kVarQ1.c = z11;
                }
                E.u(this.this$0);
                E.t(this.this$0);
                E.s(this.this$0);
                return Boolean.TRUE;
            }
        }));
        kVar.d(androidx.compose.ui.semantics.j.k, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                this.this$0.f9332B.setValue(null);
                E.u(this.this$0);
                E.t(this.this$0);
                E.s(this.this$0);
                return Boolean.TRUE;
            }
        }));
        t.f(vVar, function1);
    }
}
