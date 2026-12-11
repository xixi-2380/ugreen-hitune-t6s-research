package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class Tooltip_androidKt$PlainTooltip$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ S $caretProperties;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ T $this_PlainTooltip;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip_androidKt$PlainTooltip$2(T t3, androidx.compose.ui.p pVar, S s10, androidx.compose.ui.graphics.W w, long j, long j2, float f10, float f11, Function2 function2, int i3, int i10) {
        super(2);
        this.$this_PlainTooltip = t3;
        this.$modifier = pVar;
        this.$caretProperties = s10;
        this.$shape = w;
        this.$contentColor = j;
        this.$containerColor = j2;
        this.$tonalElevation = f10;
        this.$shadowElevation = f11;
        this.$content = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.graphics.W w;
        float f10;
        float f11;
        C0691n c0691n;
        long j;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.graphics.W w3;
        long j2;
        float f12;
        float f13;
        T t3 = this.$this_PlainTooltip;
        androidx.compose.ui.p pVar3 = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$shape;
        final long jD = this.$contentColor;
        long jD2 = this.$containerColor;
        float f14 = this.$tonalElevation;
        float f15 = this.$shadowElevation;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(419109811);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = ((iV & 8) == 0 ? c0691n2.f(t3) : c0691n2.h(t3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar3) ? 32 : 16;
        }
        if ((i11 & 2) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(null) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n2.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n2.e(jD)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.e(jD2)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i13 = i11 & 32;
        int i14 = 1572864;
        if (i13 != 0) {
            i10 |= i14;
        } else if ((iV & 1572864) == 0) {
            i14 = c0691n2.c(f14) ? 1048576 : 524288;
            i10 |= i14;
        }
        int i15 = i11 & 64;
        if (i15 != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.c(f15) ? 8388608 : 4194304;
        }
        if ((i11 & 128) != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n2.h(function2) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            f13 = f15;
            c0691n = c0691n2;
            f12 = f14;
            j2 = jD2;
            j = jD;
            w3 = wA;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i12 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if ((i11 & 4) != 0) {
                    c0691n2.U(49570325);
                    wA = J2.a(p285y.M.f38632b, c0691n2);
                    c0691n2.q(false);
                    i10 &= -7169;
                }
                if ((i11 & 8) != 0) {
                    c0691n2.U(-1982928937);
                    jD = AbstractC0572h0.d(p285y.M.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if ((i11 & 16) != 0) {
                    c0691n2.U(102696215);
                    jD2 = AbstractC0572h0.d(p285y.M.f38631a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                }
                if (i13 != 0) {
                    f14 = 0;
                }
                if (i15 != 0) {
                    f15 = 0;
                }
                pVar = pVar4;
                w = wA;
                f10 = f14;
                f11 = f15;
            } else {
                c0691n2.N();
                if ((i11 & 4) != 0) {
                    i10 &= -7169;
                }
                if ((i11 & 8) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -458753;
                }
                w = wA;
                f10 = f14;
                f11 = f15;
                pVar = pVar3;
            }
            c0691n2.r();
            c0691n2.U(2067440203);
            c0691n2.q(false);
            int i16 = i10 >> 6;
            long j3 = jD2;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVar, w, j3, 0L, f10, f11, null, androidx.compose.runtime.internal.b.b(c0691n2, -705895688, new Function2() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    if ((i17 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    float f16 = G3.c;
                    float f17 = G3.f9879d;
                    androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, f16, G3.f9878b, f17, 8), G3.f9881f);
                    long j9 = jD;
                    Function2 function3 = function2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i18 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i18))) {
                        androidx.appcompat.widget.d1.v(i18, c0691n4, i18, function4);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(j9, AbstractC0640v0.f10525a), z3.f10598a.b(Q3.a((O3) c0691n4.k(Q3.f9996a), p285y.M.f38633d))}, function3, c0691n4, 0);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            }), c0691n, (i16 & 112) | 12582912 | ((i10 >> 9) & 896) | (57344 & i16) | (i16 & 458752), 72);
            j = jD;
            pVar2 = pVar;
            w3 = w;
            j2 = j3;
            f12 = f10;
            f13 = f11;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Tooltip_androidKt$PlainTooltip$2(t3, pVar2, null, w3, j, j2, f12, f13, function2, iV, i11);
        }
    }
}
