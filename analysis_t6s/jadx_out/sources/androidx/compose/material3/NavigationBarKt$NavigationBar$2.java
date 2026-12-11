package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0456g;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationBarKt$NavigationBar$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBarKt$NavigationBar$2(androidx.compose.ui.p pVar, long j, long j2, float f10, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$tonalElevation = f10;
        this.$windowInsets = q0Var;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.material3.NavigationBarKt$NavigationBar$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        long j;
        float f10;
        long j2;
        C0691n c0691n;
        long j3;
        float f11;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long jD = this.$containerColor;
        long jA = this.$contentColor;
        float f12 = this.$tonalElevation;
        final androidx.compose.foundation.layout.q0 q0Var = this.$windowInsets;
        final p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f13 = AbstractC0544b2.f10111a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1596802123);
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
            i10 |= ((i11 & 4) == 0 && c0691n2.e(jA)) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.c(f12) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.f(q0Var)) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.h(oVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n2.z()) {
            c0691n2.N();
            j3 = jA;
            f11 = f12;
            c0691n = c0691n2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 2) != 0) {
                    float f14 = Y1.f10070a;
                    c0691n2.U(1528098623);
                    jD = AbstractC0572h0.d(p285y.D.f38531g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jA = AbstractC0572h0.a((C0562f0) c0691n2.k(AbstractC0572h0.f10251a), jD);
                    i10 &= -897;
                }
                if (i13 != 0) {
                    f12 = Y1.f10070a;
                }
                if ((i11 & 16) != 0) {
                    float f15 = Y1.f10070a;
                    c0691n2.U(-1938678202);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    androidx.compose.foundation.layout.P p3 = new androidx.compose.foundation.layout.P(c0454e, AbstractC0451b.f8685e | 32);
                    c0691n2.q(false);
                    i10 &= -57345;
                    pVar = pVar2;
                    j = jA;
                    f10 = f12;
                    q0Var = p3;
                    j2 = jD;
                }
                c0691n2.r();
                int i14 = i10 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVar, null, j2, j, f10, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 105663120, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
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
                        androidx.compose.ui.p pVarB = androidx.compose.foundation.selection.a.b(androidx.compose.foundation.layout.j0.b(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var), CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0544b2.f10111a, 1));
                        C0456g c0456g = AbstractC0460k.f8723a;
                        C0458i c0458iG = AbstractC0460k.g(AbstractC0544b2.f10112b);
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0458iG, hVar, c0691n4);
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
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i10 & 14) | 12582912 | (i14 & 896) | (i14 & 7168) | (i14 & 57344), 98);
                pVar2 = pVar;
                jD = j2;
                j3 = j;
                f11 = f10;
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
            j = jA;
            f10 = f12;
            c0691n2.r();
            int i15 = i10 << 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVar, null, j2, j, f10, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 105663120, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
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
                    androidx.compose.ui.p pVarB = androidx.compose.foundation.selection.a.b(androidx.compose.foundation.layout.j0.b(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var), CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0544b2.f10111a, 1));
                    C0456g c0456g = AbstractC0460k.f8723a;
                    C0458i c0458iG = AbstractC0460k.g(AbstractC0544b2.f10112b);
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0458iG, hVar, c0691n4);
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
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            }), c0691n, (i10 & 14) | 12582912 | (i15 & 896) | (i15 & 7168) | (i15 & 57344), 98);
            pVar2 = pVar;
            jD = j2;
            j3 = j;
            f11 = f10;
        }
        androidx.compose.foundation.layout.q0 q0Var2 = q0Var;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationBarKt$NavigationBar$2(pVar2, jD, j3, f11, q0Var2, oVar, iV, i11);
        }
    }
}
