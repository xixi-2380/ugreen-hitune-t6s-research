package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationRailKt$NavigationRail$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ p051dc.o $header;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$2(androidx.compose.ui.p pVar, long j, long j2, p051dc.o oVar, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar2, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$header = oVar;
        this.$windowInsets = q0Var;
        this.$content = oVar2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.material3.NavigationRailKt$NavigationRail$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        long j;
        long j2;
        C0691n c0691n;
        long j3;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long jD = this.$containerColor;
        long jB = this.$contentColor;
        final p051dc.o oVar = this.$header;
        final androidx.compose.foundation.layout.q0 q0Var = this.$windowInsets;
        final p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0569g2.f10230a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(118552648);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i11 & 2) == 0 && c0691n2.e(jD)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n2.e(jB)) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.h(oVar) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.f(q0Var)) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.h(oVar2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n2.z()) {
            c0691n2.N();
            j3 = jB;
            c0691n = c0691n2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 2) != 0) {
                    c0691n2.U(-1949394041);
                    jD = AbstractC0572h0.d(p285y.F.f38550g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n2);
                    i10 &= -897;
                }
                if (i13 != 0) {
                    oVar = null;
                }
                if ((i11 & 16) != 0) {
                    c0691n2.U(-1546379058);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    androidx.compose.foundation.layout.P p3 = new androidx.compose.foundation.layout.P(c0454e, AbstractC0451b.f8686f | AbstractC0451b.f8682a);
                    c0691n2.q(false);
                    i10 &= -57345;
                    pVar = pVar2;
                    j = jB;
                    q0Var = p3;
                    j2 = jD;
                }
                c0691n2.r();
                int i14 = i10 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVar, null, j2, j, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -2092683357, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                        if ((i15 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarP = androidx.compose.foundation.layout.j0.p(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8718b, q0Var), p285y.F.f38551h, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                        float f11 = AbstractC0569g2.f10230a;
                        androidx.compose.ui.p pVarB = androidx.compose.foundation.selection.a.b(AbstractC0451b.p(pVarP, CropImageView.DEFAULT_ASPECT_RATIO, f11, 1));
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0458i c0458iG = AbstractC0460k.g(f11);
                        p051dc.o oVar3 = oVar;
                        p051dc.o oVar4 = oVar2;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0458iG, gVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i16 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                            androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        c0691n4.U(716053806);
                        C0470v c0470v = C0470v.f8785a;
                        if (oVar3 != null) {
                            oVar3.invoke(c0470v, c0691n4, 6);
                            AbstractC0451b.d(c0691n4, androidx.compose.foundation.layout.j0.c(androidx.compose.ui.m.f11532a, AbstractC0569g2.f10231b));
                        }
                        c0691n4.q(false);
                        oVar4.invoke(c0470v, c0691n4, 6);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                }), c0691n, 12582912 | (i10 & 14) | (i14 & 896) | (i14 & 7168), UMErrorCode.E_UM_BE_FILE_OVERSIZE);
                pVar2 = pVar;
                jD = j2;
                j3 = j;
            } else {
                c0691n2.N();
                if ((i11 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
            }
            pVar = pVar2;
            j2 = jD;
            j = jB;
            c0691n2.r();
            int i15 = i10 << 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVar, null, j2, j, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -2092683357, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    if ((i16 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarP = androidx.compose.foundation.layout.j0.p(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8718b, q0Var), p285y.F.f38551h, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    float f11 = AbstractC0569g2.f10230a;
                    androidx.compose.ui.p pVarB = androidx.compose.foundation.selection.a.b(AbstractC0451b.p(pVarP, CropImageView.DEFAULT_ASPECT_RATIO, f11, 1));
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                    C0458i c0458iG = AbstractC0460k.g(f11);
                    p051dc.o oVar3 = oVar;
                    p051dc.o oVar4 = oVar2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0458iG, gVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i17 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i17))) {
                        androidx.appcompat.widget.d1.v(i17, c0691n4, i17, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    c0691n4.U(716053806);
                    C0470v c0470v = C0470v.f8785a;
                    if (oVar3 != null) {
                        oVar3.invoke(c0470v, c0691n4, 6);
                        AbstractC0451b.d(c0691n4, androidx.compose.foundation.layout.j0.c(androidx.compose.ui.m.f11532a, AbstractC0569g2.f10231b));
                    }
                    c0691n4.q(false);
                    oVar4.invoke(c0470v, c0691n4, 6);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            }), c0691n, 12582912 | (i10 & 14) | (i15 & 896) | (i15 & 7168), UMErrorCode.E_UM_BE_FILE_OVERSIZE);
            pVar2 = pVar;
            jD = j2;
            j3 = j;
        }
        p051dc.o oVar3 = oVar;
        androidx.compose.foundation.layout.q0 q0Var2 = q0Var;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationRailKt$NavigationRail$2(pVar2, jD, j3, oVar3, q0Var2, oVar2, iV, i11);
        }
    }
}
