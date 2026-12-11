package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2192g;
import p285y.AbstractC2193h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class DatePickerDialog_androidKt$DatePickerDialog$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0656z0 $colors;
    final /* synthetic */ Function2 $confirmButton;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Function2 $dismissButton;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ androidx.compose.ui.window.j $properties;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerDialog_androidKt$DatePickerDialog$2(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, Function2 function3, androidx.compose.ui.graphics.W w, float f10, C0656z0 c0656z0, androidx.compose.ui.window.j jVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$onDismissRequest = aVar;
        this.$confirmButton = function2;
        this.$modifier = pVar;
        this.$dismissButton = function3;
        this.$shape = w;
        this.$tonalElevation = f10;
        this.$colors = c0656z0;
        this.$properties = jVar;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        p051dc.o oVar;
        Function2 function2;
        p051dc.a aVar;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.window.j jVar;
        C0691n c0691n;
        Function2 function3;
        androidx.compose.ui.graphics.W w;
        float f10;
        C0656z0 c0656z0;
        p051dc.a aVar2 = this.$onDismissRequest;
        final Function2 function4 = this.$confirmButton;
        androidx.compose.ui.p pVar2 = this.$modifier;
        Function2 function5 = this.$dismissButton;
        androidx.compose.ui.graphics.W wA = this.$shape;
        float f11 = this.$tonalElevation;
        C0656z0 c0656z0C = this.$colors;
        androidx.compose.ui.window.j jVar2 = this.$properties;
        final p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        androidx.compose.foundation.layout.W w3 = B0.f9797a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-36517340);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function4) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar2) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.h(function5) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.f(wA)) ? 16384 : 8192;
        }
        int i14 = i11 & 32;
        int i15 = 196608;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 196608) == 0) {
            i15 = c0691n2.c(f11) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i15;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i11 & 64) == 0 && c0691n2.f(c0656z0C)) ? 1048576 : 524288;
        }
        int i16 = i11 & 128;
        int i17 = 12582912;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 12582912) == 0) {
            i17 = c0691n2.f(jVar2) ? 8388608 : 4194304;
            i10 |= i17;
        }
        if ((i11 & 256) != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n2.h(oVar2) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            function2 = function4;
            c0691n = c0691n2;
            oVar = oVar2;
            aVar = aVar2;
            jVar = jVar2;
            c0656z0 = c0656z0C;
            f10 = f11;
            w = wA;
            function3 = function5;
            pVar = pVar2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if ((i11 & 16) != 0) {
                    A0 a2 = A0.f9781a;
                    c0691n2.U(700927667);
                    wA = J2.a(AbstractC2192g.f38844d, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if (i14 != 0) {
                    f11 = A0.f9782b;
                }
                if ((i11 & 64) != 0) {
                    A0 a10 = A0.f9781a;
                    c0656z0C = A0.c(c0691n2);
                    i10 &= -3670017;
                }
                if (i16 != 0) {
                    jVar2 = new androidx.compose.ui.window.j(SecureFlagPolicy.Inherit, false);
                }
            } else {
                c0691n2.N();
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 64) != 0) {
                    i10 &= -3670017;
                }
            }
            final C0656z0 c0656z1 = c0656z0C;
            final Function2 function6 = function5;
            androidx.compose.ui.p pVar3 = pVar2;
            androidx.compose.ui.window.j jVar3 = jVar2;
            c0691n2.r();
            final androidx.compose.ui.graphics.W w10 = wA;
            final float f12 = f11;
            oVar = oVar2;
            function2 = function4;
            aVar = aVar2;
            AbstractC0606o.a(aVar, androidx.compose.foundation.layout.j0.q(pVar3), jVar3, androidx.compose.runtime.internal.b.b(c0691n2, -10625622, new Function2() { // from class: androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i18) {
                    if ((i18 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarE = androidx.compose.foundation.layout.j0.e(androidx.compose.foundation.layout.j0.k(androidx.compose.ui.m.f11532a, AbstractC2192g.f38845e), CropImageView.DEFAULT_ASPECT_RATIO, AbstractC2192g.c, 1);
                    androidx.compose.ui.graphics.W w11 = w10;
                    long j = c0656z1.f10575a;
                    float f13 = f12;
                    final p051dc.o oVar3 = oVar2;
                    final Function2 function7 = function6;
                    final Function2 function8 = function4;
                    AbstractC0550c3.a(pVarE, w11, j, 0L, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1706202235, new Function2() { // from class: androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1$1$1$1$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0455f c0455f = AbstractC0460k.f8728g;
                            p051dc.o oVar4 = oVar3;
                            final Function2 function9 = function7;
                            final Function2 function10 = function8;
                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                            c0691n5.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, androidx.compose.ui.b.f11025l, c0691n5);
                            c0691n5.U(-1323940314);
                            int i20 = c0691n5.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar3 = C0775g.f11719b;
                            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
                            c0691n5.X();
                            if (c0691n5.f10797O) {
                                c0691n5.l(aVar3);
                            } else {
                                c0691n5.g0();
                            }
                            Function2 function11 = C0775g.f11722f;
                            C0663c.R(c0691n5, hA, function11);
                            Function2 function12 = C0775g.f11721e;
                            C0663c.R(c0691n5, interfaceC0688l0M, function12);
                            Function2 function13 = C0775g.f11723g;
                            if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i20))) {
                                androidx.appcompat.widget.d1.v(i20, c0691n5, i20, function13);
                            }
                            androidx.appcompat.widget.d1.y(c0691n5, aVarL, c0691n5, 0, 2058660585);
                            C0470v c0470v = C0470v.f8785a;
                            oVar4.invoke(c0470v, c0691n5, 6);
                            androidx.compose.ui.p pVarM = AbstractC0451b.m(c0470v.a(mVar, androidx.compose.ui.b.f11027n), B0.f9797a);
                            c0691n5.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n5);
                            c0691n5.U(-1323940314);
                            int i21 = c0691n5.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n5.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarM);
                            c0691n5.X();
                            if (c0691n5.f10797O) {
                                c0691n5.l(aVar3);
                            } else {
                                c0691n5.g0();
                            }
                            C0663c.R(c0691n5, hC, function11);
                            C0663c.R(c0691n5, interfaceC0688l0M2, function12);
                            if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i21))) {
                                androidx.appcompat.widget.d1.v(i21, c0691n5, i21, function13);
                            }
                            androidx.appcompat.widget.d1.y(c0691n5, aVarL2, c0691n5, 0, 2058660585);
                            AbstractC0581j.n(AbstractC0572h0.d(AbstractC2193h.f38866a, c0691n5), Q3.a((O3) c0691n5.k(Q3.f9996a), AbstractC2193h.f38867b), androidx.compose.runtime.internal.b.b(c0691n5, 1174914401, new Function2() { // from class: androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1$1$1$1$1$1, kotlin.jvm.internal.Lambda] */
                                public final void invoke(InterfaceC0683j interfaceC0683j4, int i22) {
                                    if ((i22 & 3) == 2) {
                                        C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                        if (c0691n6.z()) {
                                            c0691n6.N();
                                            return;
                                        }
                                    }
                                    float f14 = B0.f9798b;
                                    float f15 = B0.c;
                                    final Function2 function14 = function9;
                                    final Function2 function15 = function10;
                                    AbstractC0551d.b(f14, f15, androidx.compose.runtime.internal.b.b(interfaceC0683j4, -330605494, new Function2() { // from class: androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1$1$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(InterfaceC0683j interfaceC0683j5, int i23) {
                                            if ((i23 & 3) == 2) {
                                                C0691n c0691n7 = (C0691n) interfaceC0683j5;
                                                if (c0691n7.z()) {
                                                    c0691n7.N();
                                                    return;
                                                }
                                            }
                                            Function2 function16 = function14;
                                            C0691n c0691n8 = (C0691n) interfaceC0683j5;
                                            c0691n8.U(1914517404);
                                            if (function16 != null) {
                                                function16.invoke(c0691n8, 0);
                                            }
                                            c0691n8.q(false);
                                            function15.invoke(c0691n8, 0);
                                        }
                                    }), interfaceC0683j4, 438);
                                }
                            }), c0691n5, 384);
                            androidx.appcompat.widget.d1.A(c0691n5, false, true, false, false);
                            androidx.appcompat.widget.d1.A(c0691n5, false, true, false, false);
                        }
                    }), interfaceC0683j2, 12582918, 104);
                }
            }), c0691n2, (i10 & 14) | 3072 | ((i10 >> 15) & 896), 0);
            pVar = pVar3;
            jVar = jVar3;
            c0691n = c0691n2;
            function3 = function6;
            w = w10;
            f10 = f12;
            c0656z0 = c0656z1;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new DatePickerDialog_androidKt$DatePickerDialog$2(aVar, function2, pVar, function3, w, f10, c0656z0, jVar, oVar, iV, i11);
        }
    }
}
