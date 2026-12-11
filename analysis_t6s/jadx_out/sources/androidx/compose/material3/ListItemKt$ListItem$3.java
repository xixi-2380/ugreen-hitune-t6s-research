package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ListItemKt$ListItem$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0653y1 $colors;
    final /* synthetic */ Function2 $headlineContent;
    final /* synthetic */ Function2 $leadingContent;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function2 $overlineContent;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ Function2 $supportingContent;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ Function2 $trailingContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$ListItem$3(Function2 function2, androidx.compose.ui.p pVar, Function2 function3, Function2 function4, Function2 function5, Function2 function6, C0653y1 c0653y1, float f10, float f11, int i3, int i10) {
        super(2);
        this.$headlineContent = function2;
        this.$modifier = pVar;
        this.$overlineContent = function3;
        this.$supportingContent = function4;
        this.$leadingContent = function5;
        this.$trailingContent = function6;
        this.$colors = c0653y1;
        this.$tonalElevation = f10;
        this.$shadowElevation = f11;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r24v1, types: [androidx.compose.material3.ListItemKt$ListItem$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v10, types: [androidx.compose.material3.ListItemKt$ListItem$decoratedTrailingContent$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.material3.ListItemKt$ListItem$decoratedLeadingContent$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v13, types: [androidx.compose.material3.ListItemKt$ListItem$decoratedOverlineContent$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v15, types: [androidx.compose.material3.ListItemKt$ListItem$decoratedSupportingContent$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.material3.ListItemKt$ListItem$decoratedHeadlineContent$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        float f10;
        C0691n c0691n;
        C0653y1 c0653y1;
        float f11;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        androidx.compose.ui.p pVar;
        float f12;
        final Function2 function6 = this.$headlineContent;
        androidx.compose.ui.p pVar2 = this.$modifier;
        final Function2 function7 = this.$overlineContent;
        final Function2 function8 = this.$supportingContent;
        final Function2 function9 = this.$leadingContent;
        final Function2 function10 = this.$trailingContent;
        final C0653y1 c0653y2 = this.$colors;
        float f13 = this.$tonalElevation;
        float f14 = this.$shadowElevation;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f15 = B1.f9799a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1647707763);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(function6) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        int i14 = i12 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(function7) ? 256 : 128;
        }
        int i15 = i12 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.h(function8) ? 2048 : 1024;
        }
        int i16 = i12 & 16;
        if (i16 != 0) {
            i10 |= 24576;
            i11 = i16;
        } else {
            i11 = i16;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.h(function9) ? 16384 : 8192;
            }
        }
        int i17 = i12 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n2.h(function10) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i12 & 64) == 0 && c0691n2.f(c0653y2)) ? 1048576 : 524288;
        }
        int i19 = i12 & 128;
        if (i19 != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.c(f13) ? 8388608 : 4194304;
        }
        int i20 = i12 & 256;
        int i21 = 100663296;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 100663296) == 0) {
            i21 = c0691n2.c(f14) ? 67108864 : 33554432;
            i10 |= i21;
        }
        androidx.compose.ui.p pVar3 = pVar2;
        if ((i10 & 38347923) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            f12 = f14;
            f11 = f13;
            c0653y1 = c0653y2;
            function2 = function10;
            function3 = function9;
            function4 = function8;
            function5 = function7;
            pVar = pVar3;
        } else {
            c0691n2.P();
            int i22 = iV & 1;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            if (i22 == 0 || c0691n2.y()) {
                if (i13 != 0) {
                    pVar3 = mVar;
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i15 != 0) {
                    function8 = null;
                }
                if (i11 != 0) {
                    function9 = null;
                }
                if (i17 != 0) {
                    function10 = null;
                }
                if ((i12 & 64) != 0) {
                    float f16 = AbstractC0657z1.f10595a;
                    c0691n2.U(-352515689);
                    C0653y1 c0653y3 = new C0653y1(AbstractC0572h0.d(p285y.A.f38496a, c0691n2), AbstractC0572h0.d(p285y.A.j, c0691n2), AbstractC0572h0.d(p285y.A.f38504l, c0691n2), AbstractC0572h0.d(p285y.A.f38506n, c0691n2), AbstractC0572h0.d(p285y.A.f38508p, c0691n2), AbstractC0572h0.d(p285y.A.f38511s, c0691n2), C0737u.b(p285y.A.f38499e, AbstractC0572h0.d(p285y.A.f38498d, c0691n2)), C0737u.b(p285y.A.f38501g, AbstractC0572h0.d(p285y.A.f38500f, c0691n2)), C0737u.b(p285y.A.f38503i, AbstractC0572h0.d(p285y.A.f38502h, c0691n2)));
                    c0691n2.q(false);
                    i10 &= -3670017;
                    c0653y2 = c0653y3;
                }
                if (i19 != 0) {
                    f13 = AbstractC0657z1.f10595a;
                }
                if (i20 != 0) {
                    f14 = AbstractC0657z1.f10595a;
                }
                function7 = function7;
                f10 = f14;
                function8 = function8;
            } else {
                c0691n2.N();
                if ((i12 & 64) != 0) {
                    i10 &= -3670017;
                }
                f10 = f14;
            }
            androidx.compose.ui.p pVar4 = pVar3;
            float f17 = f13;
            c0691n2.r();
            final androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, -403249643, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$decoratedHeadlineContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    long j = c0653y2.f10566b;
                    ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.A.f38496a;
                    B1.b(j, p285y.A.k, function6, interfaceC0683j2, 48);
                }
            });
            final androidx.compose.runtime.internal.a aVarB2 = function8 != null ? androidx.compose.runtime.internal.b.b(c0691n2, -1020860251, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$decoratedSupportingContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    long j = c0653y2.f10568e;
                    ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.A.f38496a;
                    B1.b(j, p285y.A.f38509q, function8, interfaceC0683j2, 48);
                }
            }) : null;
            final androidx.compose.runtime.internal.a aVarB3 = function7 != null ? androidx.compose.runtime.internal.b.b(c0691n2, -764441232, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$decoratedOverlineContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    long j = c0653y2.f10567d;
                    ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.A.f38496a;
                    B1.b(j, p285y.A.f38507o, function7, interfaceC0683j2, 48);
                }
            }) : null;
            final androidx.compose.runtime.internal.a aVarB4 = function9 != null ? androidx.compose.runtime.internal.b.b(c0691n2, 1400509200, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$decoratedLeadingContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.ui.m.f11532a, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, B1.f9802e, CropImageView.DEFAULT_ASPECT_RATIO, 11);
                    C0653y1 c0653y4 = c0653y2;
                    Function2 function11 = function9;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i24 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function12 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i24))) {
                        androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function12);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    C0663c.a(androidx.compose.foundation.text.o.f(c0653y4.c, AbstractC0640v0.f10525a), function11, c0691n4, 8);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            }) : null;
            final androidx.compose.runtime.internal.a aVarB5 = function10 != null ? androidx.compose.runtime.internal.b.b(c0691n2, 1512306332, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$decoratedTrailingContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.ui.m.f11532a, B1.f9803f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
                    C0653y1 c0653y4 = c0653y2;
                    Function2 function11 = function10;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i24 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function12 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i24))) {
                        androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function12);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    B1.b(c0653y4.f10569f, p285y.A.f38512t, function11, c0691n4, 48);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            }) : null;
            androidx.compose.ui.p pVarF0 = androidx.compose.ui.semantics.n.b(mVar, true, new Function1() { // from class: androidx.compose.material3.ListItemKt$ListItem$1
                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }
            }).f0(pVar4);
            float f18 = AbstractC0657z1.f10595a;
            int i23 = i10 >> 9;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVarF0, J2.a(p285y.A.c, c0691n2), c0653y2.f10565a, c0653y2.f10566b, f17, f10, null, androidx.compose.runtime.internal.b.b(c0691n2, 1502590376, new Function2() { // from class: androidx.compose.material3.ListItemKt$ListItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i24) {
                    if ((i24 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    B1.a(aVarB4, aVarB5, aVarB, aVarB3, aVarB2, interfaceC0683j2, 384);
                }
            }), c0691n, (57344 & i23) | 12582912 | (i23 & 458752), 64);
            c0653y1 = c0653y2;
            f11 = f17;
            function2 = function10;
            function3 = function9;
            function4 = function8;
            function5 = function7;
            pVar = pVar4;
            f12 = f10;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ListItemKt$ListItem$3(function6, pVar, function5, function4, function3, function2, c0653y1, f11, f12, iV, i12);
        }
    }
}
