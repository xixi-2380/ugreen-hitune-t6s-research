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
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationBarKt$NavigationBarItem$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $alwaysShowLabel;
    final /* synthetic */ Z1 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ androidx.compose.foundation.layout.e0 $this_NavigationBarItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBarKt$NavigationBarItem$4(androidx.compose.foundation.layout.e0 e0Var, boolean z10, p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z11, Function2 function3, boolean z12, Z1 z13, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$this_NavigationBarItem = e0Var;
        this.$selected = z10;
        this.$onClick = aVar;
        this.$icon = function2;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$label = function3;
        this.$alwaysShowLabel = z12;
        this.$colors = z13;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$indicatorRipple$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v19, types: [androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$indicator$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v30, types: [androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function2 function2;
        boolean z10;
        boolean z11;
        boolean z12;
        C0691n c0691n;
        p051dc.a aVar;
        Z1 z13;
        boolean z14;
        Function2 function3;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.interaction.m mVar;
        androidx.compose.foundation.layout.e0 e0Var = this.$this_NavigationBarItem;
        boolean z15 = this.$selected;
        p051dc.a aVar2 = this.$onClick;
        final Function2 function4 = this.$icon;
        androidx.compose.ui.p pVar2 = this.$modifier;
        final boolean z16 = this.$enabled;
        final Function2 function5 = this.$label;
        boolean z17 = this.$alwaysShowLabel;
        Z1 z18 = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0544b2.f10111a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-663510974);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(e0Var) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 1) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.g(z15) ? 32 : 16;
        }
        if ((i11 & 2) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(aVar2) ? 256 : 128;
        }
        if ((i11 & 4) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.h(function4) ? 2048 : 1024;
        }
        int i12 = i11 & 8;
        if (i12 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(pVar2) ? 16384 : 8192;
        }
        int i13 = i11 & 16;
        int i14 = 196608;
        if (i13 != 0) {
            i10 |= i14;
        } else if ((iV & 196608) == 0) {
            i14 = c0691n2.g(z16) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i14;
        }
        int i15 = i11 & 32;
        int i16 = 1572864;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 1572864) == 0) {
            i16 = c0691n2.h(function5) ? 1048576 : 524288;
            i10 |= i16;
        }
        int i17 = i11 & 64;
        int i18 = 12582912;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 12582912) == 0) {
            i18 = c0691n2.g(z17) ? 8388608 : 4194304;
            i10 |= i18;
        }
        if ((iV & 100663296) == 0) {
            i10 |= ((i11 & 128) == 0 && c0691n2.f(z18)) ? 67108864 : 33554432;
        }
        int i19 = i11 & 256;
        int i20 = 805306368;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 805306368) == 0) {
            i20 = c0691n2.f(mVar2) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i20;
        }
        if ((i10 & 306783379) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            z12 = z15;
            function2 = function4;
            c0691n = c0691n2;
            mVar = mVar2;
            z13 = z18;
            z14 = z17;
            function3 = function5;
            z11 = z16;
            pVar = pVar2;
            aVar = aVar2;
        } else {
            c0691n2.P();
            int i21 = iV & 1;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i21 == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z16 = true;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i17 != 0) {
                    z17 = true;
                }
                if ((i11 & 128) != 0) {
                    c0691n2.U(1018883954);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    Z1 z19 = c0562f0.f10194h0;
                    if (z19 == null) {
                        long jC = AbstractC0572h0.c(c0562f0, p285y.D.f38526a);
                        long jC2 = AbstractC0572h0.c(c0562f0, p285y.D.f38530f);
                        long jC3 = AbstractC0572h0.c(c0562f0, p285y.D.f38527b);
                        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.D.k;
                        long jC4 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        ColorSchemeKeyTokens colorSchemeKeyTokens2 = p285y.D.f38534l;
                        Z1 z20 = new Z1(jC, jC2, jC3, jC4, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2)));
                        c0562f0.f10194h0 = z20;
                        z18 = z20;
                    } else {
                        z18 = z19;
                    }
                    c0691n2.q(false);
                    i10 &= -234881025;
                } else {
                    z15 = z15;
                    pVar2 = pVar2;
                }
                if (i19 != 0) {
                    c0691n2.U(-280425562);
                    Object objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i11 & 128) != 0) {
                    i10 &= -234881025;
                }
                z15 = z15;
                pVar2 = pVar2;
            }
            final boolean z21 = z17;
            final Z1 z22 = z18;
            c0691n2.r();
            final boolean z23 = z15;
            final Function2 function6 = function5;
            function2 = function4;
            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, -1419576100, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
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
                    Z1 z24 = z22;
                    boolean z25 = z23;
                    boolean z26 = z16;
                    z24.getClass();
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-1012982249);
                    if (z26) {
                        j = z25 ? z24.f10080a : z24.f10082d;
                    } else {
                        j = z24.f10084f;
                    }
                    androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(j, AbstractC0374b.x(100, 0, null, 6), c0691n4, 48);
                    c0691n4.q(false);
                    Function2 function7 = function5;
                    androidx.compose.ui.p pVarA = androidx.compose.ui.m.f11532a;
                    if (function7 != null && (z21 || z23)) {
                        pVarA = androidx.compose.ui.semantics.n.a(pVarA, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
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
            androidx.compose.runtime.internal.a aVarB2 = function6 != null ? androidx.compose.runtime.internal.b.b(c0691n2, 1644987592, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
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
                    androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(Q3.f9996a), p285y.D.f38535m);
                    Z1 z24 = z22;
                    boolean z25 = z23;
                    boolean z26 = z16;
                    z24.getClass();
                    c0691n4.U(-1833866293);
                    if (z26) {
                        j = z25 ? z24.f10081b : z24.f10083e;
                    } else {
                        j = z24.f10085g;
                    }
                    androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(j, AbstractC0374b.x(100, 0, null, 6), c0691n4, 48);
                    c0691n4.q(false);
                    AbstractC0581j.n(invoke$lambda$0(q0A), bA, function6, interfaceC0683j2, 0);
                }
            }) : null;
            c0691n2.U(-280424572);
            Object objJ2 = c0691n2.J();
            if (objJ2 == t3) {
                z10 = false;
                objJ2 = C0663c.I(0);
                c0691n2.d0(objJ2);
            } else {
                z10 = false;
            }
            final androidx.compose.runtime.Z z24 = (androidx.compose.runtime.Z) objJ2;
            c0691n2.q(z10);
            z11 = z16;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            androidx.compose.ui.p pVar3 = pVar2;
            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.foundation.layout.j0.b(androidx.compose.foundation.selection.a.a(pVar2, r3, mVar3, null, z11, new androidx.compose.ui.semantics.h(4), aVar2), CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0544b2.f10111a, 1), 1.0f);
            c0691n2.U(-280424130);
            Object objJ3 = c0691n2.J();
            if (objJ3 == t3) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        m231invokeozmzZPI(((T.k) obj).f4796a);
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                    public final void m231invokeozmzZPI(long j) {
                        androidx.compose.runtime.Z z25 = z24;
                        float f11 = AbstractC0544b2.f10111a;
                        ((androidx.compose.runtime.G0) z25).l((int) (j >> 32));
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarN = AbstractC0760q.n(pVarA, (Function1) objJ3);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
            c0691n2.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, true, c0691n2);
            c0691n2.U(-1323940314);
            int i22 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar3 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarN);
            c0691n2.X();
            z12 = z23;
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
            final androidx.compose.runtime.Q0 q0B = AbstractC0375c.b(z12 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0374b.x(100, 0, null, 6), c0691n2, 48);
            T.b bVar = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
            long jB = p000a.a.b((((androidx.compose.runtime.G0) z24).k() - bVar.L(p285y.D.f38529e)) / 2, bVar.k0(AbstractC0544b2.f10115f));
            c0691n2.U(1035150713);
            boolean zE = ((1879048192 & i10) == 536870912) | c0691n2.e(jB);
            Object objJ4 = c0691n2.J();
            if (zE || objJ4 == t3) {
                objJ4 = new G1(mVar3, jB);
                c0691n2.d0(objJ4);
            }
            final G1 g3 = (G1) objJ4;
            c0691n2.q(false);
            androidx.compose.runtime.internal.a aVarB3 = androidx.compose.runtime.internal.b.b(c0691n2, 691730997, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$indicatorRipple$1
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
                    AbstractC0463n.a(androidx.compose.foundation.Q.a(androidx.compose.ui.draw.f.b(AbstractC0760q.k(androidx.compose.ui.m.f11532a, "indicatorRipple"), J2.a(p285y.D.f38528d, interfaceC0683j2)), g3, androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, interfaceC0683j2, 0, 7)), interfaceC0683j2, 0);
                }
            });
            androidx.compose.runtime.internal.a aVarB4 = androidx.compose.runtime.internal.b.b(c0691n2, -474426875, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$indicator$1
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
                    c0691n4.U(1844203561);
                    boolean zF = c0691n4.f(q0B);
                    final androidx.compose.runtime.Q0 q3 = q0B;
                    Object objJ5 = c0691n4.J();
                    if (zF || objJ5 == C0681i.f10754a) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$indicator$1$1$1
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
                        c0691n4.d0(objJ5);
                    }
                    c0691n4.q(false);
                    AbstractC0463n.a(AbstractC0446i.c(androidx.compose.ui.graphics.C.l(pVarK, (Function1) objJ5), z22.c, J2.a(p285y.D.f38528d, c0691n4)), c0691n4, 0);
                }
            });
            c0691n2.U(1035152133);
            boolean zF = c0691n2.f(q0B);
            Object objJ5 = c0691n2.J();
            if (zF || objJ5 == t3) {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return (Float) q0B.getValue();
                    }
                };
                c0691n2.d0(objJ5);
            }
            c0691n2.q(false);
            AbstractC0544b2.a(aVarB3, aVarB4, aVarB, aVarB2, z21, (p051dc.a) objJ5, c0691n2, ((i10 >> 9) & 57344) | 438);
            c0691n = c0691n2;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            aVar = aVar2;
            z13 = z22;
            z14 = z21;
            function3 = function6;
            pVar = pVar3;
            mVar = mVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationBarKt$NavigationBarItem$4(e0Var, z12, aVar, function2, pVar, z11, function3, z14, z13, mVar, iV, i11);
        }
    }
}
