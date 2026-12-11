package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0375c;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationRailKt$NavigationRailItem$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $alwaysShowLabel;
    final /* synthetic */ C0564f2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRailItem$3(boolean z10, p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z11, Function2 function3, boolean z12, C0564f2 c0564f2, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$icon = function2;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$label = function3;
        this.$alwaysShowLabel = z12;
        this.$colors = c0564f2;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v25, types: [androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function2 function2;
        boolean z10;
        final androidx.compose.ui.graphics.W wA;
        C0691n c0691n;
        androidx.compose.foundation.interaction.m mVar;
        p051dc.a aVar;
        Function2 function3;
        int i11;
        C0564f2 c0564f2;
        boolean z11;
        androidx.compose.ui.p pVar;
        boolean z12;
        boolean z13 = this.$selected;
        p051dc.a aVar2 = this.$onClick;
        final Function2 function4 = this.$icon;
        androidx.compose.ui.p pVar2 = this.$modifier;
        boolean z14 = this.$enabled;
        Function2 function5 = this.$label;
        boolean z15 = this.$alwaysShowLabel;
        C0564f2 c0564f3 = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0569g2.f10230a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1533971045);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z13) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar2) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(function4) ? 256 : 128;
        }
        int i13 = i12 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.f(pVar2) ? 2048 : 1024;
        }
        int i14 = i12 & 16;
        if (i14 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.g(z14) ? 16384 : 8192;
        }
        int i15 = i12 & 32;
        int i16 = 196608;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 196608) == 0) {
            i16 = c0691n2.h(function5) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i16;
        }
        int i17 = i12 & 64;
        int i18 = 1572864;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 1572864) == 0) {
            i18 = c0691n2.g(z15) ? 1048576 : 524288;
            i10 |= i18;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i12 & 128) == 0 && c0691n2.f(c0564f3)) ? 8388608 : 4194304;
        }
        int i19 = i12 & 256;
        int i20 = 100663296;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 100663296) == 0) {
            i20 = c0691n2.f(mVar2) ? 67108864 : 33554432;
            i10 |= i20;
        }
        androidx.compose.ui.p pVar3 = pVar2;
        if ((i10 & 38347923) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            z12 = z14;
            aVar = aVar2;
            z11 = z15;
            z10 = z13;
            function2 = function4;
            i11 = iV;
            c0691n = c0691n2;
            mVar = mVar2;
            c0564f2 = c0564f3;
            function3 = function5;
            pVar = pVar3;
        } else {
            c0691n2.P();
            int i21 = iV & 1;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i21 == 0 || c0691n2.y()) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    z14 = true;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i17 != 0) {
                    z15 = true;
                }
                if ((i12 & 128) != 0) {
                    c0691n2.U(-2014332261);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    C0564f2 c0564f4 = c0562f0.f10196i0;
                    if (c0564f4 == null) {
                        long jC = AbstractC0572h0.c(c0562f0, p285y.F.f38545a);
                        long jC2 = AbstractC0572h0.c(c0562f0, p285y.F.f38549f);
                        long jC3 = AbstractC0572h0.c(c0562f0, p285y.F.f38546b);
                        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.F.j;
                        long jC4 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        ColorSchemeKeyTokens colorSchemeKeyTokens2 = p285y.F.k;
                        C0564f2 c0564f5 = new C0564f2(jC, jC2, jC3, jC4, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2)));
                        c0562f0.f10196i0 = c0564f5;
                        c0564f3 = c0564f5;
                    } else {
                        c0564f3 = c0564f4;
                    }
                    c0691n2.q(false);
                    i10 &= -29360129;
                } else {
                    z13 = z13;
                }
                if (i19 != 0) {
                    c0691n2.U(-1687813390);
                    Object objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i12 & 128) != 0) {
                    i10 &= -29360129;
                }
                z13 = z13;
            }
            final Function2 function6 = function5;
            final boolean z16 = z15;
            final C0564f2 c0564f6 = c0564f3;
            final boolean z17 = z14;
            c0691n2.r();
            final boolean z18 = z13;
            function2 = function4;
            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, -1023357515, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                private static final long invoke$lambda$0(androidx.compose.runtime.Q0 q3) {
                    return ((C0737u) q3.getValue()).f11265a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                    long j;
                    if ((i22 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0564f2 c0564f7 = c0564f6;
                    boolean z19 = z18;
                    boolean z20 = z17;
                    c0564f7.getClass();
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(2131995553);
                    if (z20) {
                        j = z19 ? c0564f7.f10219a : c0564f7.f10221d;
                    } else {
                        j = c0564f7.f10223f;
                    }
                    androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(j, AbstractC0374b.x(150, 0, null, 6), c0691n4, 48);
                    c0691n4.q(false);
                    Function2 function7 = function6;
                    androidx.compose.ui.p pVarA = androidx.compose.ui.m.f11532a;
                    if (function7 != null && (z16 || z18)) {
                        pVarA = androidx.compose.ui.semantics.n.a(pVarA, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }
                        });
                    }
                    Function2 function8 = function4;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i23 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar3);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function9 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i23))) {
                        androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function9);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    C0663c.a(androidx.compose.foundation.text.o.f(invoke$lambda$0(q0A), AbstractC0640v0.f10525a), function8, c0691n4, 8);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            });
            androidx.compose.runtime.internal.a aVarB2 = function6 != null ? androidx.compose.runtime.internal.b.b(c0691n2, -105269599, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                private static final long invoke$lambda$0(androidx.compose.runtime.Q0 q3) {
                    return ((C0737u) q3.getValue()).f11265a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                    long j;
                    if ((i22 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(Q3.f9996a), p285y.F.f38553l);
                    C0564f2 c0564f7 = c0564f6;
                    boolean z19 = z18;
                    boolean z20 = z17;
                    c0564f7.getClass();
                    c0691n4.U(-758555563);
                    if (z20) {
                        j = z19 ? c0564f7.f10220b : c0564f7.f10222e;
                    } else {
                        j = c0564f7.f10224g;
                    }
                    androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(j, AbstractC0374b.x(150, 0, null, 6), c0691n4, 48);
                    c0691n4.q(false);
                    AbstractC0581j.n(invoke$lambda$0(q0A), bA, function6, interfaceC0683j2, 0);
                }
            }) : null;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            androidx.compose.ui.p pVar4 = pVar3;
            androidx.compose.ui.p pVarB = androidx.compose.foundation.layout.j0.b(androidx.compose.foundation.selection.a.a(pVar4, z18, mVar3, null, z17, new androidx.compose.ui.semantics.h(4), aVar2), CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0569g2.f10232d, 1);
            float f11 = AbstractC0569g2.c;
            androidx.compose.ui.p pVarP = androidx.compose.foundation.layout.j0.p(pVarB, f11, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
            c0691n2.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, true, c0691n2);
            c0691n2.U(-1323940314);
            int i22 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            z10 = z18;
            p051dc.a aVar3 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarP);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar3);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, hC, C0775g.f11722f);
            C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
            Function2 function7 = C0775g.f11723g;
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i22))) {
                androidx.appcompat.widget.d1.v(i22, c0691n2, i22, function7);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
            final androidx.compose.runtime.Q0 q0B = AbstractC0375c.b(z10 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0374b.x(150, 0, null, 6), c0691n2, 48);
            T.b bVar = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
            long jB = p000a.a.b((bVar.L(f11) - bVar.L(p285y.F.f38548e)) / 2, CropImageView.DEFAULT_ASPECT_RATIO);
            c0691n2.U(1104517079);
            boolean zE = ((234881024 & i10) == 67108864) | c0691n2.e(jB);
            Object objJ2 = c0691n2.J();
            if (zE || objJ2 == t3) {
                objJ2 = new G1(mVar3, jB);
                c0691n2.d0(objJ2);
            }
            final G1 g3 = (G1) objJ2;
            c0691n2.q(false);
            if (function6 != null) {
                c0691n2.U(1104517249);
                wA = J2.a(p285y.F.f38547d, c0691n2);
                c0691n2.q(false);
            } else {
                c0691n2.U(1104517326);
                wA = J2.a(p285y.F.f38555n, c0691n2);
                c0691n2.q(false);
            }
            androidx.compose.runtime.internal.a aVarB3 = androidx.compose.runtime.internal.b.b(c0691n2, 211026382, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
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
                    AbstractC0463n.a(androidx.compose.foundation.Q.a(androidx.compose.ui.draw.f.b(AbstractC0760q.k(androidx.compose.ui.m.f11532a, "indicatorRipple"), wA), g3, androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, interfaceC0683j2, 0, 7)), interfaceC0683j2, 0);
                }
            });
            androidx.compose.runtime.internal.a aVarB4 = androidx.compose.runtime.internal.b.b(c0691n2, -1862011490, new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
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
                    androidx.compose.ui.p pVarK = AbstractC0760q.k(androidx.compose.ui.m.f11532a, "indicator");
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(540475060);
                    boolean zF = c0691n4.f(q0B);
                    final androidx.compose.runtime.Q0 q3 = q0B;
                    Object objJ3 = c0691n4.J();
                    if (zF || objJ3 == C0681i.f10754a) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.graphics.D) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.graphics.D d10) {
                                ((androidx.compose.ui.graphics.T) d10).a(((Number) q3.getValue()).floatValue());
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    c0691n4.q(false);
                    AbstractC0463n.a(AbstractC0446i.c(androidx.compose.ui.graphics.C.l(pVarK, (Function1) objJ3), c0564f6.c, wA), c0691n4, 0);
                }
            });
            c0691n2.U(1104518640);
            boolean zF = c0691n2.f(q0B);
            Object objJ3 = c0691n2.J();
            if (zF || objJ3 == t3) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return (Float) q0B.getValue();
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            AbstractC0569g2.a(aVarB3, aVarB4, aVarB, aVarB2, z16, (p051dc.a) objJ3, c0691n2, (57344 & (i10 >> 6)) | 438);
            c0691n = c0691n2;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            mVar = mVar3;
            aVar = aVar2;
            function3 = function6;
            i11 = iV;
            c0564f2 = c0564f6;
            z11 = z16;
            pVar = pVar4;
            z12 = z17;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationRailKt$NavigationRailItem$3(z10, aVar, function2, pVar, z12, function3, z11, c0564f2, mVar, i11, i12);
        }
    }
}
