package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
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
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TooltipKt$RichTooltip$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $action;
    final /* synthetic */ C0623r2 $colors;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $text;
    final /* synthetic */ Function2 $title;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$RichTooltip$2(androidx.compose.ui.p pVar, Function2 function2, Function2 function3, androidx.compose.ui.graphics.W w, C0623r2 c0623r2, float f10, float f11, Function2 function4, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$title = function2;
        this.$action = function3;
        this.$shape = w;
        this.$colors = c0623r2;
        this.$tonalElevation = f10;
        this.$shadowElevation = f11;
        this.$text = function4;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.material3.TooltipKt$RichTooltip$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        float f10;
        float f11;
        int i11;
        androidx.compose.ui.graphics.W w;
        C0691n c0691n;
        androidx.compose.ui.graphics.W w3;
        float f12;
        float f13;
        Function2 function2;
        C0623r2 c0623r2;
        androidx.compose.ui.p pVar2 = this.$modifier;
        final Function2 function3 = this.$title;
        final Function2 function4 = this.$action;
        androidx.compose.ui.graphics.W wA = this.$shape;
        final C0623r2 c0623r3 = this.$colors;
        float f14 = this.$tonalElevation;
        float f15 = this.$shadowElevation;
        final Function2 function5 = this.$text;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f16 = G3.f9877a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1589779214);
        int i13 = i12 & 1;
        if (i13 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function3) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(function4) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n2.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n2.f(c0623r3)) ? 16384 : 8192;
        }
        int i16 = i12 & 32;
        int i17 = 196608;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 196608) == 0) {
            i17 = c0691n2.c(f14) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i17;
        }
        int i18 = i12 & 64;
        int i19 = 1572864;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 1572864) == 0) {
            i19 = c0691n2.c(f15) ? 1048576 : 524288;
            i10 |= i19;
        }
        if ((i12 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.h(function5) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n2.z()) {
            c0691n2.N();
            w3 = wA;
            f12 = f14;
            f13 = f15;
            c0691n = c0691n2;
            pVar = pVar2;
            c0623r2 = c0623r3;
            function2 = function4;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar3 = i13 != 0 ? androidx.compose.ui.m.f11532a : pVar2;
                if (i14 != 0) {
                    function3 = null;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if ((i12 & 8) != 0) {
                    c0691n2.U(1138709783);
                    wA = J2.a(p285y.P.f38648e, c0691n2);
                    c0691n2.q(false);
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    c0691n2.U(-1622312141);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    C0623r2 c0623r4 = c0562f0.f10209q0;
                    if (c0623r4 == null) {
                        c0623r4 = new C0623r2(AbstractC0572h0.c(c0562f0, p285y.P.c), AbstractC0572h0.c(c0562f0, p285y.P.f38651h), AbstractC0572h0.c(c0562f0, p285y.P.f38649f), AbstractC0572h0.c(c0562f0, p285y.P.f38645a));
                        c0562f0.f10209q0 = c0623r4;
                    }
                    c0623r3 = c0623r4;
                    c0691n2.q(false);
                    i10 = (-57345) & i10;
                }
                if (i16 != 0) {
                    f14 = p285y.P.f38647d;
                }
                if (i18 != 0) {
                    f15 = p285y.P.f38647d;
                }
                pVar = pVar3;
                f10 = f14;
                f11 = f15;
                i11 = i10;
                w = wA;
            } else {
                c0691n2.N();
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    i10 &= -57345;
                }
                f11 = f15;
                i11 = i10;
                pVar = pVar2;
                w = wA;
                f10 = f14;
            }
            c0691n2.r();
            int i20 = ((i11 >> 6) & 112) | 12582912;
            int i21 = i11 >> 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar, G3.c, G3.f9878b, G3.f9882g, 8), w, c0623r3.f10435a, 0L, f10, f11, null, androidx.compose.runtime.internal.b.b(c0691n2, 4342931, new Function2() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:23:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:25:0x00f3  */
                /* JADX WARN: Code duplicated, block: B:26:0x00f7  */
                /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                /* JADX WARN: Code duplicated, block: B:37:0x013d  */
                /* JADX WARN: Code duplicated, block: B:38:0x013f  */
                /* JADX WARN: Code duplicated, block: B:40:0x0142  */
                /* JADX WARN: Code duplicated, block: B:41:0x0144  */
                /* JADX WARN: Code duplicated, block: B:46:0x0155  */
                /* JADX WARN: Code duplicated, block: B:49:0x018b  */
                /* JADX WARN: Code duplicated, block: B:50:0x018f  */
                /* JADX WARN: Code duplicated, block: B:57:0x01af  */
                /* JADX WARN: Code duplicated, block: B:60:0x01dc  */
                /* JADX WARN: Code duplicated, block: B:61:0x01e0  */
                /* JADX WARN: Code duplicated, block: B:63:0x0216  */
                /* JADX WARN: Code duplicated, block: B:64:0x021a  */
                /* JADX WARN: Code duplicated, block: B:71:0x023a  */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                    Function2 function6;
                    int i23;
                    boolean z10;
                    boolean z11;
                    boolean z12;
                    androidx.compose.ui.p pVarQ;
                    int i24;
                    androidx.compose.runtime.H h10;
                    androidx.compose.runtime.H h11;
                    int i25;
                    boolean z13;
                    boolean z14;
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                    if ((i22 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.runtime.R0 r3 = Q3.f9996a;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(r3), p285y.P.f38646b);
                    androidx.compose.ui.text.B bA2 = Q3.a((O3) c0691n4.k(r3), p285y.P.f38650g);
                    androidx.compose.ui.text.B bA3 = Q3.a((O3) c0691n4.k(r3), p285y.P.f38652i);
                    float f17 = G3.f9883h;
                    androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarP = AbstractC0451b.p(mVar, f17, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    Function2 function7 = function3;
                    Function2 function8 = function4;
                    C0623r2 c0623r5 = c0623r3;
                    Function2 function9 = function5;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i26 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarP);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    Function2 function10 = C0775g.f11722f;
                    C0663c.R(c0691n4, hA, function10);
                    Function2 function11 = C0775g.f11721e;
                    C0663c.R(c0691n4, interfaceC0688l0M, function11);
                    Function2 function12 = C0775g.f11723g;
                    if (!c0691n4.f10797O) {
                        function6 = function9;
                        if (!kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i26))) {
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        c0691n4.U(-1216116120);
                        if (function7 == null) {
                            z10 = false;
                        } else {
                            androidx.compose.ui.p pVarR = AbstractC0451b.r(G3.f9884i, Float.NaN);
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            i23 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarR);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function10);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function11);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i23))) {
                                androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function12);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            z10 = false;
                            C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(c0623r5.c, AbstractC0640v0.f10525a), z3.f10598a.b(bA2)}, function7, c0691n4, 0);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                        c0691n4.q(z10);
                        if (function7 != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (function8 != null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z11 || z12) {
                            pVarQ = AbstractC0451b.q(AbstractC0451b.r(G3.j, Float.NaN), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, G3.k, 7);
                        } else {
                            pVarQ = AbstractC0451b.p(mVar, CropImageView.DEFAULT_ASPECT_RATIO, G3.f9880e, 1);
                        }
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        i24 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M3 = c0691n4.m();
                        androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarQ);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC2, function10);
                        C0663c.R(c0691n4, interfaceC0688l0M3, function11);
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i24))) {
                            androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function12);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL3, c0691n4, 0, 2058660585);
                        h10 = AbstractC0640v0.f10525a;
                        C0698q0 c0698q0F = androidx.compose.foundation.text.o.f(c0623r5.f10436b, h10);
                        h11 = z3.f10598a;
                        C0663c.b(new C0698q0[]{c0698q0F, h11.b(bA3)}, function6, c0691n4, 0);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        c0691n4.U(-8196376);
                        if (function8 == null) {
                            z14 = true;
                            z13 = false;
                        } else {
                            androidx.compose.ui.p pVarQ2 = AbstractC0451b.q(androidx.compose.foundation.layout.j0.g(mVar, G3.f9885l), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, G3.f9886m, 7);
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            i25 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M4 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarQ2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC3, function10);
                            C0663c.R(c0691n4, interfaceC0688l0M4, function11);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i25))) {
                                androidx.appcompat.widget.d1.v(i25, c0691n4, i25, function12);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL4, c0691n4, 0, 2058660585);
                            z13 = false;
                            C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(c0623r5.f10437d, h10), h11.b(bA)}, function8, c0691n4, 0);
                            z14 = true;
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                        androidx.appcompat.widget.d1.A(c0691n4, z13, z13, z14, z13);
                        c0691n4.q(z13);
                    }
                    function6 = function9;
                    androidx.appcompat.widget.d1.v(i26, c0691n4, i26, function12);
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    c0691n4.U(-1216116120);
                    if (function7 == null) {
                        z10 = false;
                    } else {
                        androidx.compose.ui.p pVarR2 = AbstractC0451b.r(G3.f9884i, Float.NaN);
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        i23 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M5 = c0691n4.m();
                        androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarR2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC4, function10);
                        C0663c.R(c0691n4, interfaceC0688l0M5, function11);
                        if (c0691n4.f10797O) {
                            androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function12);
                        } else {
                            androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function12);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL5, c0691n4, 0, 2058660585);
                        z10 = false;
                        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(c0623r5.c, AbstractC0640v0.f10525a), z3.f10598a.b(bA2)}, function7, c0691n4, 0);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                    c0691n4.q(z10);
                    if (function7 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (function8 != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                        pVarQ = AbstractC0451b.q(AbstractC0451b.r(G3.j, Float.NaN), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, G3.k, 7);
                    } else {
                        pVarQ = AbstractC0451b.q(AbstractC0451b.r(G3.j, Float.NaN), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, G3.k, 7);
                    }
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(iVar, false, c0691n4);
                    c0691n4.U(-1323940314);
                    i24 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M6 = c0691n4.m();
                    androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarQ);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC5, function10);
                    C0663c.R(c0691n4, interfaceC0688l0M6, function11);
                    if (c0691n4.f10797O) {
                        androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function12);
                    } else {
                        androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function12);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL6, c0691n4, 0, 2058660585);
                    h10 = AbstractC0640v0.f10525a;
                    C0698q0 c0698q0F2 = androidx.compose.foundation.text.o.f(c0623r5.f10436b, h10);
                    h11 = z3.f10598a;
                    C0663c.b(new C0698q0[]{c0698q0F2, h11.b(bA3)}, function6, c0691n4, 0);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    c0691n4.U(-8196376);
                    if (function8 == null) {
                        z14 = true;
                        z13 = false;
                    } else {
                        androidx.compose.ui.p pVarQ3 = AbstractC0451b.q(androidx.compose.foundation.layout.j0.g(mVar, G3.f9885l), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, G3.f9886m, 7);
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC6 = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        i25 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M7 = c0691n4.m();
                        androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarQ3);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC6, function10);
                        C0663c.R(c0691n4, interfaceC0688l0M7, function11);
                        if (c0691n4.f10797O) {
                            androidx.appcompat.widget.d1.v(i25, c0691n4, i25, function12);
                        } else {
                            androidx.appcompat.widget.d1.v(i25, c0691n4, i25, function12);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL7, c0691n4, 0, 2058660585);
                        z13 = false;
                        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(c0623r5.f10437d, h10), h11.b(bA)}, function8, c0691n4, 0);
                        z14 = true;
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                    androidx.appcompat.widget.d1.A(c0691n4, z13, z13, z14, z13);
                    c0691n4.q(z13);
                }
            }), c0691n, i20 | (57344 & i21) | (i21 & 458752), 72);
            w3 = w;
            f12 = f10;
            f13 = f11;
            function2 = function4;
            c0623r2 = c0623r3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TooltipKt$RichTooltip$2(pVar, function3, function2, w3, c0623r2, f12, f13, function5, iV, i12);
        }
    }
}
