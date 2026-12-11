package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0687l;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.layout.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0760q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f11509a = new N(3);

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = Z.f11491b;
        return jFloatToRawIntBits;
    }

    public static final void b(final androidx.compose.ui.p pVar, Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        final Function2 function3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1298353104);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && c0691n.z()) {
            c0691n.N();
            function3 = function2;
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            androidx.compose.ui.p pVar2 = pVar;
            c0691n.U(-492369756);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new b0(N.f11477b);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            int i13 = i11 << 3;
            function3 = function2;
            c((b0) objJ, pVar2, function3, c0691n, (i13 & 112) | 8 | (i13 & 896), 0);
            pVar = pVar2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    AbstractC0760q.b(pVar, function3, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void c(final b0 b0Var, androidx.compose.ui.p pVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-511989831);
        if ((i10 & 2) != 0) {
            pVar = androidx.compose.ui.m.f11532a;
        }
        final androidx.compose.ui.p pVar2 = pVar;
        int i11 = c0691n.f10798P;
        C0687l c0687lM = C0663c.M(c0691n);
        androidx.compose.ui.p pVarC = androidx.compose.ui.a.c(c0691n, pVar2);
        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
        final p051dc.a aVar = androidx.compose.ui.node.B.f11545K;
        c0691n.U(1405779621);
        c0691n.X();
        if (c0691n.f10797O) {
            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$$inlined$ReusableComposeNode$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                @Override // p051dc.a
                public final androidx.compose.ui.node.B invoke() {
                    return aVar.invoke();
                }
            });
        } else {
            c0691n.g0();
        }
        C0663c.R(c0691n, b0Var, b0Var.c);
        C0663c.R(c0691n, c0687lM, b0Var.f11497d);
        C0663c.R(c0691n, function2, b0Var.f11498e);
        InterfaceC0776h.f11724n1.getClass();
        C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
        C0663c.R(c0691n, pVarC, C0775g.f11720d);
        Function2 function3 = C0775g.f11723g;
        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
            d1.v(i11, c0691n, i11, function3);
        }
        c0691n.q(true);
        c0691n.q(false);
        if (!c0691n.z()) {
            C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m308invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m308invoke() {
                    C cA = b0Var.a();
                    androidx.compose.ui.node.B b10 = cA.f11455a;
                    if (cA.f11465n != ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c) {
                        Iterator it = cA.f11459f.entrySet().iterator();
                        while (it.hasNext()) {
                            ((C0763u) ((Map.Entry) it.next()).getValue()).f11514d = true;
                        }
                        if (b10.f11548A.f11625d) {
                            return;
                        }
                        androidx.compose.ui.node.B.O(b10, false, 3);
                    }
                }
            }, c0691n);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    AbstractC0760q.c(b0Var, pVar2, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final F.d d(InterfaceC0759p interfaceC0759p) {
        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
        return interfaceC0759pH != null ? interfaceC0759pH.y(interfaceC0759p, true) : new F.d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (int) (interfaceC0759p.k() >> 32), (int) (interfaceC0759p.k() & 4294967295L));
    }

    public static final F.d e(InterfaceC0759p interfaceC0759p) {
        InterfaceC0759p interfaceC0759pG = g(interfaceC0759p);
        F.d dVarY = g(interfaceC0759p).y(interfaceC0759p, true);
        float fK = (int) (interfaceC0759pG.k() >> 32);
        float fK2 = (int) (interfaceC0759pG.k() & 4294967295L);
        float fO = p000a.a.o(dVarY.f1555a, CropImageView.DEFAULT_ASPECT_RATIO, fK);
        float fO2 = p000a.a.o(dVarY.f1556b, CropImageView.DEFAULT_ASPECT_RATIO, fK2);
        float fO3 = p000a.a.o(dVarY.c, CropImageView.DEFAULT_ASPECT_RATIO, fK);
        float fO4 = p000a.a.o(dVarY.f1557d, CropImageView.DEFAULT_ASPECT_RATIO, fK2);
        if (fO == fO3 || fO2 == fO4) {
            return F.d.f1554e;
        }
        long jU = interfaceC0759pG.u(p000a.a.b(fO, fO2));
        long jU2 = interfaceC0759pG.u(p000a.a.b(fO3, fO2));
        long jU3 = interfaceC0759pG.u(p000a.a.b(fO3, fO4));
        long jU4 = interfaceC0759pG.u(p000a.a.b(fO, fO4));
        float fD = F.c.d(jU);
        float[] fArr = {F.c.d(jU2), F.c.d(jU4), F.c.d(jU3)};
        for (int i3 = 0; i3 < 3; i3++) {
            fD = Math.min(fD, fArr[i3]);
        }
        float fE = F.c.e(jU);
        float[] fArr2 = {F.c.e(jU2), F.c.e(jU4), F.c.e(jU3)};
        for (int i10 = 0; i10 < 3; i10++) {
            fE = Math.min(fE, fArr2[i10]);
        }
        float fD2 = F.c.d(jU);
        float[] fArr3 = {F.c.d(jU2), F.c.d(jU4), F.c.d(jU3)};
        for (int i11 = 0; i11 < 3; i11++) {
            fD2 = Math.max(fD2, fArr3[i11]);
        }
        float fE2 = F.c.e(jU);
        float[] fArr4 = {F.c.e(jU2), F.c.e(jU4), F.c.e(jU3)};
        for (int i12 = 0; i12 < 3; i12++) {
            fE2 = Math.max(fE2, fArr4[i12]);
        }
        return new F.d(fD, fE, fD2, fE2);
    }

    public static final androidx.compose.runtime.internal.a f(final List list) {
        return new androidx.compose.runtime.internal.a(-1953651383, new Function2() { // from class: androidx.compose.ui.layout.LayoutKt$combineAsVirtualLayouts$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
                if ((i3 & 11) == 2) {
                    C0691n c0691n = (C0691n) interfaceC0683j;
                    if (c0691n.z()) {
                        c0691n.N();
                        return;
                    }
                }
                List<Function2> list2 = list;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Function2 function2 = list2.get(i10);
                    C0691n c0691n2 = (C0691n) interfaceC0683j;
                    int i11 = c0691n2.f10798P;
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.c;
                    c0691n2.U(-692256719);
                    c0691n2.X();
                    if (c0691n2.f10797O) {
                        c0691n2.l(aVar);
                    } else {
                        c0691n2.g0();
                    }
                    Function2 function3 = C0775g.f11723g;
                    if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i11))) {
                        d1.v(i11, c0691n2, i11, function3);
                    }
                    function2.invoke(c0691n2, 0);
                    c0691n2.q(true);
                    c0691n2.q(false);
                }
            }
        }, true);
    }

    public static final InterfaceC0759p g(InterfaceC0759p interfaceC0759p) {
        InterfaceC0759p interfaceC0759p2;
        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
        while (true) {
            InterfaceC0759p interfaceC0759p3 = interfaceC0759pH;
            interfaceC0759p2 = interfaceC0759p;
            interfaceC0759p = interfaceC0759p3;
            if (interfaceC0759p == null) {
                break;
            }
            interfaceC0759pH = interfaceC0759p.H();
        }
        androidx.compose.ui.node.Y y6 = interfaceC0759p2 instanceof androidx.compose.ui.node.Y ? (androidx.compose.ui.node.Y) interfaceC0759p2 : null;
        if (y6 == null) {
            return interfaceC0759p2;
        }
        androidx.compose.ui.node.Y y10 = y6.k;
        while (true) {
            androidx.compose.ui.node.Y y11 = y10;
            androidx.compose.ui.node.Y y12 = y6;
            y6 = y11;
            if (y6 == null) {
                return y12;
            }
            y10 = y6.k;
        }
    }

    public static final Object h(G g3) {
        Object objQ = g3.q();
        r rVar = objQ instanceof r ? (r) objQ : null;
        if (rVar != null) {
            return rVar.f11510n;
        }
        return null;
    }

    public static final androidx.compose.ui.node.M i(androidx.compose.ui.node.M m2) {
        androidx.compose.ui.node.B bP = m2.f11645i.f11682i;
        while (true) {
            androidx.compose.ui.node.B bP2 = bP.p();
            if ((bP2 != null ? bP2.f11559d : null) == null) {
                androidx.compose.ui.node.M mM0 = ((androidx.compose.ui.node.Y) bP.f11577z.f11667d).M0();
                kotlin.jvm.internal.h.d(mM0);
                return mM0;
            }
            androidx.compose.ui.node.B bP3 = bP.p();
            androidx.compose.ui.node.B b10 = bP3 != null ? bP3.f11559d : null;
            kotlin.jvm.internal.h.d(b10);
            if (b10.c) {
                bP = bP.p();
                kotlin.jvm.internal.h.d(bP);
            } else {
                androidx.compose.ui.node.B bP4 = bP.p();
                kotlin.jvm.internal.h.d(bP4);
                bP = bP4.f11559d;
                kotlin.jvm.internal.h.d(bP);
            }
        }
    }

    public static final androidx.compose.ui.p j(androidx.compose.ui.p pVar, p051dc.o oVar) {
        return pVar.f0(new LayoutElement(oVar));
    }

    public static final androidx.compose.ui.p k(androidx.compose.ui.p pVar, Object obj) {
        return pVar.f0(new LayoutIdElement(obj));
    }

    public static final androidx.compose.runtime.internal.a l(final androidx.compose.ui.p pVar) {
        return new androidx.compose.runtime.internal.a(-1586257396, new p051dc.o() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOf$1
            {
                super(3);
            }

            @Override // p051dc.o
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m306invokeDeg8D_g(((x0) obj).f10993a, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
            public final void m306invokeDeg8D_g(InterfaceC0683j interfaceC0683j, InterfaceC0683j interfaceC0683j2, int i3) {
                int i10 = ((C0691n) interfaceC0683j2).f10798P;
                androidx.compose.ui.p pVarC = androidx.compose.ui.a.c(interfaceC0683j2, pVar);
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(509942095);
                InterfaceC0776h.f11724n1.getClass();
                C0663c.R(c0691n, pVarC, C0775g.f11720d);
                Function2 function2 = C0775g.f11723g;
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i10))) {
                    d1.v(i10, c0691n, i10, function2);
                }
                c0691n.q(false);
            }
        }, true);
    }

    public static final androidx.compose.ui.p m(androidx.compose.ui.p pVar, Function1 function1) {
        return pVar.f0(new OnGloballyPositionedElement(function1));
    }

    public static final androidx.compose.ui.p n(androidx.compose.ui.p pVar, Function1 function1) {
        return pVar.f0(new Q(function1, AbstractC0825p0.f11982a));
    }

    public static final long o(InterfaceC0759p interfaceC0759p) {
        int i3 = F.c.f1552e;
        return interfaceC0759p.K(F.c.f1550b);
    }

    public static final long p(long j, long j2) {
        float fD = F.f.d(j);
        long j3 = Z.f11490a;
        if (j2 == j3) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * fD;
        float fB = F.f.b(j);
        if (j2 != j3) {
            return com.bumptech.glide.d.a(fIntBitsToFloat, Float.intBitsToFloat((int) (j2 & 4294967295L)) * fB);
        }
        throw new IllegalStateException("ScaleFactor is unspecified");
    }
}
