package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTooltip_androidKt$BasicTooltipBox$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enableUserInput;
    final /* synthetic */ boolean $focusable;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.window.r $positionProvider;
    final /* synthetic */ InterfaceC0449l $state;
    final /* synthetic */ Function2 $tooltip;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTooltip_androidKt$BasicTooltipBox$3(androidx.compose.ui.window.r rVar, Function2 function2, InterfaceC0449l interfaceC0449l, androidx.compose.ui.p pVar, boolean z10, boolean z11, Function2 function3, int i3, int i10) {
        super(2);
        this.$positionProvider = rVar;
        this.$tooltip = function2;
        this.$modifier = pVar;
        this.$focusable = z10;
        this.$enableUserInput = z11;
        this.$content = function3;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a  */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    /* JADX WARN: Code duplicated, block: B:93:0x015b  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        Object objJ;
        int i13;
        p051dc.a aVar;
        Function2 function2;
        androidx.compose.ui.window.r rVar = this.$positionProvider;
        Function2 function3 = this.$tooltip;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z10 = this.$focusable;
        boolean z11 = this.$enableUserInput;
        Function2 function4 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-868234445);
        if ((i14 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(rVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i14 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(null) ? 256 : 128;
        }
        if ((i14 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.f(pVar) ? 2048 : 1024;
        }
        if ((i14 & 16) != 0) {
            i10 |= 24576;
        } else if ((57344 & iV) == 0) {
            i10 |= c0691n.g(z10) ? 16384 : 8192;
        }
        if ((i14 & 32) == 0) {
            if ((458752 & iV) == 0) {
                i11 = c0691n.g(z11) ? 131072 : DataUtil.SIZE_64K;
            }
            if ((i14 & 64) != 0) {
                if ((3670016 & iV) == 0) {
                    if (c0691n.h(function4)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                }
                if ((i10 & 2995931) != 599186 && c0691n.z()) {
                    c0691n.N();
                    C0699r0 c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTooltip_androidKt$BasicTooltipBox$3(rVar, function3, null, pVar, z10, z11, function4, iV, i14);
                        return;
                    }
                    return;
                }
                objJ = d1.j(c0691n, 773894976, -492369756);
                if (objJ == C0681i.f10754a) {
                    objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
                }
                c0691n.q(false);
                kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
                c0691n.q(false);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, C0775g.f11722f);
                C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
                function2 = C0775g.f11723g;
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                    d1.v(i13, c0691n, i13, function2);
                }
                d1.w(0, aVarL, new x0(c0691n), c0691n, 2058660585);
                c0691n.U(2056005864);
                throw null;
            }
            i12 = 1572864;
            i10 |= i12;
            if ((i10 & 2995931) != 599186) {
            }
            objJ = d1.j(c0691n, 773894976, -492369756);
            if (objJ == C0681i.f10754a) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            kotlinx.coroutines.internal.e eVar2 = ((C0713x) objJ).f10992a;
            c0691n.q(false);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC2, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M2, C0775g.f11721e);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                d1.v(i13, c0691n, i13, function2);
            } else {
                d1.v(i13, c0691n, i13, function2);
            }
            d1.w(0, aVarL2, new x0(c0691n), c0691n, 2058660585);
            c0691n.U(2056005864);
            throw null;
        }
        i11 = 196608;
        i10 |= i11;
        if ((i14 & 64) != 0) {
            if ((3670016 & iV) == 0) {
                if (c0691n.h(function4)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
            }
            if ((i10 & 2995931) != 599186) {
            }
            objJ = d1.j(c0691n, 773894976, -492369756);
            if (objJ == C0681i.f10754a) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            kotlinx.coroutines.internal.e eVar3 = ((C0713x) objJ).f10992a;
            c0691n.q(false);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC3, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M3, C0775g.f11721e);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                d1.v(i13, c0691n, i13, function2);
            } else {
                d1.v(i13, c0691n, i13, function2);
            }
            d1.w(0, aVarL3, new x0(c0691n), c0691n, 2058660585);
            c0691n.U(2056005864);
            throw null;
        }
        i12 = 1572864;
        i10 |= i12;
        if ((i10 & 2995931) != 599186) {
        }
        objJ = d1.j(c0691n, 773894976, -492369756);
        if (objJ == C0681i.f10754a) {
            objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
        }
        c0691n.q(false);
        kotlinx.coroutines.internal.e eVar4 = ((C0713x) objJ).f10992a;
        c0691n.q(false);
        c0691n.U(733328855);
        androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
        c0691n.U(-1323940314);
        i13 = c0691n.f10798P;
        InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
        InterfaceC0776h.f11724n1.getClass();
        aVar = C0775g.f11719b;
        androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
        c0691n.X();
        if (c0691n.f10797O) {
            c0691n.l(aVar);
        } else {
            c0691n.g0();
        }
        C0663c.R(c0691n, hC4, C0775g.f11722f);
        C0663c.R(c0691n, interfaceC0688l0M4, C0775g.f11721e);
        function2 = C0775g.f11723g;
        if (c0691n.f10797O) {
            d1.v(i13, c0691n, i13, function2);
        } else {
            d1.v(i13, c0691n, i13, function2);
        }
        d1.w(0, aVarL4, new x0(c0691n), c0691n, 2058660585);
        c0691n.U(2056005864);
        throw null;
    }
}
