package androidx.compose.ui.focus;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.U;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.a0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.m0;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends androidx.compose.ui.o implements InterfaceC0777i, a0, androidx.compose.ui.modifier.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11096n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11097o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FocusStateImpl f11098p = FocusStateImpl.Inactive;

    @Override // androidx.compose.ui.o
    public final void H0() {
        int i3 = v.f11095a[O0().ordinal()];
        if (i3 == 1 || i3 == 2) {
            ((l) ((androidx.compose.ui.platform.r) E.A(this)).getFocusOwner()).b(true, true);
            return;
        }
        if (i3 != 3) {
            if (i3 != 4) {
                return;
            }
            Q0();
            return;
        }
        Q0();
        Z1.p pVarF = AbstractC0716a.F(this);
        try {
            if (pVarF.f6472b) {
                Z1.p.b(pVarF);
            }
            pVarF.f6472b = true;
            R0(FocusStateImpl.Inactive);
        } finally {
            Z1.p.c(pVarF);
        }
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        FocusStateImpl focusStateImplO0 = O0();
        P0();
        if (focusStateImplO0 != O0()) {
            AbstractC0716a.B(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final n M0() {
        U u3;
        n nVar = new n();
        nVar.f11083a = true;
        p pVar = p.f11091b;
        nVar.f11084b = pVar;
        nVar.c = pVar;
        nVar.f11085d = pVar;
        nVar.f11086e = pVar;
        nVar.f11087f = pVar;
        nVar.f11088g = pVar;
        nVar.f11089h = pVar;
        nVar.f11090i = pVar;
        nVar.j = new Function1() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$enter$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m295invoke3ESFkO8(((c) obj).f11069a);
            }

            /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
            public final p m295invoke3ESFkO8(int i3) {
                p pVar2 = p.f11091b;
                return p.f11091b;
            }
        };
        nVar.k = new Function1() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$exit$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m296invoke3ESFkO8(((c) obj).f11069a);
            }

            /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
            public final p m296invoke3ESFkO8(int i3) {
                p pVar2 = p.f11091b;
                return p.f11091b;
            }
        };
        androidx.compose.ui.o oVar = this.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.node.B bZ = E.z(this);
        androidx.compose.ui.o oVar2 = oVar;
        loop0: while (bZ != null) {
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 3072) != 0) {
                while (oVar2 != null) {
                    int i3 = oVar2.c;
                    if ((i3 & 3072) != 0) {
                        if (oVar2 != oVar && (i3 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i3 & 2048) != 0) {
                            ?? E6 = oVar2;
                            ?? dVar = 0;
                            while (E6 != 0) {
                                if (E6 instanceof o) {
                                    ((o) E6).T(nVar);
                                } else if ((E6.c & 2048) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                    int i10 = 0;
                                    while (oVar3 != null) {
                                        if ((oVar3.c & 2048) != 0) {
                                            i10++;
                                            if (i10 == 1) {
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
                                    if (i10 == 1) {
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
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
        return nVar;
    }

    public final FocusStateImpl O0() {
        FocusStateImpl focusStateImpl;
        androidx.compose.ui.node.B b10;
        f0 f0Var;
        i focusOwner;
        Y y6 = this.f11757a.f11763h;
        Z1.p pVar = (y6 == null || (b10 = y6.f11682i) == null || (f0Var = b10.j) == null || (focusOwner = ((androidx.compose.ui.platform.r) f0Var).getFocusOwner()) == null) ? null : ((l) focusOwner).c;
        return (pVar == null || (focusStateImpl = (FocusStateImpl) ((LinkedHashMap) pVar.c).get(this)) == null) ? this.f11098p : focusStateImpl;
    }

    public final void P0() {
        int i3 = v.f11095a[O0().ordinal()];
        if (i3 == 1 || i3 == 2) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            E.x(this, new p051dc.a() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m299invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.n] */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m299invoke() {
                    ref$ObjectRef.element = this.M0();
                }
            });
            T t3 = ref$ObjectRef.element;
            if (t3 == 0) {
                kotlin.jvm.internal.h.n("focusProperties");
                throw null;
            }
            if (((m) t3).b()) {
                return;
            }
            ((l) ((androidx.compose.ui.platform.r) E.A(this)).getFocusOwner()).b(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void Q0() {
        U u3;
        ?? E6 = this.f11757a;
        ?? dVar = 0;
        while (true) {
            int i3 = 0;
            if (E6 == 0) {
                break;
            }
            if (E6 instanceof d) {
                AbstractC0716a.q((d) E6);
            } else if ((E6.c & 4096) != 0 && (E6 instanceof AbstractC0779k)) {
                androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                while (oVar != null) {
                    if ((oVar.c & 4096) != 0) {
                        i3++;
                        if (i3 == 1) {
                            E6 = E6;
                            dVar = dVar;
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
                    } else {
                        E6 = E6;
                        dVar = dVar;
                    }
                    oVar = oVar.f11761f;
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
        androidx.compose.ui.o oVar2 = this.f11757a;
        if (!oVar2.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar3 = oVar2.f11760e;
        androidx.compose.ui.node.B bZ = E.z(this);
        while (bZ != null) {
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 5120) != 0) {
                while (oVar3 != null) {
                    int i10 = oVar3.c;
                    if ((i10 & 5120) != 0 && (i10 & 1024) == 0 && oVar3.f11766m) {
                        ?? E10 = oVar3;
                        ?? dVar2 = 0;
                        while (E10 != 0) {
                            if (E10 instanceof d) {
                                AbstractC0716a.q((d) E10);
                            } else if ((E10.c & 4096) != 0 && (E10 instanceof AbstractC0779k)) {
                                androidx.compose.ui.o oVar4 = ((AbstractC0779k) E10).f11733o;
                                int i11 = 0;
                                while (oVar4 != null) {
                                    if ((oVar4.c & 4096) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            E10 = E10;
                                            dVar2 = dVar2;
                                            dVar2 = dVar2;
                                            E10 = oVar4;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (E10 != 0) {
                                                dVar2.b(E10);
                                                E10 = 0;
                                            }
                                            dVar2.b(oVar4);
                                        }
                                    } else {
                                        E10 = E10;
                                        dVar2 = dVar2;
                                    }
                                    oVar4 = oVar4.f11761f;
                                    E10 = E10;
                                    dVar2 = dVar2;
                                }
                                if (i11 == 1) {
                                    E10 = E10;
                                    dVar2 = dVar2;
                                } else {
                                    E10 = E10;
                                    dVar2 = dVar2;
                                }
                            }
                            E10 = E.e(dVar2);
                        }
                    }
                    oVar3 = oVar3.f11760e;
                }
            }
            bZ = bZ.p();
            oVar3 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
    }

    public final void R0(FocusStateImpl focusStateImpl) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) AbstractC0716a.F(this).c;
        if (focusStateImpl == null) {
            throw new IllegalStateException("requires a non-null focus state");
        }
        linkedHashMap.put(this, focusStateImpl);
    }
}
