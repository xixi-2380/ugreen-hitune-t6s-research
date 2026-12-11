package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9799a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9800b = 12;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f9802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f9803f;

    static {
        float f10 = 16;
        c = f10;
        f9801d = f10;
        f9802e = f10;
        f9803f = f10;
    }

    public static final void a(final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2052297037);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.h(function5) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(function6) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
        } else {
            LayoutDirection layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            List listB0 = kotlin.collections.t.b0(function4, function5 == null ? AbstractC0597m0.f10329a : function5, function6 == null ? AbstractC0597m0.f10330b : function6, function2 == null ? AbstractC0597m0.c : function2, function3 == null ? AbstractC0597m0.f10331d : function3);
            c0691n.U(1361340338);
            boolean zF = c0691n.f(layoutDirection);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = new A1(layoutDirection, 0);
                c0691n.d0(objJ);
            }
            androidx.compose.ui.layout.L l3 = (androidx.compose.ui.layout.L) objJ;
            c0691n.q(false);
            c0691n.U(1399185516);
            androidx.compose.runtime.internal.a aVarF = AbstractC0760q.f(listB0);
            c0691n.U(1157296644);
            boolean zF2 = c0691n.f(l3);
            Object objJ2 = c0691n.J();
            if (zF2 || objJ2 == t3) {
                objJ2 = new androidx.compose.ui.layout.M(l3);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ2;
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, h10, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function7 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function7);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            aVarF.invoke(c0691n, 0);
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItemLayout$2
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
                    B1.a(function2, function3, function4, function5, function6, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void b(long j, final TypographyKeyTokens typographyKeyTokens, Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        long j2;
        final Function2 function3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1133967795);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.e(j) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(typographyKeyTokens) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function2) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
            j2 = j;
            function3 = function2;
        } else {
            j2 = j;
            AbstractC0581j.n(j2, Q3.a((O3) c0691n.k(Q3.f9996a), typographyKeyTokens), function2, c0691n, i10 & 910);
            function3 = function2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final long j3 = j2;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ListItemKt$ProvideTextStyleFromToken$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    B1.b(j3, typographyKeyTokens, function3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
