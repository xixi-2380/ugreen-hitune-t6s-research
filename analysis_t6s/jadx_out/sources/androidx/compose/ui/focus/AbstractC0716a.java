package androidx.compose.ui.focus;

import androidx.compose.ui.layout.AbstractC0748e;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0746c;
import androidx.compose.ui.layout.InterfaceC0747d;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.U;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.m0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.compose.ui.focus.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0716a {
    public static final boolean A(w wVar, Function1 function1) {
        Object[] objArrCopyOf = new w[16];
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            E.b(dVar, oVar);
        } else {
            dVar.b(oVar2);
        }
        int i3 = 0;
        while (dVar.k()) {
            androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
            if ((oVarE.f11759d & 1024) == 0) {
                E.b(dVar, oVarE);
            } else {
                while (oVarE != null) {
                    if ((oVarE.c & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar2 = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                w wVar2 = (w) oVarE;
                                int i10 = i3 + 1;
                                if (objArrCopyOf.length < i10) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = wVar2;
                                i3 = i10;
                            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i11 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar2.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar2.b(oVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            oVarE = E.e(dVar2);
                        }
                        break;
                    }
                    oVarE = oVarE.f11761f;
                }
            }
        }
        kotlin.jvm.internal.h.g(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, z.f11103a);
        if (i3 > 0) {
            int i12 = 0;
            do {
                w wVar3 = (w) objArrCopyOf[i12];
                if (t(wVar3) && k(wVar3, function1)) {
                    return true;
                }
                i12++;
            } while (i12 < i3);
        }
        return false;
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
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void B(w wVar) {
        U u3;
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.node.B bZ = E.z(wVar);
        androidx.compose.ui.o oVar2 = oVar;
        while (bZ != null) {
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 5120) != 0) {
                while (oVar2 != null) {
                    int i3 = oVar2.c;
                    if ((i3 & 5120) != 0) {
                        if (oVar2 != oVar && (i3 & 1024) != 0) {
                            return;
                        }
                        if ((i3 & 4096) != 0) {
                            ?? E6 = oVar2;
                            ?? dVar = 0;
                            while (E6 != 0) {
                                if (E6 instanceof d) {
                                    d dVar2 = (d) E6;
                                    dVar2.H(o(dVar2));
                                } else if ((E6.c & 4096) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar3 = ((AbstractC0779k) E6).f11733o;
                                    int i10 = 0;
                                    E6 = E6;
                                    dVar = dVar;
                                    while (oVar3 != null) {
                                        if ((oVar3.c & 4096) != 0) {
                                            i10++;
                                            if (i10 == 1) {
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
                                    if (i10 == 1) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean C(q qVar) {
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) qVar;
        androidx.compose.ui.o oVarE = oVar.f11757a;
        androidx.compose.runtime.collection.d dVar = null;
        while (true) {
            int i3 = 0;
            if (oVarE == null) {
                androidx.compose.ui.o oVar2 = oVar.f11757a;
                if (!oVar2.f11766m) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                androidx.compose.ui.o oVar3 = oVar2.f11761f;
                if (oVar3 == null) {
                    E.b(dVar2, oVar2);
                } else {
                    dVar2.b(oVar3);
                }
                while (dVar2.k()) {
                    androidx.compose.ui.o oVarE2 = (androidx.compose.ui.o) dVar2.m(dVar2.c - 1);
                    if ((oVarE2.f11759d & 1024) == 0) {
                        E.b(dVar2, oVarE2);
                    } else {
                        while (oVarE2 != null) {
                            if ((oVarE2.c & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (oVarE2 != null) {
                                    if (oVarE2 instanceof w) {
                                        w wVar = (w) oVarE2;
                                        return wVar.M0().f11083a ? D(wVar) : h(wVar, 7, new Function1() { // from class: androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Boolean invoke(w wVar2) {
                                                return Boolean.valueOf(AbstractC0716a.D(wVar2));
                                            }
                                        });
                                    }
                                    if ((oVarE2.c & 1024) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                        int i10 = 0;
                                        for (androidx.compose.ui.o oVar4 = ((AbstractC0779k) oVarE2).f11733o; oVar4 != null; oVar4 = oVar4.f11761f) {
                                            if ((oVar4.c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    oVarE2 = oVar4;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE2 != null) {
                                                        dVar3.b(oVarE2);
                                                        oVarE2 = null;
                                                    }
                                                    dVar3.b(oVar4);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    oVarE2 = E.e(dVar3);
                                }
                                break;
                            }
                            oVarE2 = oVarE2.f11761f;
                        }
                    }
                }
                return false;
            }
            if (oVarE instanceof w) {
                w wVar2 = (w) oVarE;
                return wVar2.M0().f11083a ? D(wVar2) : h(wVar2, 7, new Function1() { // from class: androidx.compose.ui.focus.FocusRequesterModifierNodeKt$requestFocus$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(w wVar3) {
                        return Boolean.valueOf(AbstractC0716a.D(wVar3));
                    }
                });
            }
            if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                for (androidx.compose.ui.o oVar5 = ((AbstractC0779k) oVarE).f11733o; oVar5 != null; oVar5 = oVar5.f11761f) {
                    if ((oVar5.c & 1024) != 0) {
                        i3++;
                        if (i3 == 1) {
                            oVarE = oVar5;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                            }
                            if (oVarE != null) {
                                dVar.b(oVarE);
                                oVarE = null;
                            }
                            dVar.b(oVar5);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            oVarE = E.e(dVar);
        }
    }

    public static final boolean D(w wVar) {
        Z1.p pVarF = F(wVar);
        try {
            if (pVarF.f6472b) {
                Z1.p.b(pVarF);
            }
            boolean zY = true;
            pVarF.f6472b = true;
            int i3 = x.f11099a[x(wVar, 7).ordinal()];
            if (i3 == 1) {
                zY = y(wVar);
            } else if (i3 != 2) {
                if (i3 != 3 && i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zY = false;
            }
            Z1.p.c(pVarF);
            return zY;
        } catch (Throwable th) {
            Z1.p.c(pVarF);
            throw th;
        }
    }

    public static final boolean E(w wVar, w wVar2) {
        androidx.compose.ui.o oVar;
        androidx.compose.ui.o oVarE;
        androidx.compose.ui.node.B b10;
        f0 f0Var;
        U u3;
        U u5;
        androidx.compose.ui.o oVar2 = wVar2.f11757a;
        if (!oVar2.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar3 = oVar2.f11760e;
        androidx.compose.ui.node.B bZ = E.z(wVar2);
        loop0: while (true) {
            oVar = null;
            if (bZ == null) {
                oVarE = null;
                break;
            }
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                while (oVar3 != null) {
                    if ((oVar3.c & 1024) != 0) {
                        oVarE = oVar3;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                break loop0;
                            }
                            if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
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
                    oVar3 = oVar3.f11760e;
                }
            }
            bZ = bZ.p();
            oVar3 = (bZ == null || (u5 = bZ.f11577z) == null) ? null : (m0) u5.f11668e;
        }
        if (!kotlin.jvm.internal.h.b(oVarE, wVar)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i10 = x.f11100b[wVar.O0().ordinal()];
        if (i10 == 1) {
            p(wVar2);
            wVar.R0(FocusStateImpl.ActiveParent);
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                androidx.compose.ui.o oVar5 = wVar.f11757a;
                if (!oVar5.f11766m) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.o oVar6 = oVar5.f11760e;
                androidx.compose.ui.node.B bZ2 = E.z(wVar);
                loop4: while (bZ2 != null) {
                    if ((((androidx.compose.ui.o) bZ2.f11577z.f11669f).f11759d & 1024) != 0) {
                        while (oVar6 != null) {
                            if ((oVar6.c & 1024) != 0) {
                                androidx.compose.ui.o oVarE2 = oVar6;
                                androidx.compose.runtime.collection.d dVar2 = null;
                                while (oVarE2 != null) {
                                    if (oVarE2 instanceof w) {
                                        oVar = oVarE2;
                                        break loop4;
                                    }
                                    if ((oVarE2.c & 1024) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                        int i11 = 0;
                                        for (androidx.compose.ui.o oVar7 = ((AbstractC0779k) oVarE2).f11733o; oVar7 != null; oVar7 = oVar7.f11761f) {
                                            if ((oVar7.c & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    oVarE2 = oVar7;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE2 != null) {
                                                        dVar2.b(oVarE2);
                                                        oVarE2 = null;
                                                    }
                                                    dVar2.b(oVar7);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    oVarE2 = E.e(dVar2);
                                }
                            }
                            oVar6 = oVar6.f11760e;
                        }
                    }
                    bZ2 = bZ2.p();
                    oVar6 = (bZ2 == null || (u3 = bZ2.f11577z) == null) ? null : (m0) u3.f11668e;
                }
                w wVar3 = (w) oVar;
                if (wVar3 == null) {
                    Y y6 = wVar.f11763h;
                    if (y6 == null || (b10 = y6.f11682i) == null || (f0Var = b10.j) == null) {
                        throw new IllegalStateException("Owner not initialized.");
                    }
                    if (f0Var.requestFocus()) {
                        wVar.R0(FocusStateImpl.Active);
                        return E(wVar, wVar2);
                    }
                }
                if (wVar3 != null && E(wVar3, wVar)) {
                    boolean zE = E(wVar, wVar2);
                    if (wVar.O0() != FocusStateImpl.ActiveParent) {
                        throw new IllegalStateException("Deactivated node is focused");
                    }
                    if (zE) {
                        B(wVar3);
                    }
                    return zE;
                }
            } else {
                if (n(wVar) == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                w wVarN = n(wVar);
                if (wVarN != null ? d(wVarN, false, true) : true) {
                    p(wVar2);
                    return true;
                }
            }
        }
        return false;
    }

    public static final Z1.p F(w wVar) {
        return ((l) ((androidx.compose.ui.platform.r) E.A(wVar)).getFocusOwner()).c;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6 A[PHI: r0
  0x00a6: PHI (r0v10 int) = (r0v4 int), (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:53:0x00a4, B:56:0x00a9, B:59:0x00ad, B:62:0x00b1, B:65:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, androidx.compose.foundation.lazy.layout.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, androidx.compose.foundation.lazy.layout.j, java.lang.Object] */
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
    public static final Object G(w wVar, int i3, Function1 function1) {
        int i10;
        Object objInvoke;
        androidx.compose.ui.o oVarE;
        InterfaceC0747d interfaceC0747d;
        int i11;
        androidx.compose.foundation.lazy.layout.p pVar;
        U u3;
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar2 = oVar.f11760e;
        androidx.compose.ui.node.B bZ = E.z(wVar);
        loop0: while (true) {
            i10 = 1;
            objInvoke = null;
            if (bZ == null) {
                oVarE = null;
                break;
            }
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                while (oVar2 != null) {
                    if ((oVar2.c & 1024) != 0) {
                        oVarE = oVar2;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                break loop0;
                            }
                            if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i12 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar.b(oVar3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            oVarE = E.e(dVar);
                        }
                    }
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
        w wVar2 = (w) oVarE;
        if (wVar2 != null) {
            androidx.compose.ui.modifier.h hVar = AbstractC0748e.f11500a;
            if (!kotlin.jvm.internal.h.b((InterfaceC0747d) wVar2.a(hVar), (InterfaceC0747d) wVar.a(hVar))) {
                interfaceC0747d = (InterfaceC0747d) wVar.a(AbstractC0748e.f11500a);
                if (interfaceC0747d != null) {
                    i11 = 5;
                    if (i3 == 5) {
                        i10 = i11;
                    } else {
                        i11 = 6;
                        if (i3 == 6) {
                            i10 = i11;
                        } else {
                            i11 = 3;
                            if (i3 == 3) {
                                i10 = i11;
                            } else {
                                i11 = 4;
                                if (i3 == 4) {
                                    i10 = i11;
                                } else {
                                    i11 = 2;
                                    if (i3 == 1) {
                                        i10 = i11;
                                    } else if (i3 != 2) {
                                        throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                    }
                                }
                            }
                        }
                    }
                    androidx.compose.foundation.lazy.layout.o oVar4 = (androidx.compose.foundation.lazy.layout.o) interfaceC0747d;
                    androidx.compose.foundation.lazy.layout.k kVar = oVar4.f8954b;
                    pVar = oVar4.f8953a;
                    if (pVar.a() > 0 || !pVar.c()) {
                        return function1.invoke(androidx.compose.foundation.lazy.layout.o.f8952f);
                    }
                    int iE = oVar4.b(i10) ? pVar.e() : pVar.d();
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    kVar.getClass();
                    androidx.compose.runtime.collection.d dVar2 = kVar.f8948a;
                    ?? jVar = new androidx.compose.foundation.lazy.layout.j(iE, iE);
                    dVar2.b(jVar);
                    ref$ObjectRef.element = jVar;
                    while (objInvoke == null && oVar4.a((androidx.compose.foundation.lazy.layout.j) ref$ObjectRef.element, i10)) {
                        androidx.compose.foundation.lazy.layout.j jVar2 = (androidx.compose.foundation.lazy.layout.j) ref$ObjectRef.element;
                        int i13 = jVar2.f8946a;
                        int i14 = jVar2.f8947b;
                        if (oVar4.b(i10)) {
                            i14++;
                        } else {
                            i13--;
                        }
                        ?? jVar3 = new androidx.compose.foundation.lazy.layout.j(i13, i14);
                        dVar2.b(jVar3);
                        dVar2.l((androidx.compose.foundation.lazy.layout.j) ref$ObjectRef.element);
                        ref$ObjectRef.element = jVar3;
                        pVar.b();
                        objInvoke = function1.invoke(new androidx.compose.foundation.lazy.layout.n(oVar4, ref$ObjectRef, i10));
                    }
                    dVar2.l((androidx.compose.foundation.lazy.layout.j) ref$ObjectRef.element);
                    pVar.b();
                    return objInvoke;
                }
            }
        } else {
            interfaceC0747d = (InterfaceC0747d) wVar.a(AbstractC0748e.f11500a);
            if (interfaceC0747d != null) {
                i11 = 5;
                if (i3 == 5) {
                    i10 = i11;
                } else {
                    i11 = 6;
                    if (i3 == 6) {
                        i10 = i11;
                    } else {
                        i11 = 3;
                        if (i3 == 3) {
                            i10 = i11;
                        } else {
                            i11 = 4;
                            if (i3 == 4) {
                                i10 = i11;
                            } else {
                                i11 = 2;
                                if (i3 == 1) {
                                    i10 = i11;
                                } else if (i3 != 2) {
                                    throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                }
                            }
                        }
                    }
                }
                androidx.compose.foundation.lazy.layout.o oVar5 = (androidx.compose.foundation.lazy.layout.o) interfaceC0747d;
                androidx.compose.foundation.lazy.layout.k kVar2 = oVar5.f8954b;
                pVar = oVar5.f8953a;
                if (pVar.a() > 0) {
                }
                return function1.invoke(androidx.compose.foundation.lazy.layout.o.f8952f);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[ADDED_TO_REGION, LOOP:6: B:89:0x013e->B:117:0x018b, LOOP_START, PHI: r1
  0x013e: PHI (r1v15 androidx.compose.ui.o) = (r1v9 androidx.compose.ui.o), (r1v16 androidx.compose.ui.o) binds: [B:88:0x013c, B:117:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0150  */
    public static final boolean H(w wVar, w wVar2, int i3, Function1 function1) {
        androidx.compose.ui.o oVar;
        androidx.compose.ui.o oVar2;
        androidx.compose.ui.node.B bZ;
        androidx.compose.ui.o oVar3;
        U u3;
        androidx.compose.ui.o oVarE;
        androidx.compose.runtime.collection.d dVar;
        if (wVar.O0() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new w[16];
        androidx.compose.ui.o oVar4 = wVar.f11757a;
        if (!oVar4.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar5 = oVar4.f11761f;
        if (oVar5 == null) {
            E.b(dVar2, oVar4);
        } else {
            dVar2.b(oVar5);
        }
        int i10 = 0;
        while (dVar2.k()) {
            androidx.compose.ui.o oVarE2 = (androidx.compose.ui.o) dVar2.m(dVar2.c - 1);
            if ((oVarE2.f11759d & 1024) == 0) {
                E.b(dVar2, oVarE2);
            } else {
                while (oVarE2 != null) {
                    if ((oVarE2.c & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (oVarE2 != null) {
                            if (oVarE2 instanceof w) {
                                w wVar3 = (w) oVarE2;
                                int i11 = i10 + 1;
                                if (objArrCopyOf.length < i11) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i10] = wVar3;
                                i10 = i11;
                            } else if ((oVarE2.c & 1024) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                int i12 = 0;
                                for (androidx.compose.ui.o oVar6 = ((AbstractC0779k) oVarE2).f11733o; oVar6 != null; oVar6 = oVar6.f11761f) {
                                    if ((oVar6.c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            oVarE2 = oVar6;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE2 != null) {
                                                dVar3.b(oVarE2);
                                                oVarE2 = null;
                                            }
                                            dVar3.b(oVar6);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            oVarE2 = E.e(dVar3);
                        }
                        break;
                    }
                    oVarE2 = oVarE2.f11761f;
                }
            }
        }
        kotlin.jvm.internal.h.g(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i10, z.f11103a);
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i13 = new p119ic.i(0, i10 - 1, 1).f31154b;
            if (i13 >= 0) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        w wVar4 = (w) objArrCopyOf[i13];
                        if (t(wVar4) && a(wVar4, function1)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.h.b(objArrCopyOf[i13], wVar2)) {
                        z10 = true;
                    }
                    if (i13 == 0) {
                        break;
                    }
                    i13--;
                }
            }
            if (i3 != 1) {
                oVar = wVar.f11757a;
                if (oVar.f11766m) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                oVar2 = oVar.f11760e;
                bZ = E.z(wVar);
                while (bZ != null) {
                    if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                        while (oVar2 != null) {
                            if ((oVar2.c & 1024) != 0) {
                                oVarE = oVar2;
                                dVar = null;
                                while (oVarE != null) {
                                    if (oVarE instanceof w) {
                                        oVar3 = oVarE;
                                        if (oVar3 != null) {
                                            return ((Boolean) function1.invoke(wVar)).booleanValue();
                                        }
                                    } else {
                                        if ((oVarE.c & 1024) == 0) {
                                        }
                                        oVarE = E.e(dVar);
                                    }
                                }
                            }
                            oVar2 = oVar2.f11760e;
                        }
                    }
                    bZ = bZ.p();
                    if (bZ != null) {
                    }
                }
                oVar3 = null;
                if (oVar3 != null) {
                    return ((Boolean) function1.invoke(wVar)).booleanValue();
                }
            }
            return false;
        }
        int i14 = new p119ic.i(0, i10 - 1, 1).f31154b;
        if (i14 >= 0) {
            boolean z11 = false;
            int i15 = 0;
            while (true) {
                if (z11) {
                    w wVar5 = (w) objArrCopyOf[i15];
                    if (t(wVar5) && k(wVar5, function1)) {
                        return true;
                    }
                }
                if (kotlin.jvm.internal.h.b(objArrCopyOf[i15], wVar2)) {
                    z11 = true;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        if (i3 != 1 && wVar.M0().f11083a) {
            oVar = wVar.f11757a;
            if (oVar.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            oVar2 = oVar.f11760e;
            bZ = E.z(wVar);
            while (bZ != null) {
                if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                    while (oVar2 != null) {
                        if ((oVar2.c & 1024) != 0) {
                            oVarE = oVar2;
                            dVar = null;
                            while (oVarE != null) {
                                if (oVarE instanceof w) {
                                    oVar3 = oVarE;
                                    if (oVar3 != null) {
                                        return ((Boolean) function1.invoke(wVar)).booleanValue();
                                    }
                                } else {
                                    if ((oVarE.c & 1024) == 0 && (oVarE instanceof AbstractC0779k)) {
                                        int i16 = 0;
                                        for (androidx.compose.ui.o oVar7 = ((AbstractC0779k) oVarE).f11733o; oVar7 != null; oVar7 = oVar7.f11761f) {
                                            if ((oVar7.c & 1024) != 0) {
                                                i16++;
                                                if (i16 == 1) {
                                                    oVarE = oVar7;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE != null) {
                                                        dVar.b(oVarE);
                                                        oVarE = null;
                                                    }
                                                    dVar.b(oVar7);
                                                }
                                            }
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    oVarE = E.e(dVar);
                                }
                            }
                        }
                        oVar2 = oVar2.f11760e;
                    }
                }
                bZ = bZ.p();
                oVar2 = (bZ != null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
            }
            oVar3 = null;
            if (oVar3 != null) {
                return ((Boolean) function1.invoke(wVar)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean I(w wVar, w wVar2, int i3, Function1 function1) {
        w wVarG;
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new w[16]);
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            E.b(dVar2, oVar);
        } else {
            dVar2.b(oVar2);
        }
        while (dVar2.k()) {
            androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar2.m(dVar2.c - 1);
            if ((oVarE.f11759d & 1024) == 0) {
                E.b(dVar2, oVarE);
            } else {
                while (oVarE != null) {
                    if ((oVarE.c & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                dVar.b((w) oVarE);
                            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i10 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar3.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar3.b(oVar3);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            oVarE = E.e(dVar3);
                        }
                        break;
                    }
                    oVarE = oVarE.f11761f;
                }
            }
        }
        while (dVar.k() && (wVarG = g(dVar, i(wVar2), i3)) != null) {
            if (wVarG.M0().f11083a) {
                return ((Boolean) function1.invoke(wVarG)).booleanValue();
            }
            if (m(wVarG, wVar2, i3, function1)) {
                return true;
            }
            dVar.l(wVarG);
        }
        return false;
    }

    public static final Boolean J(w wVar, int i3, Function1 function1) {
        FocusStateImpl focusStateImplO0 = wVar.O0();
        int[] iArr = B.f11062a;
        int i10 = iArr[focusStateImplO0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return Boolean.valueOf(h(wVar, i3, function1));
            }
            if (i10 == 4) {
                return wVar.M0().f11083a ? (Boolean) function1.invoke(wVar) : Boolean.FALSE;
            }
            throw new NoWhenBranchMatchedException();
        }
        w wVarN = n(wVar);
        if (wVarN == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[wVarN.O0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(m(wVar, wVarN, i3, function1));
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        Boolean boolJ = J(wVarN, i3, function1);
        if (!kotlin.jvm.internal.h.b(boolJ, Boolean.FALSE)) {
            return boolJ;
        }
        if (wVarN.O0() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        w wVarF = f(wVarN);
        if (wVarF != null) {
            return Boolean.valueOf(m(wVar, wVarF, i3, function1));
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008d A[RETURN] */
    public static final boolean a(w wVar, Function1 function1) {
        FocusStateImpl focusStateImplO0 = wVar.O0();
        int[] iArr = A.f11061a;
        int i3 = iArr[focusStateImplO0.ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                return z(wVar, function1);
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!z(wVar, function1)) {
                if (!(wVar.M0().f11083a ? ((Boolean) function1.invoke(wVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        w wVarN = n(wVar);
        if (wVarN == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i10 = iArr[wVarN.O0().ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return l(wVar, wVarN, 2, function1);
            }
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (a(wVarN, function1) || l(wVar, wVarN, 2, function1) || (wVarN.M0().f11083a && ((Boolean) function1.invoke(wVarN)).booleanValue())) {
            return true;
        }
        return false;
    }

    public static final boolean b(F.d dVar, F.d dVar2, F.d dVar3, int i3) {
        float f10;
        float f11;
        boolean zC = c(i3, dVar3, dVar);
        float f12 = dVar3.f1556b;
        float f13 = dVar3.f1557d;
        float f14 = dVar3.f1555a;
        float f15 = dVar3.c;
        float f16 = dVar.f1557d;
        float f17 = dVar.f1556b;
        float f18 = dVar.c;
        float f19 = dVar.f1555a;
        if (zC || !c(i3, dVar2, dVar)) {
            return false;
        }
        if (i3 == 3) {
            if (f19 < f15) {
                return true;
            }
        } else if (i3 == 4) {
            if (f18 > f14) {
                return true;
            }
        } else if (i3 == 5) {
            if (f17 < f13) {
                return true;
            }
        } else {
            if (i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f16 > f12) {
                return true;
            }
        }
        if (i3 == 3 || i3 == 4) {
            return true;
        }
        if (i3 == 3) {
            f10 = f19 - dVar2.c;
        } else if (i3 == 4) {
            f10 = dVar2.f1555a - f18;
        } else if (i3 == 5) {
            f10 = f17 - dVar2.f1557d;
        } else {
            if (i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = dVar2.f1556b - f16;
        }
        float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f10);
        if (i3 == 3) {
            f11 = f19 - f14;
        } else if (i3 == 4) {
            f11 = f15 - f18;
        } else if (i3 == 5) {
            f11 = f17 - f12;
        } else {
            if (i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f11 = f13 - f16;
        }
        return fMax < Math.max(1.0f, f11);
    }

    public static final boolean c(int i3, F.d dVar, F.d dVar2) {
        if (i3 == 3 || i3 == 4) {
            return dVar.f1557d > dVar2.f1556b && dVar.f1556b < dVar2.f1557d;
        }
        if (i3 == 5 || i3 == 6) {
            return dVar.c > dVar2.f1555a && dVar.f1555a < dVar2.c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final boolean d(w wVar, boolean z10, boolean z11) {
        int i3 = x.f11100b[wVar.O0().ordinal()];
        if (i3 == 1) {
            wVar.R0(FocusStateImpl.Inactive);
            if (z11) {
                B(wVar);
            }
        } else {
            if (i3 == 2) {
                if (z10) {
                    wVar.R0(FocusStateImpl.Inactive);
                    if (z11) {
                        B(wVar);
                    }
                }
                return z10;
            }
            if (i3 == 3) {
                w wVarN = n(wVar);
                if (!(wVarN != null ? d(wVarN, z10, z11) : true)) {
                    return false;
                }
                wVar.R0(FocusStateImpl.Inactive);
                if (z11) {
                    B(wVar);
                    return true;
                }
            } else if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    public static final void e(w wVar, androidx.compose.runtime.collection.d dVar) {
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            E.b(dVar2, oVar);
        } else {
            dVar2.b(oVar2);
        }
        while (dVar2.k()) {
            androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar2.m(dVar2.c - 1);
            if ((oVarE.f11759d & 1024) == 0) {
                E.b(dVar2, oVarE);
            } else {
                while (oVarE != null) {
                    if ((oVarE.c & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                w wVar2 = (w) oVarE;
                                if (wVar2.f11766m) {
                                    if (wVar2.M0().f11083a) {
                                        dVar.b(wVar2);
                                    } else {
                                        e(wVar2, dVar);
                                    }
                                }
                            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i3 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar3.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar3.b(oVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            oVarE = E.e(dVar3);
                        }
                        break;
                    }
                    oVarE = oVarE.f11761f;
                }
            }
        }
    }

    public static final w f(w wVar) {
        int i3 = y.f11102b[wVar.O0().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                androidx.compose.ui.o oVar = wVar.f11757a;
                if (!oVar.f11766m) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                androidx.compose.ui.o oVar2 = oVar.f11761f;
                if (oVar2 == null) {
                    E.b(dVar, oVar);
                } else {
                    dVar.b(oVar2);
                }
                while (dVar.k()) {
                    androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
                    if ((oVarE.f11759d & 1024) == 0) {
                        E.b(dVar, oVarE);
                    } else {
                        while (oVarE != null) {
                            if ((oVarE.c & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar2 = null;
                                while (oVarE != null) {
                                    if (oVarE instanceof w) {
                                        w wVarF = f((w) oVarE);
                                        if (wVarF != null) {
                                            return wVarF;
                                        }
                                    } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                        int i10 = 0;
                                        for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                            if ((oVar3.c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    oVarE = oVar3;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE != null) {
                                                        dVar2.b(oVarE);
                                                        oVarE = null;
                                                    }
                                                    dVar2.b(oVar3);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    oVarE = E.e(dVar2);
                                }
                                break;
                            }
                            oVarE = oVarE.f11761f;
                        }
                    }
                }
            } else if (i3 != 3) {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return null;
        }
        return wVar;
    }

    public static final w g(androidx.compose.runtime.collection.d dVar, F.d dVar2, int i3) {
        F.d dVarJ;
        if (i3 == 3) {
            dVarJ = dVar2.j(dVar2.g() + 1, CropImageView.DEFAULT_ASPECT_RATIO);
        } else if (i3 == 4) {
            dVarJ = dVar2.j(-(dVar2.g() + 1), CropImageView.DEFAULT_ASPECT_RATIO);
        } else if (i3 == 5) {
            dVarJ = dVar2.j(CropImageView.DEFAULT_ASPECT_RATIO, dVar2.d() + 1);
        } else {
            if (i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            dVarJ = dVar2.j(CropImageView.DEFAULT_ASPECT_RATIO, -(dVar2.d() + 1));
        }
        int i10 = dVar.c;
        w wVar = null;
        if (i10 > 0) {
            Object[] objArr = dVar.f10719a;
            int i11 = 0;
            do {
                w wVar2 = (w) objArr[i11];
                if (t(wVar2)) {
                    F.d dVarI = i(wVar2);
                    if (r(i3, dVarI, dVar2) && (!r(i3, dVarJ, dVar2) || b(dVar2, dVarI, dVarJ, i3) || (!b(dVar2, dVarJ, dVarI, i3) && s(i3, dVar2, dVarI) < s(i3, dVar2, dVarJ)))) {
                        wVar = wVar2;
                        dVarJ = dVarI;
                    }
                }
                i11++;
            } while (i11 < i10);
        }
        return wVar;
    }

    public static final boolean h(w wVar, int i3, Function1 function1) {
        F.d dVar;
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new w[16]);
        e(wVar, dVar2);
        if (dVar2.c <= 1) {
            w wVar2 = (w) (dVar2.j() ? null : dVar2.f10719a[0]);
            if (wVar2 != null) {
                return ((Boolean) function1.invoke(wVar2)).booleanValue();
            }
        } else {
            if (i3 == 7) {
                i3 = 4;
            }
            if (i3 == 4 || i3 == 6) {
                F.d dVarI = i(wVar);
                float f10 = dVarI.f1555a;
                float f11 = dVarI.f1556b;
                dVar = new F.d(f10, f11, f10, f11);
            } else {
                if (i3 != 3 && i3 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                F.d dVarI2 = i(wVar);
                float f12 = dVarI2.c;
                float f13 = dVarI2.f1557d;
                dVar = new F.d(f12, f13, f12, f13);
            }
            w wVarG = g(dVar2, dVar, i3);
            if (wVarG != null) {
                return ((Boolean) function1.invoke(wVarG)).booleanValue();
            }
        }
        return false;
    }

    public static final F.d i(w wVar) {
        Y y6 = wVar.f11763h;
        return y6 != null ? AbstractC0760q.g(y6).y(y6, false) : F.d.f1554e;
    }

    public static final androidx.compose.ui.p j(androidx.compose.ui.p pVar, p pVar2) {
        return pVar.f0(new FocusRequesterElement(pVar2));
    }

    public static final boolean k(w wVar, Function1 function1) {
        int i3 = A.f11061a[wVar.O0().ordinal()];
        if (i3 == 1) {
            w wVarN = n(wVar);
            if (wVarN != null) {
                return k(wVarN, function1) || l(wVar, wVarN, 1, function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i3 == 2 || i3 == 3) {
            return A(wVar, function1);
        }
        if (i3 == 4) {
            return wVar.M0().f11083a ? ((Boolean) function1.invoke(wVar)).booleanValue() : A(wVar, function1);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean l(final w wVar, final w wVar2, final int i3, final Function1 function1) {
        if (H(wVar, wVar2, i3, function1)) {
            return true;
        }
        Boolean bool = (Boolean) G(wVar, i3, new Function1() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(InterfaceC0746c interfaceC0746c) {
                boolean zH = AbstractC0716a.H(wVar, wVar2, i3, function1);
                Boolean boolValueOf = Boolean.valueOf(zH);
                if (zH || !interfaceC0746c.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(final w wVar, final w wVar2, final int i3, final Function1 function1) {
        if (I(wVar, wVar2, i3, function1)) {
            return true;
        }
        Boolean bool = (Boolean) G(wVar, i3, new Function1() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(InterfaceC0746c interfaceC0746c) {
                boolean zI = AbstractC0716a.I(wVar, wVar2, i3, function1);
                Boolean boolValueOf = Boolean.valueOf(zI);
                if (zI || !interfaceC0746c.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final w n(w wVar) {
        androidx.compose.ui.o oVar = wVar.f11757a;
        boolean z10 = oVar.f11766m;
        if (z10) {
            if (!z10) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
            androidx.compose.ui.o oVar2 = oVar.f11761f;
            if (oVar2 == null) {
                E.b(dVar, oVar);
            } else {
                dVar.b(oVar2);
            }
            while (dVar.k()) {
                androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
                if ((oVarE.f11759d & 1024) == 0) {
                    E.b(dVar, oVarE);
                } else {
                    while (oVarE != null) {
                        if ((oVarE.c & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (oVarE != null) {
                                if (oVarE instanceof w) {
                                    w wVar2 = (w) oVarE;
                                    if (wVar2.f11757a.f11766m) {
                                        int i3 = y.f11102b[wVar2.O0().ordinal()];
                                        if (i3 == 1 || i3 == 2 || i3 == 3) {
                                            return wVar2;
                                        }
                                    }
                                } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                        if ((oVar3.c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                oVarE = oVar3;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar2.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar2.b(oVar3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                oVarE = E.e(dVar2);
                            }
                            break;
                        }
                        oVarE = oVarE.f11761f;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FocusStateImpl o(d dVar) {
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) dVar;
        androidx.compose.ui.o oVarE = oVar.f11757a;
        androidx.compose.runtime.collection.d dVar2 = null;
        while (true) {
            int i3 = 0;
            if (oVarE == null) {
                androidx.compose.ui.o oVar2 = oVar.f11757a;
                if (!oVar2.f11766m) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                androidx.compose.ui.o oVar3 = oVar2.f11761f;
                if (oVar3 == null) {
                    E.b(dVar3, oVar2);
                } else {
                    dVar3.b(oVar3);
                }
                while (dVar3.k()) {
                    androidx.compose.ui.o oVarE2 = (androidx.compose.ui.o) dVar3.m(dVar3.c - 1);
                    if ((oVarE2.f11759d & 1024) == 0) {
                        E.b(dVar3, oVarE2);
                    } else {
                        while (oVarE2 != null) {
                            if ((oVarE2.c & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar4 = null;
                                while (oVarE2 != null) {
                                    if (oVarE2 instanceof w) {
                                        FocusStateImpl focusStateImplO0 = ((w) oVarE2).O0();
                                        int i10 = e.f11070a[focusStateImplO0.ordinal()];
                                        if (i10 == 1 || i10 == 2 || i10 == 3) {
                                            return focusStateImplO0;
                                        }
                                    } else if ((oVarE2.c & 1024) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                        int i11 = 0;
                                        for (androidx.compose.ui.o oVar4 = ((AbstractC0779k) oVarE2).f11733o; oVar4 != null; oVar4 = oVar4.f11761f) {
                                            if ((oVar4.c & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    oVarE2 = oVar4;
                                                } else {
                                                    if (dVar4 == null) {
                                                        dVar4 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE2 != null) {
                                                        dVar4.b(oVarE2);
                                                        oVarE2 = null;
                                                    }
                                                    dVar4.b(oVar4);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    oVarE2 = E.e(dVar4);
                                }
                                break;
                            }
                            oVarE2 = oVarE2.f11761f;
                        }
                    }
                }
                return FocusStateImpl.Inactive;
            }
            if (oVarE instanceof w) {
                FocusStateImpl focusStateImplO1 = ((w) oVarE).O0();
                int i12 = e.f11070a[focusStateImplO1.ordinal()];
                if (i12 == 1 || i12 == 2 || i12 == 3) {
                    return focusStateImplO1;
                }
            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                for (androidx.compose.ui.o oVar5 = ((AbstractC0779k) oVarE).f11733o; oVar5 != null; oVar5 = oVar5.f11761f) {
                    if ((oVar5.c & 1024) != 0) {
                        i3++;
                        if (i3 == 1) {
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
                if (i3 == 1) {
                }
            }
            oVarE = E.e(dVar2);
        }
    }

    public static final void p(final w wVar) {
        E.x(wVar, new p051dc.a() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m300invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m300invoke() {
                wVar.M0();
            }
        });
        int i3 = x.f11100b[wVar.O0().ordinal()];
        if (i3 == 3 || i3 == 4) {
            wVar.R0(FocusStateImpl.Active);
        }
    }

    public static final void q(d dVar) {
        f fVar = ((l) ((androidx.compose.ui.platform.r) E.A(dVar)).getFocusOwner()).f11079b;
        fVar.a(fVar.c, dVar);
    }

    public static final boolean r(int i3, F.d dVar, F.d dVar2) {
        float f10 = dVar.f1556b;
        float f11 = dVar.f1557d;
        float f12 = dVar.f1555a;
        float f13 = dVar.c;
        float f14 = dVar2.f1556b;
        float f15 = dVar2.f1557d;
        float f16 = dVar2.f1555a;
        float f17 = dVar2.c;
        if (i3 == 3) {
            return (f17 > f13 || f16 >= f13) && f16 > f12;
        }
        if (i3 == 4) {
            return (f16 < f12 || f17 <= f12) && f17 < f13;
        }
        if (i3 == 5) {
            return (f15 > f11 || f14 >= f11) && f14 > f10;
        }
        if (i3 == 6) {
            return (f14 < f10 || f15 <= f10) && f15 < f11;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final long s(int i3, F.d dVar, F.d dVar2) {
        float f10;
        float f11;
        float fD;
        float f12 = dVar.f1556b;
        float f13 = dVar.f1555a;
        float f14 = dVar2.f1556b;
        float f15 = dVar2.f1555a;
        if (i3 == 3) {
            f10 = f13 - dVar2.c;
        } else if (i3 == 4) {
            f10 = f15 - dVar.c;
        } else if (i3 == 5) {
            f10 = f12 - dVar2.f1557d;
        } else {
            if (i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = f14 - dVar.f1557d;
        }
        long jAbs = (long) Math.abs(Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f10));
        if (i3 == 3 || i3 == 4) {
            float fD2 = dVar.d();
            float f16 = 2;
            f11 = (fD2 / f16) + f12;
            fD = (dVar2.d() / f16) + f14;
        } else {
            if (i3 != 5 && i3 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fG = dVar.g();
            float f17 = 2;
            f11 = (fG / f17) + f13;
            fD = (dVar2.g() / f17) + f15;
        }
        long jAbs2 = (long) Math.abs(f11 - fD);
        return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
    }

    public static final boolean t(w wVar) {
        androidx.compose.ui.node.B b10;
        Y y6;
        androidx.compose.ui.node.B b11;
        Y y10 = wVar.f11763h;
        return (y10 == null || (b10 = y10.f11682i) == null || !b10.B() || (y6 = wVar.f11763h) == null || (b11 = y6.f11682i) == null || !b11.A()) ? false : true;
    }

    public static final androidx.compose.ui.p u(androidx.compose.ui.p pVar, Function1 function1) {
        return pVar.f0(new FocusChangedElement(function1));
    }

    public static final CustomDestinationResult v(w wVar, int i3) {
        int i10 = x.f11100b[wVar.O0().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (i10 == 3) {
                w wVarN = n(wVar);
                if (wVarN == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                CustomDestinationResult customDestinationResultV = v(wVarN, i3);
                CustomDestinationResult customDestinationResult = CustomDestinationResult.None;
                if (customDestinationResultV == customDestinationResult) {
                    customDestinationResultV = null;
                }
                if (customDestinationResultV != null) {
                    return customDestinationResultV;
                }
                if (wVar.f11096n) {
                    return customDestinationResult;
                }
                wVar.f11096n = true;
                try {
                    p pVar = (p) wVar.M0().k.invoke(new c(i3));
                    if (pVar == p.f11091b) {
                        return customDestinationResult;
                    }
                    if (pVar == p.c) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return pVar.a() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                } finally {
                    wVar.f11096n = false;
                }
            }
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CustomDestinationResult.None;
    }

    public static final CustomDestinationResult w(w wVar, int i3) {
        if (!wVar.f11097o) {
            wVar.f11097o = true;
            try {
                p pVar = (p) wVar.M0().j.invoke(new c(i3));
                if (pVar != p.f11091b) {
                    if (pVar == p.c) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return pVar.a() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                wVar.f11097o = false;
            }
        }
        return CustomDestinationResult.None;
    }

    public static final CustomDestinationResult x(w wVar, int i3) {
        androidx.compose.ui.o oVarE;
        U u3;
        int i10 = x.f11100b[wVar.O0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return CustomDestinationResult.None;
        }
        if (i10 == 3) {
            w wVarN = n(wVar);
            if (wVarN != null) {
                return v(wVarN, i3);
            }
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.o oVar2 = oVar.f11760e;
        androidx.compose.ui.node.B bZ = E.z(wVar);
        loop0: while (true) {
            if (bZ == null) {
                oVarE = null;
                break;
            }
            if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                while (oVar2 != null) {
                    if ((oVar2.c & 1024) != 0) {
                        oVarE = oVar2;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                break loop0;
                            }
                            if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i11 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar.b(oVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            oVarE = E.e(dVar);
                        }
                    }
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
        w wVar2 = (w) oVarE;
        if (wVar2 == null) {
            return CustomDestinationResult.None;
        }
        int i12 = x.f11100b[wVar2.O0().ordinal()];
        if (i12 == 1) {
            return w(wVar2, i3);
        }
        if (i12 == 2) {
            return CustomDestinationResult.Cancelled;
        }
        if (i12 == 3) {
            return x(wVar2, i3);
        }
        if (i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        CustomDestinationResult customDestinationResultX = x(wVar2, i3);
        CustomDestinationResult customDestinationResult = customDestinationResultX != CustomDestinationResult.None ? customDestinationResultX : null;
        return customDestinationResult == null ? w(wVar2, i3) : customDestinationResult;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    public static final boolean y(w wVar) {
        androidx.compose.ui.o oVar;
        androidx.compose.ui.node.B b10;
        f0 f0Var;
        U u3;
        int i3 = x.f11100b[wVar.O0().ordinal()];
        boolean zE = true;
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                w wVarN = n(wVar);
                if (wVarN != null ? d(wVarN, false, true) : true) {
                    p(wVar);
                } else {
                    zE = false;
                }
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                androidx.compose.ui.o oVar2 = wVar.f11757a;
                if (!oVar2.f11766m) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.o oVar3 = oVar2.f11760e;
                androidx.compose.ui.node.B bZ = E.z(wVar);
                loop0: while (true) {
                    oVar = null;
                    if (bZ == null) {
                        break;
                    }
                    if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                        while (oVar3 != null) {
                            if ((oVar3.c & 1024) != 0) {
                                androidx.compose.ui.o oVarE = oVar3;
                                androidx.compose.runtime.collection.d dVar = null;
                                while (oVarE != null) {
                                    if (oVarE instanceof w) {
                                        oVar = oVarE;
                                        break loop0;
                                    }
                                    if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                        int i10 = 0;
                                        for (androidx.compose.ui.o oVar4 = ((AbstractC0779k) oVarE).f11733o; oVar4 != null; oVar4 = oVar4.f11761f) {
                                            if ((oVar4.c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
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
                                        if (i10 == 1) {
                                        }
                                    }
                                    oVarE = E.e(dVar);
                                }
                            }
                            oVar3 = oVar3.f11760e;
                        }
                    }
                    bZ = bZ.p();
                    oVar3 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
                }
                w wVar2 = (w) oVar;
                if (wVar2 != null) {
                    FocusStateImpl focusStateImplO0 = wVar2.O0();
                    zE = E(wVar2, wVar);
                    if (zE && focusStateImplO0 != wVar2.O0()) {
                        B(wVar2);
                    }
                } else {
                    Y y6 = wVar.f11763h;
                    if (y6 == null || (b10 = y6.f11682i) == null || (f0Var = b10.j) == null) {
                        throw new IllegalStateException("Owner not initialized.");
                    }
                    if (f0Var.requestFocus()) {
                        p(wVar);
                    } else {
                        zE = false;
                    }
                }
            }
        }
        if (zE) {
            B(wVar);
        }
        return zE;
    }

    public static final boolean z(w wVar, Function1 function1) {
        Object[] objArrCopyOf = new w[16];
        androidx.compose.ui.o oVar = wVar.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            E.b(dVar, oVar);
        } else {
            dVar.b(oVar2);
        }
        int i3 = 0;
        while (dVar.k()) {
            androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
            if ((oVarE.f11759d & 1024) == 0) {
                E.b(dVar, oVarE);
            } else {
                while (oVarE != null) {
                    if ((oVarE.c & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar2 = null;
                        while (oVarE != null) {
                            if (oVarE instanceof w) {
                                w wVar2 = (w) oVarE;
                                int i10 = i3 + 1;
                                if (objArrCopyOf.length < i10) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = wVar2;
                                i3 = i10;
                            } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                int i11 = 0;
                                for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                    if ((oVar3.c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            oVarE = oVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (oVarE != null) {
                                                dVar2.b(oVarE);
                                                oVarE = null;
                                            }
                                            dVar2.b(oVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            oVarE = E.e(dVar2);
                        }
                        break;
                    }
                    oVarE = oVarE.f11761f;
                }
            }
        }
        kotlin.jvm.internal.h.g(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, z.f11103a);
        if (i3 > 0) {
            int i12 = i3 - 1;
            do {
                w wVar3 = (w) objArrCopyOf[i12];
                if (t(wVar3) && a(wVar3, function1)) {
                    return true;
                }
                i12--;
            } while (i12 >= 0);
        }
        return false;
    }
}
