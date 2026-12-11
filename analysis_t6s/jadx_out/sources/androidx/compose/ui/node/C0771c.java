package androidx.compose.ui.node;

import androidx.compose.animation.C0403i;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.layout.InterfaceC0761s;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.compose.ui.node.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0771c extends androidx.compose.ui.o implements InterfaceC0788u, InterfaceC0781m, l0, j0, androidx.compose.ui.modifier.e, androidx.compose.ui.modifier.g, i0, InterfaceC0787t, InterfaceC0782n, androidx.compose.ui.focus.d, androidx.compose.ui.focus.o, androidx.compose.ui.focus.q, g0, androidx.compose.ui.draw.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.n f11708n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.ui.modifier.a f11709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashSet f11710p;

    @Override // androidx.compose.ui.node.i0
    public final Object A0(Object obj) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (C0403i) nVar;
    }

    @Override // androidx.compose.ui.node.j0
    public final void B() {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.u) nVar).f11439d.getClass();
    }

    @Override // androidx.compose.ui.modifier.e
    public final p195p6.a C() {
        androidx.compose.ui.modifier.a aVar = this.f11709o;
        return aVar != null ? aVar : androidx.compose.ui.modifier.b.f11534e;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        M0(true);
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        O0();
    }

    @Override // androidx.compose.ui.focus.d
    public final void H(FocusStateImpl focusStateImpl) {
        throw new IllegalStateException("onFocusEvent called on wrong node");
    }

    public final void M0(boolean z10) {
        if (!this.f11766m) {
            throw new IllegalStateException("initializeModifier called on unattached node");
        }
        androidx.compose.ui.n nVar = this.f11708n;
        if ((this.c & 32) != 0) {
            if (nVar instanceof androidx.compose.ui.modifier.c) {
                p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$2
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m310invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m310invoke() {
                        this.this$0.P0();
                    }
                };
                androidx.compose.runtime.collection.d dVar = ((androidx.compose.ui.platform.r) E.A(this)).f12032n0;
                if (!dVar.g(aVar)) {
                    dVar.b(aVar);
                }
            }
            if (nVar instanceof androidx.compose.ui.modifier.f) {
                androidx.compose.ui.modifier.f fVar = (androidx.compose.ui.modifier.f) nVar;
                androidx.compose.ui.modifier.a aVar2 = this.f11709o;
                if (aVar2 == null || !aVar2.k(fVar.getKey())) {
                    androidx.compose.ui.modifier.a aVar3 = new androidx.compose.ui.modifier.a();
                    aVar3.f11533e = fVar;
                    this.f11709o = aVar3;
                    if (AbstractC0773e.a(this)) {
                        androidx.compose.ui.modifier.d modifierLocalManager = ((androidx.compose.ui.platform.r) E.A(this)).getModifierLocalManager();
                        androidx.compose.ui.modifier.h key = fVar.getKey();
                        modifierLocalManager.f11536b.b(this);
                        modifierLocalManager.c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar2.f11533e = fVar;
                    androidx.compose.ui.modifier.d modifierLocalManager2 = ((androidx.compose.ui.platform.r) E.A(this)).getModifierLocalManager();
                    androidx.compose.ui.modifier.h key2 = fVar.getKey();
                    modifierLocalManager2.f11536b.b(this);
                    modifierLocalManager2.c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.c & 4) != 0 && !z10) {
            E.y(this, 2).T0();
        }
        if ((this.c & 2) != 0) {
            if (AbstractC0773e.a(this)) {
                Y y6 = this.f11763h;
                kotlin.jvm.internal.h.d(y6);
                ((C0790w) y6).f11754I = this;
                d0 d0Var = y6.f11681A;
                if (d0Var != null) {
                    d0Var.invalidate();
                }
            }
            if (!z10) {
                E.y(this, 2).T0();
                E.z(this).x();
            }
        }
        if (nVar instanceof androidx.compose.foundation.lazy.q) {
            androidx.compose.foundation.lazy.q qVar = (androidx.compose.foundation.lazy.q) nVar;
            B bZ = E.z(this);
            switch (qVar.f9002a) {
                case 0:
                    ((androidx.compose.foundation.lazy.r) qVar.f9003b).f9015n = bZ;
                    break;
                case 1:
                    ((androidx.compose.foundation.lazy.grid.A) qVar.f9003b).f8811l = bZ;
                    break;
                case 2:
                    ((androidx.compose.foundation.lazy.staggeredgrid.r) qVar.f9003b).f9058f = bZ;
                    break;
                default:
                    ((androidx.compose.foundation.pager.o) qVar.f9003b).x.setValue(bZ);
                    break;
            }
        }
        if ((this.c & 128) != 0 && (nVar instanceof androidx.compose.ui.layout.Q) && AbstractC0773e.a(this)) {
            E.z(this).x();
        }
        if ((this.c & 256) != 0 && (nVar instanceof androidx.compose.ui.layout.O) && AbstractC0773e.a(this)) {
            E.z(this).x();
        }
        int i3 = this.c;
        if ((i3 & 16) != 0 && (nVar instanceof androidx.compose.ui.input.pointer.u)) {
            ((androidx.compose.ui.input.pointer.u) nVar).f11439d.f11435a = this.f11763h;
        }
        if ((i3 & 8) != 0) {
            ((androidx.compose.ui.platform.r) E.A(this)).x();
        }
    }

    public final void O0() {
        if (!this.f11766m) {
            throw new IllegalStateException("unInitializeModifier called on unattached node");
        }
        androidx.compose.ui.n nVar = this.f11708n;
        if ((this.c & 32) != 0) {
            if (nVar instanceof androidx.compose.ui.modifier.f) {
                androidx.compose.ui.modifier.d modifierLocalManager = ((androidx.compose.ui.platform.r) E.A(this)).getModifierLocalManager();
                androidx.compose.ui.modifier.h key = ((androidx.compose.ui.modifier.f) nVar).getKey();
                modifierLocalManager.f11537d.b(E.z(this));
                modifierLocalManager.f11538e.b(key);
                modifierLocalManager.a();
            }
            if (nVar instanceof androidx.compose.ui.modifier.c) {
                ((androidx.compose.ui.modifier.c) nVar).p0(AbstractC0773e.f11714a);
            }
        }
        if ((this.c & 8) != 0) {
            ((androidx.compose.ui.platform.r) E.A(this)).x();
        }
    }

    public final void P0() {
        if (this.f11766m) {
            this.f11710p.clear();
            ((androidx.compose.ui.platform.r) E.A(this)).getSnapshotObserver().b(this, AbstractC0773e.c, new p051dc.a() { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m312invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m312invoke() {
                    androidx.compose.ui.n nVar = this.this$0.f11708n;
                    kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                    ((androidx.compose.ui.modifier.c) nVar).p0(this.this$0);
                }
            });
        }
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return this.f11766m;
    }

    @Override // androidx.compose.ui.focus.o
    public final void T(androidx.compose.ui.focus.m mVar) {
        throw new IllegalStateException("applyFocusProperties called on wrong node");
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.u) nVar).f11439d.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.o] */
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
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // androidx.compose.ui.modifier.e, androidx.compose.ui.modifier.g
    public final Object a(androidx.compose.ui.modifier.h hVar) {
        U u3;
        this.f11710p.add(hVar);
        androidx.compose.ui.o oVar = this.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar2 = oVar.f11760e;
        B bZ = E.z(this);
        while (bZ != null) {
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 32) != 0) {
                while (oVar2 != null) {
                    if ((oVar2.c & 32) != 0) {
                        ?? E6 = oVar2;
                        ?? dVar = 0;
                        while (E6 != 0) {
                            if (E6 instanceof androidx.compose.ui.modifier.e) {
                                androidx.compose.ui.modifier.e eVar = (androidx.compose.ui.modifier.e) E6;
                                if (eVar.C().k(hVar)) {
                                    return eVar.C().r(hVar);
                                }
                            } else if ((E6.c & 32) != 0 && (E6 instanceof AbstractC0779k)) {
                                androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                int i3 = 0;
                                E6 = E6;
                                dVar = dVar;
                                while (oVar3 != null) {
                                    if ((oVar3.c & 32) != 0) {
                                        i3++;
                                        if (i3 == 1) {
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
                                    }
                                    oVar3 = oVar3.f11761f;
                                    E6 = E6;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            E6 = E.e(dVar);
                        }
                    }
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
        return hVar.f11540a.invoke();
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void a0() {
        E.s(this);
    }

    @Override // androidx.compose.ui.draw.a
    public final T.b b() {
        return E.z(this).f11572s;
    }

    @Override // androidx.compose.ui.draw.a
    public final long c() {
        return F0.a.g0(E.y(this, 128).c);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0761s) nVar).d(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.draw.a
    public final LayoutDirection getLayoutDirection() {
        return E.z(this).f11573t;
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void h(long j) {
        androidx.compose.ui.n nVar = this.f11708n;
        if (nVar instanceof androidx.compose.ui.layout.Q) {
            androidx.compose.ui.layout.Q q3 = (androidx.compose.ui.layout.Q) nVar;
            if (T.k.a(q3.f11481d, j)) {
                return;
            }
            q3.c.invoke(new T.k(j));
            q3.f11481d = j;
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((androidx.compose.ui.draw.e) nVar).k(d10);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0761s) nVar).p(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0761s) nVar).r(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0761s) nVar).s(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC0761s) nVar).t(j, g3, j2);
    }

    public final String toString() {
        return this.f11708n.toString();
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(Y y6) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((androidx.compose.ui.layout.O) nVar).u(y6);
    }

    @Override // androidx.compose.ui.node.j0
    public final boolean u0() {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.u) nVar).f11439d.getClass();
        return true;
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        androidx.compose.ui.semantics.k kVarN0 = ((androidx.compose.ui.semantics.m) nVar).N0();
        kotlin.jvm.internal.h.e(vVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
        LinkedHashMap linkedHashMap = kVar.f12126a;
        if (kVarN0.f12127b) {
            kVar.f12127b = true;
        }
        if (kVarN0.c) {
            kVar.c = true;
        }
        for (Map.Entry entry : kVarN0.f12126a.entrySet()) {
            androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(uVar)) {
                linkedHashMap.put(uVar, value);
            } else if (value instanceof androidx.compose.ui.semantics.a) {
                Object obj = linkedHashMap.get(uVar);
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) obj;
                String str = aVar.f12090a;
                if (str == null) {
                    str = ((androidx.compose.ui.semantics.a) value).f12090a;
                }
                kotlin.a aVar2 = aVar.f12091b;
                if (aVar2 == null) {
                    aVar2 = ((androidx.compose.ui.semantics.a) value).f12091b;
                }
                linkedHashMap.put(uVar, new androidx.compose.ui.semantics.a(str, aVar2));
            }
        }
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        androidx.compose.ui.n nVar = this.f11708n;
        kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.u) nVar).f11439d.c(hVar, pointerEventPass);
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void q(InterfaceC0759p interfaceC0759p) {
    }
}
