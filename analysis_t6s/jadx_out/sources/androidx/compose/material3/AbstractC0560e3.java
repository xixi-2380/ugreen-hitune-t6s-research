package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.C0456g;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0560e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10152a = 125;

    /* JADX WARN: Code duplicated, block: B:101:0x0193  */
    /* JADX WARN: Code duplicated, block: B:102:0x0197  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:112:0x0207  */
    /* JADX WARN: Code duplicated, block: B:113:0x020b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0218  */
    /* JADX WARN: Code duplicated, block: B:120:0x022b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0257  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x012c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    public static final void a(final C0565f3 c0565f3, final p051dc.o oVar, androidx.compose.ui.p pVar, boolean z10, boolean z11, p051dc.o oVar2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        int i12;
        boolean z12;
        int i13;
        int i14;
        boolean z13;
        int i15;
        int i16;
        androidx.compose.ui.p pVar3;
        boolean z14;
        boolean z15;
        C0601n c0601n;
        boolean z16;
        int i17;
        p051dc.a aVar;
        Function2 function2;
        int i18;
        int i19;
        p051dc.o oVar3;
        final boolean z17;
        final androidx.compose.ui.p pVar4;
        final boolean z18;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-955454127);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(c0565f3) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.h(oVar) ? 32 : 16;
        }
        int i20 = i10 & 4;
        if (i20 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z12 = z10;
                    if (c0691n.g(z12)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((i3 & 24576) == 0) {
                        z13 = z11;
                        if (c0691n.g(z13)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 32) != 0) {
                        i11 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (c0691n.h(oVar2)) {
                            i16 = 131072;
                        } else {
                            i16 = DataUtil.SIZE_64K;
                        }
                        i11 |= i16;
                    }
                    if ((74899 & i11) == 74898 || !c0691n.z()) {
                        if (i20 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        }
                        if (i14 != 0) {
                            z14 = true;
                        } else {
                            z14 = z13;
                        }
                        if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        c0601n = c0565f3.f10226b;
                        Orientation orientation = Orientation.Horizontal;
                        if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        androidx.compose.ui.p pVar5 = pVar3;
                        androidx.compose.ui.p pVarX = AbstractC0581j.x(pVar5, c0601n, orientation, z16, z15, 16);
                        c0691n.U(733328855);
                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                        c0691n.U(-1323940314);
                        i17 = c0691n.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                        InterfaceC0776h.f11724n1.getClass();
                        aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarX);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(aVar);
                        } else {
                            c0691n.g0();
                        }
                        Function2 function3 = C0775g.f11722f;
                        C0663c.R(c0691n, hC, function3);
                        Function2 function4 = C0775g.f11721e;
                        C0663c.R(c0691n, interfaceC0688l0M, function4);
                        function2 = C0775g.f11723g;
                        int i21 = i11;
                        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i17))) {
                            androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                        }
                        androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                        androidx.compose.ui.p pVarG = C0466q.f8750b.g();
                        int i22 = (i21 << 6) & 7168;
                        c0691n.U(693286680);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.f11024i;
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n);
                        c0691n.U(-1323940314);
                        i18 = c0691n.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarG);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(aVar);
                        } else {
                            c0691n.g0();
                        }
                        C0663c.R(c0691n, hA, function3);
                        C0663c.R(c0691n, interfaceC0688l0M2, function4);
                        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i18))) {
                            androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                        }
                        androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                        Object objValueOf = Integer.valueOf(((i22 >> 6) & 112) | 6);
                        Object obj = androidx.compose.foundation.layout.f0.f8707a;
                        oVar.invoke(obj, c0691n, objValueOf);
                        c0691n.q(false);
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                        SwipeToDismissAnchorsElement swipeToDismissAnchorsElement = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                        int i23 = (i21 >> 6) & 7168;
                        c0691n.U(693286680);
                        androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n);
                        c0691n.U(-1323940314);
                        i19 = c0691n.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                        androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(swipeToDismissAnchorsElement);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(aVar);
                        } else {
                            c0691n.g0();
                        }
                        C0663c.R(c0691n, hA2, function3);
                        C0663c.R(c0691n, interfaceC0688l0M3, function4);
                        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i19))) {
                            androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                        }
                        androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                        oVar3 = oVar2;
                        oVar3.invoke(obj, c0691n, Integer.valueOf(((i23 >> 6) & 112) | 6));
                        c0691n.q(false);
                        androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                        androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                        z17 = z14;
                        pVar4 = pVar5;
                    } else {
                        c0691n.N();
                        oVar3 = oVar2;
                        pVar4 = pVar2;
                        z17 = z13;
                    }
                    z18 = z12;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final p051dc.o oVar4 = oVar3;
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i24) {
                                AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                z13 = z11;
                if ((i10 & 32) != 0) {
                    i11 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n.h(oVar2)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation2 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar6 = pVar3;
                    androidx.compose.ui.p pVarX2 = AbstractC0581j.x(pVar6, c0601n, orientation2, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarX2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function5 = C0775g.f11722f;
                    C0663c.R(c0691n, hC2, function5);
                    Function2 function6 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M4, function6);
                    function2 = C0775g.f11723g;
                    int i24 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG2 = C0466q.f8750b.g();
                    int i25 = (i24 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g2 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar2 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA3 = androidx.compose.foundation.layout.d0.a(c0456g2, hVar2, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarG2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA3, function5);
                    C0663c.R(c0691n, interfaceC0688l0M5, function6);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                    Object objValueOf2 = Integer.valueOf(((i25 >> 6) & 112) | 6);
                    Object obj2 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj2, c0691n, objValueOf2);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement2 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i26 = (i24 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA4 = androidx.compose.foundation.layout.d0.a(c0456g2, hVar2, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M6 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(swipeToDismissAnchorsElement2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA4, function5);
                    C0663c.R(c0691n, interfaceC0688l0M6, function6);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL6, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj2, c0691n, Integer.valueOf(((i26 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar6;
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation3 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar7 = pVar3;
                    androidx.compose.ui.p pVarX3 = AbstractC0581j.x(pVar7, c0601n, orientation3, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M7 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarX3);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function7 = C0775g.f11722f;
                    C0663c.R(c0691n, hC3, function7);
                    Function2 function8 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M7, function8);
                    function2 = C0775g.f11723g;
                    int i27 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG3 = C0466q.f8750b.g();
                    int i28 = (i27 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g3 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar3 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA5 = androidx.compose.foundation.layout.d0.a(c0456g3, hVar3, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M8 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(pVarG3);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA5, function7);
                    C0663c.R(c0691n, interfaceC0688l0M8, function8);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL8, c0691n, 0, 2058660585);
                    Object objValueOf3 = Integer.valueOf(((i28 >> 6) & 112) | 6);
                    Object obj3 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj3, c0691n, objValueOf3);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement3 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i29 = (i27 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA6 = androidx.compose.foundation.layout.d0.a(c0456g3, hVar3, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M9 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL9 = AbstractC0760q.l(swipeToDismissAnchorsElement3);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA6, function7);
                    C0663c.R(c0691n, interfaceC0688l0M9, function8);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL9, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj3, c0691n, Integer.valueOf(((i29 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar7;
                }
                z18 = z12;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final p051dc.o oVar5 = oVar3;
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                            invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                            AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar5, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z12 = z10;
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i3 & 24576) == 0) {
                    z13 = z11;
                    if (c0691n.g(z13)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    i11 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n.h(oVar2)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation4 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar8 = pVar3;
                    androidx.compose.ui.p pVarX4 = AbstractC0581j.x(pVar8, c0601n, orientation4, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M10 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL10 = AbstractC0760q.l(pVarX4);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function9 = C0775g.f11722f;
                    C0663c.R(c0691n, hC4, function9);
                    Function2 function10 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M10, function10);
                    function2 = C0775g.f11723g;
                    int i210 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL10, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG4 = C0466q.f8750b.g();
                    int i211 = (i210 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g4 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar4 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA7 = androidx.compose.foundation.layout.d0.a(c0456g4, hVar4, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M11 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL11 = AbstractC0760q.l(pVarG4);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA7, function9);
                    C0663c.R(c0691n, interfaceC0688l0M11, function10);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL11, c0691n, 0, 2058660585);
                    Object objValueOf4 = Integer.valueOf(((i211 >> 6) & 112) | 6);
                    Object obj4 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj4, c0691n, objValueOf4);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement4 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i212 = (i210 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA8 = androidx.compose.foundation.layout.d0.a(c0456g4, hVar4, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M12 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL12 = AbstractC0760q.l(swipeToDismissAnchorsElement4);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA8, function9);
                    C0663c.R(c0691n, interfaceC0688l0M12, function10);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL12, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj4, c0691n, Integer.valueOf(((i212 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar8;
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation5 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar9 = pVar3;
                    androidx.compose.ui.p pVarX5 = AbstractC0581j.x(pVar9, c0601n, orientation5, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M13 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL13 = AbstractC0760q.l(pVarX5);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function11 = C0775g.f11722f;
                    C0663c.R(c0691n, hC5, function11);
                    Function2 function12 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M13, function12);
                    function2 = C0775g.f11723g;
                    int i213 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL13, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG5 = C0466q.f8750b.g();
                    int i214 = (i213 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g5 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar5 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA9 = androidx.compose.foundation.layout.d0.a(c0456g5, hVar5, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M14 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL14 = AbstractC0760q.l(pVarG5);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA9, function11);
                    C0663c.R(c0691n, interfaceC0688l0M14, function12);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL14, c0691n, 0, 2058660585);
                    Object objValueOf5 = Integer.valueOf(((i214 >> 6) & 112) | 6);
                    Object obj5 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj5, c0691n, objValueOf5);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement5 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i215 = (i213 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA10 = androidx.compose.foundation.layout.d0.a(c0456g5, hVar5, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M15 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL15 = AbstractC0760q.l(swipeToDismissAnchorsElement5);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA10, function11);
                    C0663c.R(c0691n, interfaceC0688l0M15, function12);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL15, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj5, c0691n, Integer.valueOf(((i215 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar9;
                }
                z18 = z12;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final p051dc.o oVar6 = oVar3;
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                            invoke((InterfaceC0683j) obj6, ((Number) obj7).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i216) {
                            AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar6, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            z13 = z11;
            if ((i10 & 32) != 0) {
                i11 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n.h(oVar2)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i11 |= i16;
            }
            if ((74899 & i11) == 74898) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation6 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar10 = pVar3;
                androidx.compose.ui.p pVarX6 = AbstractC0581j.x(pVar10, c0601n, orientation6, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC6 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M16 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL16 = AbstractC0760q.l(pVarX6);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function13 = C0775g.f11722f;
                C0663c.R(c0691n, hC6, function13);
                Function2 function14 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M16, function14);
                function2 = C0775g.f11723g;
                int i216 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL16, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG6 = C0466q.f8750b.g();
                int i217 = (i216 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g6 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar6 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA11 = androidx.compose.foundation.layout.d0.a(c0456g6, hVar6, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M17 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL17 = AbstractC0760q.l(pVarG6);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA11, function13);
                C0663c.R(c0691n, interfaceC0688l0M17, function14);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL17, c0691n, 0, 2058660585);
                Object objValueOf6 = Integer.valueOf(((i217 >> 6) & 112) | 6);
                Object obj6 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj6, c0691n, objValueOf6);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement6 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i218 = (i216 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA12 = androidx.compose.foundation.layout.d0.a(c0456g6, hVar6, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M18 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL18 = AbstractC0760q.l(swipeToDismissAnchorsElement6);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA12, function13);
                C0663c.R(c0691n, interfaceC0688l0M18, function14);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL18, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj6, c0691n, Integer.valueOf(((i218 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar10;
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation7 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar11 = pVar3;
                androidx.compose.ui.p pVarX7 = AbstractC0581j.x(pVar11, c0601n, orientation7, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC7 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M19 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL19 = AbstractC0760q.l(pVarX7);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function15 = C0775g.f11722f;
                C0663c.R(c0691n, hC7, function15);
                Function2 function16 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M19, function16);
                function2 = C0775g.f11723g;
                int i219 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL19, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG7 = C0466q.f8750b.g();
                int i2110 = (i219 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g7 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar7 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA13 = androidx.compose.foundation.layout.d0.a(c0456g7, hVar7, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M110 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL110 = AbstractC0760q.l(pVarG7);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA13, function15);
                C0663c.R(c0691n, interfaceC0688l0M110, function16);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL110, c0691n, 0, 2058660585);
                Object objValueOf7 = Integer.valueOf(((i2110 >> 6) & 112) | 6);
                Object obj7 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj7, c0691n, objValueOf7);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement7 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i2111 = (i219 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA14 = androidx.compose.foundation.layout.d0.a(c0456g7, hVar7, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M111 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL111 = AbstractC0760q.l(swipeToDismissAnchorsElement7);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA14, function15);
                C0663c.R(c0691n, interfaceC0688l0M111, function16);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL111, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj7, c0691n, Integer.valueOf(((i2111 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar11;
            }
            z18 = z12;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final p051dc.o oVar7 = oVar3;
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                        invoke((InterfaceC0683j) obj8, ((Number) obj9).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i2112) {
                        AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar7, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z12 = z10;
                if (c0691n.g(z12)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i3 & 24576) == 0) {
                    z13 = z11;
                    if (c0691n.g(z13)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    i11 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n.h(oVar2)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation8 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar12 = pVar3;
                    androidx.compose.ui.p pVarX8 = AbstractC0581j.x(pVar12, c0601n, orientation8, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC8 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M112 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL112 = AbstractC0760q.l(pVarX8);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function17 = C0775g.f11722f;
                    C0663c.R(c0691n, hC8, function17);
                    Function2 function18 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M112, function18);
                    function2 = C0775g.f11723g;
                    int i2112 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL112, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG8 = C0466q.f8750b.g();
                    int i2113 = (i2112 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g8 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar8 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA15 = androidx.compose.foundation.layout.d0.a(c0456g8, hVar8, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M113 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL113 = AbstractC0760q.l(pVarG8);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA15, function17);
                    C0663c.R(c0691n, interfaceC0688l0M113, function18);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL113, c0691n, 0, 2058660585);
                    Object objValueOf8 = Integer.valueOf(((i2113 >> 6) & 112) | 6);
                    Object obj8 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj8, c0691n, objValueOf8);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement8 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i2114 = (i2112 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA16 = androidx.compose.foundation.layout.d0.a(c0456g8, hVar8, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M114 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL114 = AbstractC0760q.l(swipeToDismissAnchorsElement8);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA16, function17);
                    C0663c.R(c0691n, interfaceC0688l0M114, function18);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL114, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj8, c0691n, Integer.valueOf(((i2114 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar12;
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    }
                    if (i14 != 0) {
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    c0601n = c0565f3.f10226b;
                    Orientation orientation9 = Orientation.Horizontal;
                    if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.p pVar13 = pVar3;
                    androidx.compose.ui.p pVarX9 = AbstractC0581j.x(pVar13, c0601n, orientation9, z16, z15, 16);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC9 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                    c0691n.U(-1323940314);
                    i17 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M115 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL115 = AbstractC0760q.l(pVarX9);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    Function2 function19 = C0775g.f11722f;
                    C0663c.R(c0691n, hC9, function19);
                    Function2 function110 = C0775g.f11721e;
                    C0663c.R(c0691n, interfaceC0688l0M115, function110);
                    function2 = C0775g.f11723g;
                    int i2115 = i11;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL115, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarG9 = C0466q.f8750b.g();
                    int i2116 = (i2115 << 6) & 7168;
                    c0691n.U(693286680);
                    C0456g c0456g9 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar9 = androidx.compose.ui.b.f11024i;
                    androidx.compose.ui.layout.H hA17 = androidx.compose.foundation.layout.d0.a(c0456g9, hVar9, c0691n);
                    c0691n.U(-1323940314);
                    i18 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M116 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL116 = AbstractC0760q.l(pVarG9);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA17, function19);
                    C0663c.R(c0691n, interfaceC0688l0M116, function110);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL116, c0691n, 0, 2058660585);
                    Object objValueOf9 = Integer.valueOf(((i2116 >> 6) & 112) | 6);
                    Object obj9 = androidx.compose.foundation.layout.f0.f8707a;
                    oVar.invoke(obj9, c0691n, objValueOf9);
                    c0691n.q(false);
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                    SwipeToDismissAnchorsElement swipeToDismissAnchorsElement9 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                    int i2117 = (i2115 >> 6) & 7168;
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA18 = androidx.compose.foundation.layout.d0.a(c0456g9, hVar9, c0691n);
                    c0691n.U(-1323940314);
                    i19 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M117 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL117 = AbstractC0760q.l(swipeToDismissAnchorsElement9);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA18, function19);
                    C0663c.R(c0691n, interfaceC0688l0M117, function110);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL117, c0691n, 0, 2058660585);
                    oVar3 = oVar2;
                    oVar3.invoke(obj9, c0691n, Integer.valueOf(((i2117 >> 6) & 112) | 6));
                    c0691n.q(false);
                    androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                    androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                    z17 = z14;
                    pVar4 = pVar13;
                }
                z18 = z12;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final p051dc.o oVar8 = oVar3;
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj10, Object obj11) {
                            invoke((InterfaceC0683j) obj10, ((Number) obj11).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i2118) {
                            AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar8, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            z13 = z11;
            if ((i10 & 32) != 0) {
                i11 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n.h(oVar2)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i11 |= i16;
            }
            if ((74899 & i11) == 74898) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation10 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar14 = pVar3;
                androidx.compose.ui.p pVarX10 = AbstractC0581j.x(pVar14, c0601n, orientation10, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC10 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M118 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL118 = AbstractC0760q.l(pVarX10);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function111 = C0775g.f11722f;
                C0663c.R(c0691n, hC10, function111);
                Function2 function112 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M118, function112);
                function2 = C0775g.f11723g;
                int i2118 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL118, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG10 = C0466q.f8750b.g();
                int i2119 = (i2118 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g10 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar10 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA19 = androidx.compose.foundation.layout.d0.a(c0456g10, hVar10, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M119 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL119 = AbstractC0760q.l(pVarG10);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA19, function111);
                C0663c.R(c0691n, interfaceC0688l0M119, function112);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL119, c0691n, 0, 2058660585);
                Object objValueOf10 = Integer.valueOf(((i2119 >> 6) & 112) | 6);
                Object obj10 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj10, c0691n, objValueOf10);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement10 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i21110 = (i2118 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA110 = androidx.compose.foundation.layout.d0.a(c0456g10, hVar10, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1110 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1110 = AbstractC0760q.l(swipeToDismissAnchorsElement10);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA110, function111);
                C0663c.R(c0691n, interfaceC0688l0M1110, function112);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1110, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj10, c0691n, Integer.valueOf(((i21110 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar14;
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation11 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar15 = pVar3;
                androidx.compose.ui.p pVarX11 = AbstractC0581j.x(pVar15, c0601n, orientation11, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC11 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1111 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL1111 = AbstractC0760q.l(pVarX11);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function113 = C0775g.f11722f;
                C0663c.R(c0691n, hC11, function113);
                Function2 function114 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M1111, function114);
                function2 = C0775g.f11723g;
                int i21111 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1111, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG11 = C0466q.f8750b.g();
                int i21112 = (i21111 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g11 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar11 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA111 = androidx.compose.foundation.layout.d0.a(c0456g11, hVar11, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1112 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1112 = AbstractC0760q.l(pVarG11);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA111, function113);
                C0663c.R(c0691n, interfaceC0688l0M1112, function114);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1112, c0691n, 0, 2058660585);
                Object objValueOf11 = Integer.valueOf(((i21112 >> 6) & 112) | 6);
                Object obj11 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj11, c0691n, objValueOf11);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement11 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i21113 = (i21111 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA112 = androidx.compose.foundation.layout.d0.a(c0456g11, hVar11, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1113 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1113 = AbstractC0760q.l(swipeToDismissAnchorsElement11);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA112, function113);
                C0663c.R(c0691n, interfaceC0688l0M1113, function114);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1113, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj11, c0691n, Integer.valueOf(((i21113 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar15;
            }
            z18 = z12;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final p051dc.o oVar9 = oVar3;
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                        invoke((InterfaceC0683j) obj12, ((Number) obj13).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i21114) {
                        AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar9, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z12 = z10;
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i3 & 24576) == 0) {
                z13 = z11;
                if (c0691n.g(z13)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if ((i10 & 32) != 0) {
                i11 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n.h(oVar2)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i11 |= i16;
            }
            if ((74899 & i11) == 74898) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation12 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar16 = pVar3;
                androidx.compose.ui.p pVarX12 = AbstractC0581j.x(pVar16, c0601n, orientation12, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC12 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1114 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL1114 = AbstractC0760q.l(pVarX12);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function115 = C0775g.f11722f;
                C0663c.R(c0691n, hC12, function115);
                Function2 function116 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M1114, function116);
                function2 = C0775g.f11723g;
                int i21114 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1114, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG12 = C0466q.f8750b.g();
                int i21115 = (i21114 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g12 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar12 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA113 = androidx.compose.foundation.layout.d0.a(c0456g12, hVar12, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1115 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1115 = AbstractC0760q.l(pVarG12);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA113, function115);
                C0663c.R(c0691n, interfaceC0688l0M1115, function116);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1115, c0691n, 0, 2058660585);
                Object objValueOf12 = Integer.valueOf(((i21115 >> 6) & 112) | 6);
                Object obj12 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj12, c0691n, objValueOf12);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement12 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i21116 = (i21114 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA114 = androidx.compose.foundation.layout.d0.a(c0456g12, hVar12, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1116 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1116 = AbstractC0760q.l(swipeToDismissAnchorsElement12);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA114, function115);
                C0663c.R(c0691n, interfaceC0688l0M1116, function116);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1116, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj12, c0691n, Integer.valueOf(((i21116 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar16;
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    z12 = true;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c0601n = c0565f3.f10226b;
                Orientation orientation13 = Orientation.Horizontal;
                if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.p pVar17 = pVar3;
                androidx.compose.ui.p pVarX13 = AbstractC0581j.x(pVar17, c0601n, orientation13, z16, z15, 16);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC13 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
                c0691n.U(-1323940314);
                i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1117 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL1117 = AbstractC0760q.l(pVarX13);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function117 = C0775g.f11722f;
                C0663c.R(c0691n, hC13, function117);
                Function2 function118 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M1117, function118);
                function2 = C0775g.f11723g;
                int i21117 = i11;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1117, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarG13 = C0466q.f8750b.g();
                int i21118 = (i21117 << 6) & 7168;
                c0691n.U(693286680);
                C0456g c0456g13 = AbstractC0460k.f8723a;
                androidx.compose.ui.h hVar13 = androidx.compose.ui.b.f11024i;
                androidx.compose.ui.layout.H hA115 = androidx.compose.foundation.layout.d0.a(c0456g13, hVar13, c0691n);
                c0691n.U(-1323940314);
                i18 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1118 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1118 = AbstractC0760q.l(pVarG13);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA115, function117);
                C0663c.R(c0691n, interfaceC0688l0M1118, function118);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1118, c0691n, 0, 2058660585);
                Object objValueOf13 = Integer.valueOf(((i21118 >> 6) & 112) | 6);
                Object obj13 = androidx.compose.foundation.layout.f0.f8707a;
                oVar.invoke(obj13, c0691n, objValueOf13);
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                SwipeToDismissAnchorsElement swipeToDismissAnchorsElement13 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
                int i21119 = (i21117 >> 6) & 7168;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA116 = androidx.compose.foundation.layout.d0.a(c0456g13, hVar13, c0691n);
                c0691n.U(-1323940314);
                i19 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M1119 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL1119 = AbstractC0760q.l(swipeToDismissAnchorsElement13);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA116, function117);
                C0663c.R(c0691n, interfaceC0688l0M1119, function118);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL1119, c0691n, 0, 2058660585);
                oVar3 = oVar2;
                oVar3.invoke(obj13, c0691n, Integer.valueOf(((i21119 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                z17 = z14;
                pVar4 = pVar17;
            }
            z18 = z12;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final p051dc.o oVar10 = oVar3;
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj14, Object obj15) {
                        invoke((InterfaceC0683j) obj14, ((Number) obj15).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i211110) {
                        AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 24576;
        z13 = z11;
        if ((i10 & 32) != 0) {
            i11 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (c0691n.h(oVar2)) {
                i16 = 131072;
            } else {
                i16 = DataUtil.SIZE_64K;
            }
            i11 |= i16;
        }
        if ((74899 & i11) == 74898) {
            if (i20 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            if (i12 != 0) {
                z12 = true;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z13;
            }
            if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                z15 = true;
            } else {
                z15 = false;
            }
            c0601n = c0565f3.f10226b;
            Orientation orientation14 = Orientation.Horizontal;
            if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                z16 = true;
            } else {
                z16 = false;
            }
            androidx.compose.ui.p pVar18 = pVar3;
            androidx.compose.ui.p pVarX14 = AbstractC0581j.x(pVar18, c0601n, orientation14, z16, z15, 16);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC14 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
            c0691n.U(-1323940314);
            i17 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11110 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL11110 = AbstractC0760q.l(pVarX14);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function119 = C0775g.f11722f;
            C0663c.R(c0691n, hC14, function119);
            Function2 function1110 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M11110, function1110);
            function2 = C0775g.f11723g;
            int i211110 = i11;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
            } else {
                androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11110, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarG14 = C0466q.f8750b.g();
            int i211111 = (i211110 << 6) & 7168;
            c0691n.U(693286680);
            C0456g c0456g14 = AbstractC0460k.f8723a;
            androidx.compose.ui.h hVar14 = androidx.compose.ui.b.f11024i;
            androidx.compose.ui.layout.H hA117 = androidx.compose.foundation.layout.d0.a(c0456g14, hVar14, c0691n);
            c0691n.U(-1323940314);
            i18 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11111 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL11111 = AbstractC0760q.l(pVarG14);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA117, function119);
            C0663c.R(c0691n, interfaceC0688l0M11111, function1110);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
            } else {
                androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11111, c0691n, 0, 2058660585);
            Object objValueOf14 = Integer.valueOf(((i211111 >> 6) & 112) | 6);
            Object obj14 = androidx.compose.foundation.layout.f0.f8707a;
            oVar.invoke(obj14, c0691n, objValueOf14);
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
            c0691n.q(false);
            SwipeToDismissAnchorsElement swipeToDismissAnchorsElement14 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
            int i211112 = (i211110 >> 6) & 7168;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA118 = androidx.compose.foundation.layout.d0.a(c0456g14, hVar14, c0691n);
            c0691n.U(-1323940314);
            i19 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11112 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL11112 = AbstractC0760q.l(swipeToDismissAnchorsElement14);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA118, function119);
            C0663c.R(c0691n, interfaceC0688l0M11112, function1110);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
            } else {
                androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11112, c0691n, 0, 2058660585);
            oVar3 = oVar2;
            oVar3.invoke(obj14, c0691n, Integer.valueOf(((i211112 >> 6) & 112) | 6));
            c0691n.q(false);
            androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
            androidx.appcompat.widget.d1.z(c0691n, true, false, false);
            z17 = z14;
            pVar4 = pVar18;
        } else {
            if (i20 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            if (i12 != 0) {
                z12 = true;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z13;
            }
            if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                z15 = true;
            } else {
                z15 = false;
            }
            c0601n = c0565f3.f10226b;
            Orientation orientation15 = Orientation.Horizontal;
            if (((SwipeToDismissBoxValue) c0601n.f10357g.getValue()) == SwipeToDismissBoxValue.Settled) {
                z16 = true;
            } else {
                z16 = false;
            }
            androidx.compose.ui.p pVar19 = pVar3;
            androidx.compose.ui.p pVarX15 = AbstractC0581j.x(pVar19, c0601n, orientation15, z16, z15, 16);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC15 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n);
            c0691n.U(-1323940314);
            i17 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11113 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL11113 = AbstractC0760q.l(pVarX15);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function1111 = C0775g.f11722f;
            C0663c.R(c0691n, hC15, function1111);
            Function2 function1112 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M11113, function1112);
            function2 = C0775g.f11723g;
            int i211113 = i11;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
            } else {
                androidx.appcompat.widget.d1.v(i17, c0691n, i17, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11113, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarG15 = C0466q.f8750b.g();
            int i211114 = (i211113 << 6) & 7168;
            c0691n.U(693286680);
            C0456g c0456g15 = AbstractC0460k.f8723a;
            androidx.compose.ui.h hVar15 = androidx.compose.ui.b.f11024i;
            androidx.compose.ui.layout.H hA119 = androidx.compose.foundation.layout.d0.a(c0456g15, hVar15, c0691n);
            c0691n.U(-1323940314);
            i18 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11114 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL11114 = AbstractC0760q.l(pVarG15);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA119, function1111);
            C0663c.R(c0691n, interfaceC0688l0M11114, function1112);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
            } else {
                androidx.appcompat.widget.d1.v(i18, c0691n, i18, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11114, c0691n, 0, 2058660585);
            Object objValueOf15 = Integer.valueOf(((i211114 >> 6) & 112) | 6);
            Object obj15 = androidx.compose.foundation.layout.f0.f8707a;
            oVar.invoke(obj15, c0691n, objValueOf15);
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
            c0691n.q(false);
            SwipeToDismissAnchorsElement swipeToDismissAnchorsElement15 = new SwipeToDismissAnchorsElement(c0565f3, z12, z14);
            int i211115 = (i211113 >> 6) & 7168;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA1110 = androidx.compose.foundation.layout.d0.a(c0456g15, hVar15, c0691n);
            c0691n.U(-1323940314);
            i19 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M11115 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL11115 = AbstractC0760q.l(swipeToDismissAnchorsElement15);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA1110, function1111);
            C0663c.R(c0691n, interfaceC0688l0M11115, function1112);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
            } else {
                androidx.appcompat.widget.d1.v(i19, c0691n, i19, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL11115, c0691n, 0, 2058660585);
            oVar3 = oVar2;
            oVar3.invoke(obj15, c0691n, Integer.valueOf(((i211115 >> 6) & 112) | 6));
            c0691n.q(false);
            androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
            androidx.appcompat.widget.d1.z(c0691n, true, false, false);
            z17 = z14;
            pVar4 = pVar19;
        }
        z18 = z12;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final p051dc.o oVar11 = oVar3;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj16, Object obj17) {
                    invoke((InterfaceC0683j) obj16, ((Number) obj17).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i211116) {
                    AbstractC0560e3.a(c0565f3, oVar, pVar4, z18, z17, oVar11, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
