package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import java.util.List;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9785a = 8;

    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final Function2 function2, final Function2 function3, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1464121570);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
            androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.ui.m.f11532a, I.f9898b);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            z3.a(Q3.a((O3) c0691n.k(Q3.f9996a), p285y.J.f38573e), androidx.compose.runtime.internal.b.b(c0691n, 1420592651, new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1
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
                    if ((i12 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    Object objJ = androidx.appcompat.widget.d1.j(c0691n3, 773894976, -492369756);
                    Object obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n3), c0691n3);
                    }
                    c0691n3.q(false);
                    kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
                    Object objI = androidx.appcompat.widget.d1.i(-1468900584, c0691n3, false);
                    if (objI == obj) {
                        objI = new C0654y2(eVar);
                        c0691n3.d0(objI);
                    }
                    C0654y2 c0654y2 = (C0654y2) objI;
                    c0691n3.q(false);
                    androidx.compose.ui.p pVarJ = AbstractC0451b.j(IntrinsicSize.Min);
                    List listB0 = kotlin.collections.t.b0(function2, function3);
                    c0691n3.U(1399185516);
                    androidx.compose.runtime.internal.a aVarF = AbstractC0760q.f(listB0);
                    c0691n3.U(1157296644);
                    boolean zF = c0691n3.f(c0654y2);
                    Object objJ2 = c0691n3.J();
                    if (zF || objJ2 == obj) {
                        objJ2 = new androidx.compose.ui.layout.M(c0654y2);
                        c0691n3.d0(objJ2);
                    }
                    c0691n3.q(false);
                    androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ2;
                    c0691n3.U(-1323940314);
                    int i13 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarJ);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, h10, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M2, C0775g.f11721e);
                    Function2 function5 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n3, i13, function5);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL2, c0691n3, 0, 2058660585);
                    aVarF.invoke(c0691n3, 0);
                    c0691n3.q(false);
                    c0691n3.q(true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                }
            }), c0691n, 48);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$2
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
                    A2.a(function2, function3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final androidx.compose.runtime.Z b(androidx.compose.foundation.interaction.m mVar, C0691n c0691n, int i3) {
        Object objJ = androidx.appcompat.widget.d1.j(c0691n, 281890131, -1372284393);
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.I(0);
            c0691n.d0(objJ);
        }
        androidx.compose.runtime.Z z10 = (androidx.compose.runtime.Z) objJ;
        c0691n.q(false);
        c0691n.U(-1372284334);
        boolean z11 = (((i3 & 14) ^ 6) > 4 && c0691n.f(mVar)) || (i3 & 6) == 4;
        Object objJ2 = c0691n.J();
        if (z11 || objJ2 == t3) {
            objJ2 = new SegmentedButtonKt$interactionCountAsState$1$1(mVar, z10, null);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.e(c0691n, mVar, (Function2) objJ2);
        c0691n.q(false);
        return z10;
    }
}
