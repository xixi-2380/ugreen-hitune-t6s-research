package androidx.compose.ui.node;

import androidx.compose.animation.C0403i;
import androidx.compose.runtime.AbstractC0696p0;
import androidx.compose.runtime.C0663c;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.layout.AbstractC0744a;
import androidx.compose.ui.layout.C0753j;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.layout.InterfaceC0761s;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T.c f11580a = new T.c(1.0f, 1.0f);

    public static final f0 A(InterfaceC0778j interfaceC0778j) {
        f0 f0Var = z(interfaceC0778j).j;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalStateException("This node does not have an owner.");
    }

    public static final f0 B(B b10) {
        f0 f0Var = b10.j;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.o] */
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
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void C(androidx.compose.ui.input.pointer.i iVar, Function1 function1) {
        U u3;
        androidx.compose.ui.o oVar = iVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar2 = oVar.f11760e;
        B bZ = z(iVar);
        while (bZ != null) {
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 262144) != 0) {
                while (oVar2 != null) {
                    if ((oVar2.c & 262144) != 0) {
                        ?? E6 = oVar2;
                        ?? dVar = 0;
                        while (E6 != 0) {
                            boolean zBooleanValue = true;
                            if (E6 instanceof n0) {
                                n0 n0Var = (n0) E6;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(n0Var.e()) && androidx.compose.ui.a.a(iVar, n0Var)) {
                                    zBooleanValue = ((Boolean) function1.invoke(n0Var)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((E6.c & 262144) != 0) && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                    int i3 = 0;
                                    while (oVar3 != null) {
                                        if ((oVar3.c & 262144) != 0) {
                                            E6 = E6;
                                            dVar = dVar;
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
                            }
                            E6 = e(dVar);
                        }
                    }
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void D(androidx.compose.ui.draganddrop.f fVar, Function1 function1) {
        androidx.compose.ui.o oVar = fVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            b(dVar, oVar);
        } else {
            dVar.b(oVar2);
        }
        while (dVar.k()) {
            ?? E6 = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
            if ((E6.f11759d & 262144) == 0) {
                b(dVar, E6);
            } else {
                while (E6 != 0) {
                    if ((E6.c & 262144) != 0) {
                        ?? dVar2 = 0;
                        while (E6 != 0) {
                            if (E6 instanceof n0) {
                                n0 n0Var = (n0) E6;
                                if (!((androidx.compose.ui.draganddrop.e.f11032a.equals(n0Var.e()) && androidx.compose.ui.a.a(fVar, n0Var)) ? ((Boolean) function1.invoke(n0Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((E6.c & 262144) != 0) && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                    int i3 = 0;
                                    while (oVar3 != null) {
                                        if ((oVar3.c & 262144) != 0) {
                                            E6 = E6;
                                            dVar2 = dVar2;
                                            i3++;
                                            if (i3 == 1) {
                                                E6 = E6;
                                                dVar2 = dVar2;
                                                dVar2 = dVar2;
                                                E6 = oVar3;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar2.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar2.b(oVar3);
                                            }
                                        } else {
                                            E6 = E6;
                                            dVar2 = dVar2;
                                            E6 = E6;
                                            dVar2 = dVar2;
                                        }
                                        oVar3 = oVar3.f11761f;
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    }
                                    if (i3 == 1) {
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    } else {
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    }
                                }
                            }
                            E6 = e(dVar2);
                        }
                        break;
                    }
                    E6 = E6.f11761f;
                }
            }
        }
    }

    public static final long a(float f10, boolean z10) {
        return ((z10 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f10)) << 32);
    }

    public static final void b(androidx.compose.runtime.collection.d dVar, androidx.compose.ui.o oVar) {
        androidx.compose.runtime.collection.d dVarS = z(oVar).s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            int i10 = i3 - 1;
            Object[] objArr = dVarS.f10719a;
            do {
                dVar.b((androidx.compose.ui.o) ((B) objArr[i10]).f11577z.f11669f);
                i10--;
            } while (i10 >= 0);
        }
    }

    public static final int c(L l3, AbstractC0744a abstractC0744a) {
        long j;
        L lP0 = l3.p0();
        if (lP0 == null) {
            throw new IllegalStateException(("Child of " + l3 + " cannot be null when calculating alignment line").toString());
        }
        if (l3.x0().a().containsKey(abstractC0744a)) {
            Integer num = (Integer) l3.x0().a().get(abstractC0744a);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iP = lP0.P(abstractC0744a);
            if (iP != Integer.MIN_VALUE) {
                lP0.f11642f = true;
                l3.f11643g = true;
                l3.B0();
                lP0.f11642f = false;
                l3.f11643g = false;
                if (abstractC0744a instanceof C0753j) {
                    long jY0 = lP0.y0();
                    int i3 = T.i.c;
                    j = jY0 & 4294967295L;
                } else {
                    long jY1 = lP0.y0();
                    int i10 = T.i.c;
                    j = jY1 >> 32;
                }
                return iP + ((int) j);
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final androidx.compose.ui.o d(InterfaceC0778j interfaceC0778j, int i3) {
        androidx.compose.ui.o oVar = ((androidx.compose.ui.o) interfaceC0778j).f11757a.f11761f;
        if (oVar == null || (oVar.f11759d & i3) == 0) {
            return null;
        }
        while (oVar != null) {
            int i10 = oVar.c;
            if ((i10 & 2) != 0) {
                return null;
            }
            if ((i10 & i3) != 0) {
                return oVar;
            }
            oVar = oVar.f11761f;
        }
        return null;
    }

    public static final androidx.compose.ui.o e(androidx.compose.runtime.collection.d dVar) {
        if (dVar == null || dVar.j()) {
            return null;
        }
        return (androidx.compose.ui.o) dVar.m(dVar.c - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0788u f(androidx.compose.ui.o oVar) {
        if ((oVar.c & 2) != 0) {
            if (oVar instanceof InterfaceC0788u) {
                return (InterfaceC0788u) oVar;
            }
            if (oVar instanceof AbstractC0779k) {
                androidx.compose.ui.o oVar2 = ((AbstractC0779k) oVar).f11733o;
                while (oVar2 != 0) {
                    if (oVar2 instanceof InterfaceC0788u) {
                        return (InterfaceC0788u) oVar2;
                    }
                    oVar2 = (!(oVar2 instanceof AbstractC0779k) || (oVar2.c & 2) == 0) ? oVar2.f11761f : ((AbstractC0779k) oVar2).f11733o;
                }
            }
        }
        return null;
    }

    public static final void g(androidx.compose.ui.o oVar) {
        if (!oVar.f11766m) {
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        h(oVar, -1, 1);
    }

    public static final void h(androidx.compose.ui.o oVar, int i3, int i10) {
        if (!(oVar instanceof AbstractC0779k)) {
            i(oVar, i3 & oVar.c, i10);
            return;
        }
        AbstractC0779k abstractC0779k = (AbstractC0779k) oVar;
        int i11 = abstractC0779k.f11732n;
        i(oVar, i11 & i3, i10);
        int i12 = (~i11) & i3;
        for (androidx.compose.ui.o oVar2 = abstractC0779k.f11733o; oVar2 != null; oVar2 = oVar2.f11761f) {
            h(oVar2, i12, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void i(androidx.compose.ui.o oVar, int i3, int i10) {
        if (i10 != 0 || oVar.C0()) {
            if ((i3 & 2) != 0 && (oVar instanceof InterfaceC0788u)) {
                t((InterfaceC0788u) oVar);
                if (i10 == 2) {
                    Y y6 = y(oVar, 2);
                    y6.f11683l = true;
                    y6.f11694y.invoke();
                    if (y6.f11681A != null) {
                        y6.g1(null, false);
                    }
                }
            }
            if ((i3 & 256) != 0 && (oVar instanceof InterfaceC0782n)) {
                z(oVar).x();
            }
            if ((i3 & 4) != 0 && (oVar instanceof InterfaceC0781m)) {
                s((InterfaceC0781m) oVar);
            }
            if ((i3 & 8) != 0 && (oVar instanceof l0)) {
                u((l0) oVar);
            }
            if ((i3 & 64) != 0 && (oVar instanceof i0)) {
                J j = z((i0) oVar).f11548A;
                j.f11634o.f11614p = true;
                G g3 = j.f11635p;
                if (g3 != null) {
                    g3.f11597u = true;
                }
            }
            if ((i3 & 1024) != 0 && (oVar instanceof androidx.compose.ui.focus.w)) {
                if (i10 == 2) {
                    oVar.H0();
                } else {
                    androidx.compose.ui.focus.f fVar = ((androidx.compose.ui.focus.l) ((androidx.compose.ui.platform.r) A(oVar)).getFocusOwner()).f11079b;
                    fVar.a(fVar.f11072b, (androidx.compose.ui.focus.w) oVar);
                }
            }
            if ((i3 & 2048) != 0 && (oVar instanceof androidx.compose.ui.focus.o)) {
                androidx.compose.ui.focus.o oVar2 = (androidx.compose.ui.focus.o) oVar;
                C0774f.f11717b = null;
                oVar2.T(C0774f.f11716a);
                if (C0774f.f11717b != null) {
                    if (i10 == 2) {
                        androidx.compose.ui.o oVar3 = ((androidx.compose.ui.o) oVar2).f11757a;
                        if (!oVar3.f11766m) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                        androidx.compose.ui.o oVar4 = oVar3.f11761f;
                        if (oVar4 == null) {
                            b(dVar, oVar3);
                        } else {
                            dVar.b(oVar4);
                        }
                        while (dVar.k()) {
                            androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
                            if ((oVarE.f11759d & 1024) == 0) {
                                b(dVar, oVarE);
                            } else {
                                while (oVarE != null) {
                                    if ((oVarE.c & 1024) != 0) {
                                        androidx.compose.runtime.collection.d dVar2 = null;
                                        while (oVarE != null) {
                                            if (oVarE instanceof androidx.compose.ui.focus.w) {
                                                androidx.compose.ui.focus.w wVar = (androidx.compose.ui.focus.w) oVarE;
                                                androidx.compose.ui.focus.f fVar2 = ((androidx.compose.ui.focus.l) ((androidx.compose.ui.platform.r) A(wVar)).getFocusOwner()).f11079b;
                                                fVar2.a(fVar2.f11072b, wVar);
                                            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                                int i11 = 0;
                                                for (androidx.compose.ui.o oVar5 = ((AbstractC0779k) oVarE).f11733o; oVar5 != null; oVar5 = oVar5.f11761f) {
                                                    if ((oVar5.c & 1024) != 0) {
                                                        i11++;
                                                        if (i11 == 1) {
                                                            oVarE = oVar5;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                            }
                                                            if (oVarE != null) {
                                                                dVar2.b(oVarE);
                                                                oVarE = null;
                                                            }
                                                            dVar2.b(oVar5);
                                                        }
                                                    }
                                                }
                                                if (i11 == 1) {
                                                }
                                            }
                                            oVarE = e(dVar2);
                                        }
                                        break;
                                    }
                                    oVarE = oVarE.f11761f;
                                }
                            }
                        }
                    } else {
                        androidx.compose.ui.focus.f fVar3 = ((androidx.compose.ui.focus.l) ((androidx.compose.ui.platform.r) A(oVar2)).getFocusOwner()).f11079b;
                        fVar3.a(fVar3.f11073d, oVar2);
                    }
                }
            }
            if ((i3 & 4096) == 0 || !(oVar instanceof androidx.compose.ui.focus.d)) {
                return;
            }
            AbstractC0716a.q((androidx.compose.ui.focus.d) oVar);
        }
    }

    public static final void j(androidx.compose.ui.o oVar) {
        if (!oVar.f11766m) {
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        h(oVar, -1, 0);
    }

    public static final int k(androidx.compose.ui.n nVar) {
        int i3 = nVar instanceof InterfaceC0761s ? 3 : 1;
        if (nVar instanceof androidx.compose.ui.draw.e) {
            i3 |= 4;
        }
        if (nVar instanceof androidx.compose.ui.semantics.m) {
            i3 |= 8;
        }
        if (nVar instanceof androidx.compose.ui.input.pointer.u) {
            i3 |= 16;
        }
        if ((nVar instanceof androidx.compose.ui.modifier.c) || (nVar instanceof androidx.compose.ui.modifier.f)) {
            i3 |= 32;
        }
        if (nVar instanceof androidx.compose.ui.layout.O) {
            i3 |= 256;
        }
        if (nVar instanceof C0403i) {
            i3 |= 64;
        }
        return nVar instanceof androidx.compose.ui.layout.Q ? i3 | 128 : i3;
    }

    public static final int l(androidx.compose.ui.o oVar) {
        int i3 = oVar.c;
        if (i3 != 0) {
            return i3;
        }
        int i10 = oVar instanceof InterfaceC0788u ? 3 : 1;
        if (oVar instanceof InterfaceC0781m) {
            i10 |= 4;
        }
        if (oVar instanceof l0) {
            i10 |= 8;
        }
        if (oVar instanceof j0) {
            i10 |= 16;
        }
        if (oVar instanceof androidx.compose.ui.modifier.e) {
            i10 |= 32;
        }
        if (oVar instanceof i0) {
            i10 |= 64;
        }
        if (oVar instanceof InterfaceC0787t) {
            i10 |= 128;
        }
        if (oVar instanceof InterfaceC0782n) {
            i10 |= 256;
        }
        if (oVar instanceof androidx.compose.ui.focus.w) {
            i10 |= 1024;
        }
        if (oVar instanceof androidx.compose.ui.focus.o) {
            i10 |= 2048;
        }
        if (oVar instanceof androidx.compose.ui.focus.d) {
            i10 |= 4096;
        }
        if (oVar instanceof J.d) {
            i10 |= 8192;
        }
        if (oVar instanceof L.a) {
            i10 |= 16384;
        }
        if (oVar instanceof InterfaceC0777i) {
            i10 |= 32768;
        }
        return oVar instanceof n0 ? 262144 | i10 : i10;
    }

    public static final int m(androidx.compose.ui.o oVar) {
        if (!(oVar instanceof AbstractC0779k)) {
            return l(oVar);
        }
        AbstractC0779k abstractC0779k = (AbstractC0779k) oVar;
        int iM = abstractC0779k.f11732n;
        for (androidx.compose.ui.o oVar2 = abstractC0779k.f11733o; oVar2 != null; oVar2 = oVar2.f11761f) {
            iM |= m(oVar2);
        }
        return iM;
    }

    public static final int n(long j, long j2) {
        boolean z10 = ((int) (j & 4294967295L)) != 0;
        if (z10 != (((int) (4294967295L & j2)) != 0)) {
            return z10 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object o(InterfaceC0777i interfaceC0777i, AbstractC0696p0 abstractC0696p0) {
        if (!((androidx.compose.ui.o) interfaceC0777i).f11757a.f11766m) {
            throw new IllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) z(interfaceC0777i).f11575v;
        fVar.getClass();
        return C0663c.L(fVar, abstractC0696p0);
    }

    public static final ArrayList p(InterfaceC0756m interfaceC0756m) {
        kotlin.jvm.internal.h.e(interfaceC0756m, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        B bW0 = ((L) interfaceC0756m).w0();
        boolean zV = v(bW0);
        androidx.compose.runtime.collection.a aVar = (androidx.compose.runtime.collection.a) bW0.n();
        androidx.compose.runtime.collection.d dVar = aVar.f10714a;
        ArrayList arrayList = new ArrayList(dVar.c);
        int i3 = dVar.c;
        for (int i10 = 0; i10 < i3; i10++) {
            B b10 = (B) aVar.get(i10);
            arrayList.add(zV ? b10.j() : b10.k());
        }
        return arrayList;
    }

    public static final int q(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final boolean r(int i3) {
        return (i3 & 128) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(InterfaceC0781m interfaceC0781m) {
        if (((androidx.compose.ui.o) interfaceC0781m).f11757a.f11766m) {
            y(interfaceC0781m, 1).T0();
        }
    }

    public static final void t(InterfaceC0788u interfaceC0788u) {
        z(interfaceC0788u).x();
    }

    public static final void u(l0 l0Var) {
        z(l0Var).y();
    }

    public static final boolean v(B b10) {
        int i3 = Q.f11659a[b10.f11548A.c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return true;
        }
        if (i3 == 3 || i3 == 4) {
            return false;
        }
        if (i3 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        B bP = b10.p();
        if (bP != null) {
            return v(bP);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }

    public static final boolean w(B b10) {
        if (b10.f11559d == null) {
            return false;
        }
        B bP = b10.p();
        return (bP != null ? bP.f11559d : null) == null || b10.f11548A.f11624b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(androidx.compose.ui.o oVar, p051dc.a aVar) {
        b0 b0Var = oVar.f11762g;
        if (b0Var == null) {
            b0Var = new b0((a0) oVar);
            oVar.f11762g = b0Var;
        }
        ((androidx.compose.ui.platform.r) A(oVar)).getSnapshotObserver().b(b0Var, b0.f11706b, aVar);
    }

    public static final Y y(InterfaceC0778j interfaceC0778j, int i3) {
        Y y6 = ((androidx.compose.ui.o) interfaceC0778j).f11757a.f11763h;
        kotlin.jvm.internal.h.d(y6);
        if (y6.O0() != interfaceC0778j || !r(i3)) {
            return y6;
        }
        Y y10 = y6.j;
        kotlin.jvm.internal.h.d(y10);
        return y10;
    }

    public static final B z(InterfaceC0778j interfaceC0778j) {
        Y y6 = ((androidx.compose.ui.o) interfaceC0778j).f11757a.f11763h;
        if (y6 != null) {
            return y6.f11682i;
        }
        throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }
}
