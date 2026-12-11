package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0463n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0464o f8741a = new C0464o(androidx.compose.ui.b.f11017a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0462m f8742b = C0462m.f8737b;

    public static final void a(final androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-211209833);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(544976794);
            int i11 = c0691n.f10798P;
            androidx.compose.ui.p pVarC = androidx.compose.ui.a.c(c0691n, pVar);
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            final p051dc.a aVar = C0775g.f11719b;
            c0691n.U(1405779621);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(new p051dc.a() { // from class: androidx.compose.foundation.layout.BoxKt$Box$$inlined$Layout$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.h, java.lang.Object] */
                    @Override // p051dc.a
                    public final InterfaceC0776h invoke() {
                        return aVar.invoke();
                    }
                });
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, f8742b, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            C0663c.R(c0691n, pVarC, C0775g.f11720d);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                d1.v(i11, c0691n, i11, function2);
            }
            d1.z(c0691n, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.layout.BoxKt$Box$2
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
                    AbstractC0463n.a(pVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void b(androidx.compose.ui.layout.U u3, androidx.compose.ui.layout.V v3, androidx.compose.ui.layout.G g3, LayoutDirection layoutDirection, int i3, int i10, androidx.compose.ui.e eVar) {
        androidx.compose.ui.i iVar;
        Object objQ = g3.q();
        C0461l c0461l = objQ instanceof C0461l ? (C0461l) objQ : null;
        if (c0461l != null && (iVar = c0461l.f8734n) != null) {
            eVar = iVar;
        }
        androidx.compose.ui.layout.U.f(u3, v3, ((androidx.compose.ui.i) eVar).a(F0.a.a(v3.f11483a, v3.f11484b), F0.a.a(i3, i10), layoutDirection));
    }

    public static final androidx.compose.ui.layout.H c(androidx.compose.ui.e eVar, boolean z10, InterfaceC0683j interfaceC0683j) {
        androidx.compose.ui.layout.H h10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(56522820);
        if (!kotlin.jvm.internal.h.b(eVar, androidx.compose.ui.b.f11017a) || z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            c0691n.U(511388516);
            boolean zF = c0691n.f(boolValueOf) | c0691n.f(eVar);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new C0464o(eVar, z10);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            h10 = (androidx.compose.ui.layout.H) objJ;
        } else {
            h10 = f8741a;
        }
        c0691n.q(false);
        return h10;
    }
}
