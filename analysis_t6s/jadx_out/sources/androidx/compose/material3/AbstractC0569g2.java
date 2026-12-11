package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: androidx.compose.material3.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0569g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10231b = 8;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f10234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f10235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f10236h;

    static {
        float f10 = 4;
        f10230a = f10;
        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.F.f38545a;
        c = p285y.F.f38551h;
        float f11 = p285y.F.f38554m;
        f10232d = f11;
        f10233e = f10;
        float f12 = p285y.F.f38548e;
        float f13 = p285y.F.f38552i;
        float f14 = 2;
        f10234f = (f12 - f13) / f14;
        f10235g = (p285y.F.c - f13) / f14;
        f10236h = (f11 - f13) / f14;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:108:0x020d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:116:0x0231  */
    /* JADX WARN: Code duplicated, block: B:118:0x024a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x016c  */
    /* JADX WARN: Code duplicated, block: B:88:0x018c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x01be  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c4  */
    public static final void a(final Function2 function2, final Function2 function3, final Function2 function4, Function2 function5, boolean z10, p051dc.a aVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        androidx.compose.runtime.T t3;
        androidx.compose.ui.i iVar;
        int i11;
        final boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        Object objJ;
        int i12;
        final Function2 function6 = function5;
        final p051dc.a aVar2 = aVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1498399348);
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
            i10 |= c0691n.h(function6) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.g(z10) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(aVar2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            z11 = z10;
        } else {
            c0691n.U(-753441910);
            int i13 = 458752 & i10;
            int i14 = 57344 & i10;
            boolean z17 = (i13 == 131072) | ((i10 & 7168) == 2048) | (i14 == 16384);
            Object objJ2 = c0691n.J();
            androidx.compose.runtime.T t8 = C0681i.f10754a;
            if (z17 || objJ2 == t8) {
                objJ2 = new C0539a2(aVar2, function6, z10, 1);
                c0691n.d0(objJ2);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ2;
            c0691n.q(false);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar3 = C0775g.f11719b;
            int i16 = i10;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar3);
            } else {
                c0691n.g0();
            }
            Function2 function7 = C0775g.f11722f;
            C0663c.R(c0691n, h10, function7);
            Function2 function8 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function8);
            Function2 function9 = C0775g.f11723g;
            if (c0691n.f10797O) {
                t3 = t8;
            } else {
                t3 = t8;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                function2.invoke(c0691n, Integer.valueOf(i16 & 14));
                function3.invoke(c0691n, Integer.valueOf((i16 >> 3) & 14));
                androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "icon");
                c0691n.U(733328855);
                iVar = androidx.compose.ui.b.f11017a;
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i11 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarK);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar3);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, function7);
                C0663c.R(c0691n, interfaceC0688l0M2, function8);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                    androidx.appcompat.widget.d1.v(i11, c0691n, i11, function9);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                androidx.appcompat.widget.d1.x((i16 >> 6) & 14, function4, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
                c0691n.U(-753442160);
                if (function5 != null) {
                    androidx.compose.ui.p pVarK2 = AbstractC0760q.k(mVar, AnnotatedPrivateKey.LABEL);
                    c0691n.U(484847171);
                    if (i14 == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (i13 == 131072) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objJ = c0691n.J();
                    if (!z16 || objJ == t3) {
                        z11 = z10;
                        aVar2 = aVar;
                        objJ = new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.graphics.D) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.graphics.D d10) {
                                ((androidx.compose.ui.graphics.T) d10).a(z11 ? 1.0f : ((Number) aVar2.invoke()).floatValue());
                            }
                        };
                        c0691n.d0(objJ);
                    } else {
                        z11 = z10;
                        aVar2 = aVar;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarL = androidx.compose.ui.graphics.C.l(pVarK2, (Function1) objJ);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i12 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarL);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar3);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC2, function7);
                    C0663c.R(c0691n, interfaceC0688l0M3, function8);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                        androidx.appcompat.widget.d1.v(i12, c0691n, i12, function9);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                    function6 = function5;
                    z12 = true;
                    z13 = false;
                    androidx.appcompat.widget.d1.x((i16 >> 9) & 14, function6, c0691n, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    function6 = function5;
                    z11 = z10;
                    aVar2 = aVar;
                    z12 = true;
                    z13 = false;
                }
                androidx.appcompat.widget.d1.A(c0691n, z13, z13, z12, z13);
            }
            androidx.appcompat.widget.d1.v(i15, c0691n, i15, function9);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            function2.invoke(c0691n, Integer.valueOf(i16 & 14));
            function3.invoke(c0691n, Integer.valueOf((i16 >> 3) & 14));
            androidx.compose.ui.p pVarK3 = AbstractC0760q.k(mVar, "icon");
            c0691n.U(733328855);
            iVar = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarK3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar3);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC3, function7);
            C0663c.R(c0691n, interfaceC0688l0M4, function8);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function9);
            } else {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
            androidx.appcompat.widget.d1.x((i16 >> 6) & 14, function4, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(-753442160);
            if (function5 != null) {
                androidx.compose.ui.p pVarK4 = AbstractC0760q.k(mVar, AnnotatedPrivateKey.LABEL);
                c0691n.U(484847171);
                if (i14 == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (i13 == 131072) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z14 | z15;
                objJ = c0691n.J();
                if (z16) {
                    z11 = z10;
                    aVar2 = aVar;
                    objJ = new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.graphics.D) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.graphics.D d10) {
                            ((androidx.compose.ui.graphics.T) d10).a(z11 ? 1.0f : ((Number) aVar2.invoke()).floatValue());
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    z11 = z10;
                    aVar2 = aVar;
                    objJ = new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.graphics.D) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.graphics.D d10) {
                            ((androidx.compose.ui.graphics.T) d10).a(z11 ? 1.0f : ((Number) aVar2.invoke()).floatValue());
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL2 = androidx.compose.ui.graphics.C.l(pVarK4, (Function1) objJ);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarL2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar3);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC4, function7);
                C0663c.R(c0691n, interfaceC0688l0M5, function8);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function9);
                } else {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function9);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                function6 = function5;
                z12 = true;
                z13 = false;
                androidx.appcompat.widget.d1.x((i16 >> 9) & 14, function6, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
            } else {
                function6 = function5;
                z11 = z10;
                aVar2 = aVar;
                z12 = true;
                z13 = false;
            }
            androidx.appcompat.widget.d1.A(c0691n, z13, z13, z12, z13);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final boolean z18 = z11;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$3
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
                    AbstractC0569g2.a(function2, function3, function4, function6, z18, aVar2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
