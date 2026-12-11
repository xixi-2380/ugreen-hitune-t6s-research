package androidx.compose.foundation.lazy;

import androidx.compose.animation.Q;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.layout.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class LazyDslKt$LazyRow$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1 $content;
    final /* synthetic */ U $contentPadding;
    final /* synthetic */ J $flingBehavior;
    final /* synthetic */ InterfaceC0457h $horizontalArrangement;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ r $state;
    final /* synthetic */ androidx.compose.ui.d $verticalAlignment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyDslKt$LazyRow$2(androidx.compose.ui.p pVar, r rVar, U u3, boolean z10, InterfaceC0457h interfaceC0457h, androidx.compose.ui.d dVar, J j, Function1 function1, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$state = rVar;
        this.$contentPadding = u3;
        this.$reverseLayout = z10;
        this.$horizontalArrangement = interfaceC0457h;
        this.$verticalAlignment = dVar;
        this.$flingBehavior = j;
        this.$content = function1;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x013e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:106:0x014a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:110:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0162  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:118:0x016c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:123:0x018c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0190  */
    /* JADX WARN: Code duplicated, block: B:130:0x01df  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2;
        androidx.compose.animation.core.r rVarA;
        boolean zF;
        Object objJ;
        Function1 function1;
        C0691n c0691n;
        J j;
        androidx.compose.ui.d dVar;
        InterfaceC0457h interfaceC0457h;
        boolean z10;
        U u3;
        r rVar;
        androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        int i13;
        androidx.compose.ui.p pVar4 = this.$modifier;
        r rVarA2 = this.$state;
        U w = this.$contentPadding;
        boolean z11 = this.$reverseLayout;
        InterfaceC0457h interfaceC0457h2 = this.$horizontalArrangement;
        androidx.compose.ui.d dVar2 = this.$verticalAlignment;
        J j2 = this.$flingBehavior;
        Function1 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(407929823);
        int i15 = i14 & 1;
        if (i15 != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(pVar4) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 112) == 0) {
            i10 |= ((i14 & 2) == 0 && c0691n2.f(rVarA2)) ? 32 : 16;
        }
        int i16 = i14 & 4;
        if (i16 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n2.f(w) ? 256 : 128;
        }
        int i17 = i14 & 8;
        if (i17 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.g(z11) ? 2048 : 1024;
        }
        if ((iV & 57344) == 0) {
            i10 |= ((i14 & 16) == 0 && c0691n2.f(interfaceC0457h2)) ? 16384 : 8192;
        }
        int i18 = i14 & 32;
        if (i18 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.f(dVar2) ? 131072 : DataUtil.SIZE_64K;
            }
            if ((iV & 3670016) == 0) {
                if ((i14 & 64) == 0 || !c0691n2.f(j2)) {
                    i13 = 524288;
                } else {
                    i13 = 1048576;
                }
                i10 |= i13;
            }
            if ((i14 & 128) != 0) {
                i10 |= 12582912;
            } else if ((29360128 & iV) == 0) {
                if (c0691n2.h(function2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i10 |= i12;
            }
            pVar = pVar4;
            if ((23967451 & i10) == 4793490 || !c0691n2.z()) {
                c0691n2.P();
                if ((iV & 1) != 0 || c0691n2.y()) {
                    if (i15 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    pVar = pVar2;
                    if ((i14 & 2) != 0) {
                        rVarA2 = t.a(0, c0691n2, 3);
                        i10 &= -113;
                    }
                    if (i16 != 0) {
                        float f10 = 0;
                        w = new W(f10, f10, f10, f10);
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if ((i14 & 16) != 0) {
                        if (z11) {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        }
                        i10 &= -57345;
                    }
                    if (i18 != 0) {
                        dVar2 = androidx.compose.ui.b.f11024i;
                    }
                    if ((i14 & 64) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF || objJ == C0681i.f10754a) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                } else {
                    c0691n2.N();
                    if ((i14 & 2) != 0) {
                        i10 &= -113;
                    }
                    if ((i14 & 16) != 0) {
                        i10 &= -57345;
                    }
                    if ((i14 & 64) != 0) {
                        i10 &= -3670017;
                    }
                }
                androidx.compose.ui.p pVar5 = pVar;
                InterfaceC0457h interfaceC0457h3 = interfaceC0457h2;
                J j3 = j2;
                int i19 = i10;
                androidx.compose.ui.d dVar3 = dVar2;
                c0691n2.r();
                function1 = function2;
                c0691n = c0691n2;
                U u5 = w;
                boolean z12 = z11;
                r rVar2 = rVarA2;
                a.c(pVar5, rVar2, u5, z12, interfaceC0457h3, dVar3, j3, true, function1, c0691n, (i19 & 14) | 12582912 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (i19 & 57344) | (i19 & 458752) | (i19 & 3670016) | ((i19 << 3) & 234881024), 0);
                j = j3;
                dVar = dVar3;
                interfaceC0457h = interfaceC0457h3;
                z10 = z12;
                u3 = u5;
                rVar = rVar2;
                pVar3 = pVar5;
            } else {
                c0691n2.N();
                z10 = z11;
                interfaceC0457h = interfaceC0457h2;
                dVar = dVar2;
                j = j2;
                function1 = function2;
                c0691n = c0691n2;
                pVar3 = pVar;
                rVar = rVarA2;
                u3 = w;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyDslKt$LazyRow$2(pVar3, rVar, u3, z10, interfaceC0457h, dVar, j, function1, iV, i14);
            }
        }
        i11 = 196608;
        i10 |= i11;
        if ((iV & 3670016) == 0) {
            if ((i14 & 64) == 0) {
                i13 = 524288;
            } else {
                i13 = 524288;
            }
            i10 |= i13;
        }
        if ((i14 & 128) != 0) {
            i10 |= 12582912;
        } else if ((29360128 & iV) == 0) {
            if (c0691n2.h(function2)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i10 |= i12;
        }
        pVar = pVar4;
        if ((23967451 & i10) == 4793490) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                pVar = pVar2;
                if ((i14 & 2) != 0) {
                    rVarA2 = t.a(0, c0691n2, 3);
                    i10 &= -113;
                }
                if (i16 != 0) {
                    float f11 = 0;
                    w = new W(f11, f11, f11, f11);
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if ((i14 & 16) != 0) {
                    if (z11) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -57345;
                }
                if (i18 != 0) {
                    dVar2 = androidx.compose.ui.b.f11024i;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
            } else {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                pVar = pVar2;
                if ((i14 & 2) != 0) {
                    rVarA2 = t.a(0, c0691n2, 3);
                    i10 &= -113;
                }
                if (i16 != 0) {
                    float f12 = 0;
                    w = new W(f12, f12, f12, f12);
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if ((i14 & 16) != 0) {
                    if (z11) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -57345;
                }
                if (i18 != 0) {
                    dVar2 = androidx.compose.ui.b.f11024i;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
            }
            androidx.compose.ui.p pVar6 = pVar;
            InterfaceC0457h interfaceC0457h4 = interfaceC0457h2;
            J j9 = j2;
            int i110 = i10;
            androidx.compose.ui.d dVar4 = dVar2;
            c0691n2.r();
            function1 = function2;
            c0691n = c0691n2;
            U u9 = w;
            boolean z13 = z11;
            r rVar3 = rVarA2;
            a.c(pVar6, rVar3, u9, z13, interfaceC0457h4, dVar4, j9, true, function1, c0691n, (i110 & 14) | 12582912 | (i110 & 112) | (i110 & 896) | (i110 & 7168) | (i110 & 57344) | (i110 & 458752) | (i110 & 3670016) | ((i110 << 3) & 234881024), 0);
            j = j9;
            dVar = dVar4;
            interfaceC0457h = interfaceC0457h4;
            z10 = z13;
            u3 = u9;
            rVar = rVar3;
            pVar3 = pVar6;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                pVar = pVar2;
                if ((i14 & 2) != 0) {
                    rVarA2 = t.a(0, c0691n2, 3);
                    i10 &= -113;
                }
                if (i16 != 0) {
                    float f13 = 0;
                    w = new W(f13, f13, f13, f13);
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if ((i14 & 16) != 0) {
                    if (z11) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -57345;
                }
                if (i18 != 0) {
                    dVar2 = androidx.compose.ui.b.f11024i;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
            } else {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                pVar = pVar2;
                if ((i14 & 2) != 0) {
                    rVarA2 = t.a(0, c0691n2, 3);
                    i10 &= -113;
                }
                if (i16 != 0) {
                    float f14 = 0;
                    w = new W(f14, f14, f14, f14);
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if ((i14 & 16) != 0) {
                    if (z11) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -57345;
                }
                if (i18 != 0) {
                    dVar2 = androidx.compose.ui.b.f11024i;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
            }
            androidx.compose.ui.p pVar7 = pVar;
            InterfaceC0457h interfaceC0457h5 = interfaceC0457h2;
            J j10 = j2;
            int i111 = i10;
            androidx.compose.ui.d dVar5 = dVar2;
            c0691n2.r();
            function1 = function2;
            c0691n = c0691n2;
            U u10 = w;
            boolean z14 = z11;
            r rVar4 = rVarA2;
            a.c(pVar7, rVar4, u10, z14, interfaceC0457h5, dVar5, j10, true, function1, c0691n, (i111 & 14) | 12582912 | (i111 & 112) | (i111 & 896) | (i111 & 7168) | (i111 & 57344) | (i111 & 458752) | (i111 & 3670016) | ((i111 << 3) & 234881024), 0);
            j = j10;
            dVar = dVar5;
            interfaceC0457h = interfaceC0457h5;
            z10 = z14;
            u3 = u10;
            rVar = rVar4;
            pVar3 = pVar7;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new LazyDslKt$LazyRow$2(pVar3, rVar, u3, z10, interfaceC0457h, dVar, j, function1, iV, i14);
        }
    }
}
