package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.G;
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
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.C0846b;
import androidx.compose.ui.text.android.t;
import androidx.compose.ui.text.v;
import androidx.compose.ui.text.y;
import androidx.compose.ui.text.z;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends o implements InterfaceC0788u, InterfaceC0781m, l0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B f9348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.ui.text.font.j f9349p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9352s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9353t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Map f9354u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f9355v;
    public Function1 w;
    public final C0682i0 x = C0663c.J(null, T.f10671f);

    public n(String str, B b10, androidx.compose.ui.text.font.j jVar, int i3, boolean z10, int i10, int i11) {
        this.f9347n = str;
        this.f9348o = b10;
        this.f9349p = jVar;
        this.f9350q = i3;
        this.f9351r = z10;
        this.f9352s = i10;
        this.f9353t = i11;
    }

    public final e M0() {
        if (this.f9355v == null) {
            this.f9355v = new e(this.f9347n, this.f9348o, this.f9349p, this.f9350q, this.f9351r, this.f9352s, this.f9353t);
        }
        e eVar = this.f9355v;
        kotlin.jvm.internal.h.d(eVar);
        return eVar;
    }

    public final e O0(J j) {
        e eVar;
        m mVarP0 = P0();
        if (mVarP0 != null && mVarP0.c && (eVar = mVarP0.f9346d) != null) {
            eVar.c(j);
            return eVar;
        }
        e eVarM0 = M0();
        eVarM0.c(j);
        return eVarM0;
    }

    public final m P0() {
        return (m) this.x.getValue();
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return AbstractC0498e.m(O0(l3).d(l3.getLayoutDirection()).c());
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        if (this.f11766m) {
            C0846b c0846b = M0().j;
            if (c0846b == null) {
                throw new IllegalArgumentException("no paragraph");
            }
            InterfaceC0735s interfaceC0735sB0 = d10.f11578a.f2093b.B0();
            boolean z10 = M0().k;
            if (z10) {
                F.d dVarC = p000a.b.c(F.c.f1550b, com.bumptech.glide.d.a((int) (M0().f9305l >> 32), (int) (M0().f9305l & 4294967295L)));
                interfaceC0735sB0.m();
                InterfaceC0735s.d(interfaceC0735sB0, dVarC);
            }
            try {
                v vVar = this.f9348o.f12170a;
                androidx.compose.ui.text.style.i iVar = vVar.f12452m;
                if (iVar == null) {
                    iVar = androidx.compose.ui.text.style.i.f12414b;
                }
                androidx.compose.ui.text.style.i iVar2 = iVar;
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
                    c0846b.f(interfaceC0735sB0, abstractC0734qD, this.f9348o.f12170a.f12443a.a(), v8, iVar2, fVar2);
                } else {
                    long jB = C0737u.f11263f;
                    if (jB == jB) {
                        jB = this.f9348o.b() != jB ? this.f9348o.b() : C0737u.f11260b;
                    }
                    c0846b.e(interfaceC0735sB0, jB, v8, iVar2, fVar2);
                }
            } finally {
                if (z10) {
                    interfaceC0735sB0.h();
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return O0(l3).a(i3, l3.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return AbstractC0498e.m(O0(l3).d(l3.getLayoutDirection()).b());
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return O0(l3).a(i3, l3.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        long jA;
        boolean z10;
        androidx.compose.ui.text.m mVar;
        e eVarO0 = O0(j);
        LayoutDirection layoutDirection = j.getLayoutDirection();
        if (eVarO0.f9302g > 1) {
            b bVar = eVarO0.f9306m;
            B b10 = eVarO0.f9298b;
            T.b bVar2 = eVarO0.f9304i;
            kotlin.jvm.internal.h.d(bVar2);
            b bVarT = com.bumptech.glide.e.t(bVar, layoutDirection, b10, bVar2, eVarO0.c);
            eVarO0.f9306m = bVarT;
            jA = bVarT.a(eVarO0.f9302g, j2);
        } else {
            jA = j2;
        }
        C0846b c0846b = eVarO0.j;
        if (c0846b == null || (mVar = eVarO0.f9307n) == null || mVar.a() || layoutDirection != eVarO0.f9308o || (!T.a.c(jA, eVarO0.f9309p) && (T.a.i(jA) != T.a.i(eVarO0.f9309p) || T.a.h(jA) < c0846b.b() || c0846b.f12224d.f12210b))) {
            C0846b c0846bB = eVarO0.b(jA, layoutDirection);
            eVarO0.f9309p = jA;
            long jK = kotlin.reflect.full.a.k(jA, F0.a.a(AbstractC0498e.m(c0846bB.c()), AbstractC0498e.m(c0846bB.b())));
            eVarO0.f9305l = jK;
            eVarO0.k = eVarO0.f9299d != 3 && (((float) ((int) (jK >> 32))) < c0846bB.c() || ((float) ((int) (jK & 4294967295L))) < c0846bB.b());
            eVarO0.j = c0846bB;
            z10 = true;
        } else {
            if (!T.a.c(jA, eVarO0.f9309p)) {
                C0846b c0846b2 = eVarO0.j;
                kotlin.jvm.internal.h.d(c0846b2);
                long jK2 = kotlin.reflect.full.a.k(jA, F0.a.a(AbstractC0498e.m(Math.min(c0846b2.f12222a.f12382i.b(), c0846b2.c())), AbstractC0498e.m(c0846b2.b())));
                eVarO0.f9305l = jK2;
                eVarO0.k = eVarO0.f9299d != 3 && (((float) ((int) (jK2 >> 32))) < c0846b2.c() || ((float) ((int) (jK2 & 4294967295L))) < c0846b2.b());
                eVarO0.f9309p = jA;
            }
            z10 = false;
        }
        androidx.compose.ui.text.m mVar2 = eVarO0.f9307n;
        if (mVar2 != null) {
            mVar2.a();
        }
        C0846b c0846b3 = eVarO0.j;
        kotlin.jvm.internal.h.d(c0846b3);
        t tVar = c0846b3.f12224d;
        long j3 = eVarO0.f9305l;
        if (z10) {
            E.y(this, 2).T0();
            Map linkedHashMap = this.f9354u;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC0745b.f11493a, Integer.valueOf(p078fc.b.X(tVar.c(0))));
            linkedHashMap.put(AbstractC0745b.f11494b, Integer.valueOf(p078fc.b.X(tVar.c(tVar.f12211d - 1))));
            this.f9354u = linkedHashMap;
        }
        int i3 = (int) (j3 >> 32);
        int i10 = (int) (j3 & 4294967295L);
        final androidx.compose.ui.layout.V vC = g3.C(com.bumptech.glide.d.C(i3, i10));
        Map map = this.f9354u;
        kotlin.jvm.internal.h.d(map);
        return j.S(i3, i10, map, new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$measure$1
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
        Function1 function1 = this.w;
        if (function1 == null) {
            function1 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
                {
                    super(1);
                }

                /* JADX WARN: Code duplicated, block: B:4:0x0027  */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(List<z> list) {
                    T.b bVar;
                    z zVar;
                    e eVarM0 = this.this$0.M0();
                    B bE = B.e(this.this$0.f9348o, C0737u.f11263f, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                    LayoutDirection layoutDirection = eVarM0.f9308o;
                    z zVar2 = null;
                    if (layoutDirection == null || (bVar = eVarM0.f9304i) == null) {
                        zVar = null;
                    } else {
                        androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(6, eVarM0.f9297a, null);
                        if (eVarM0.j == null || eVarM0.f9307n == null) {
                            zVar = null;
                        } else {
                            long jB = T.a.b(0, eVarM0.f9309p, 0, 0, 0, 10);
                            EmptyList emptyList = EmptyList.INSTANCE;
                            int i3 = eVarM0.f9301f;
                            boolean z10 = eVarM0.f9300e;
                            int i10 = eVarM0.f9299d;
                            androidx.compose.ui.text.font.j jVar = eVarM0.c;
                            zVar = new z(new y(fVar, bE, emptyList, i3, z10, i10, bVar, layoutDirection, jVar, jB), new androidx.compose.ui.text.i(new androidx.compose.ui.text.j(fVar, bE, emptyList, bVar, jVar), jB, eVarM0.f9301f, eVarM0.f9299d == 2), eVarM0.f9305l);
                        }
                    }
                    if (zVar != null) {
                        list.add(zVar);
                        zVar2 = zVar;
                    }
                    return Boolean.valueOf(zVar2 != null);
                }
            };
            this.w = function1;
        }
        androidx.compose.ui.semantics.t.r(vVar, new androidx.compose.ui.text.f(6, this.f9347n, null));
        m mVarP0 = P0();
        if (mVarP0 != null) {
            boolean z10 = mVarP0.c;
            u uVar = r.w;
            kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
            kotlin.reflect.y yVar = yVarArr[13];
            uVar.a(vVar, Boolean.valueOf(z10));
            androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(6, mVarP0.f9345b, null);
            u uVar2 = r.f12160v;
            kotlin.reflect.y yVar2 = yVarArr[12];
            uVar2.a(vVar, fVar);
        }
        Function1 function2 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.f fVar2) {
                n nVar = this.this$0;
                String str = fVar2.f12237a;
                m mVarP1 = nVar.P0();
                if (mVarP1 == null) {
                    m mVar = new m(nVar.f9347n, str);
                    e eVar = new e(str, nVar.f9348o, nVar.f9349p, nVar.f9350q, nVar.f9351r, nVar.f9352s, nVar.f9353t);
                    eVar.c(nVar.M0().f9304i);
                    mVar.f9346d = eVar;
                    nVar.x.setValue(mVar);
                } else if (!kotlin.jvm.internal.h.b(str, mVarP1.f9345b)) {
                    mVarP1.f9345b = str;
                    e eVar2 = mVarP1.f9346d;
                    if (eVar2 != null) {
                        B b10 = nVar.f9348o;
                        androidx.compose.ui.text.font.j jVar = nVar.f9349p;
                        int i3 = nVar.f9350q;
                        boolean z11 = nVar.f9351r;
                        int i10 = nVar.f9352s;
                        int i11 = nVar.f9353t;
                        eVar2.f9297a = str;
                        eVar2.f9298b = b10;
                        eVar2.c = jVar;
                        eVar2.f9299d = i3;
                        eVar2.f9300e = z11;
                        eVar2.f9301f = i10;
                        eVar2.f9302g = i11;
                        eVar2.j = null;
                        eVar2.f9307n = null;
                        eVar2.f9308o = null;
                        eVar2.f9310q = -1;
                        eVar2.f9311r = -1;
                        eVar2.f9309p = p192p2.d.c(0, 0);
                        eVar2.f9305l = F0.a.a(0, 0);
                        eVar2.k = false;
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
        kVar.d(androidx.compose.ui.semantics.j.j, new androidx.compose.ui.semantics.a(null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            public final Boolean invoke(boolean z11) {
                if (this.this$0.P0() == null) {
                    return Boolean.FALSE;
                }
                m mVarP1 = this.this$0.P0();
                if (mVarP1 != null) {
                    mVarP1.c = z11;
                }
                E.u(this.this$0);
                E.t(this.this$0);
                E.s(this.this$0);
                return Boolean.TRUE;
            }
        }));
        kVar.d(androidx.compose.ui.semantics.j.k, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                this.this$0.x.setValue(null);
                E.u(this.this$0);
                E.t(this.this$0);
                E.s(this.this$0);
                return Boolean.TRUE;
            }
        }));
        androidx.compose.ui.semantics.t.f(vVar, function1);
    }
}
