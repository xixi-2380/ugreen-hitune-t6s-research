package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AppBarKt$SmallTopAppBar$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $actions;
    final /* synthetic */ J3 $colors;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function2 $navigationIcon;
    final /* synthetic */ K3 $scrollBehavior;
    final /* synthetic */ Function2 $title;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$SmallTopAppBar$1(Function2 function2, androidx.compose.ui.p pVar, Function2 function3, p051dc.o oVar, androidx.compose.foundation.layout.q0 q0Var, J3 j3, K3 k10, int i3, int i10) {
        super(2);
        this.$title = function2;
        this.$modifier = pVar;
        this.$navigationIcon = function3;
        this.$actions = oVar;
        this.$windowInsets = q0Var;
        this.$colors = j3;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function2 function2 = this.$title;
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function3 = this.$navigationIcon;
        p051dc.o oVar = this.$actions;
        androidx.compose.foundation.layout.q0 q0Var = this.$windowInsets;
        J3 j3P = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0625s.f10476a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1967617284);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(function3) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(oVar) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.f(q0Var)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 32) == 0 && c0691n.f(j3P)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i11 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n.f(null) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    function3 = AbstractC0577i0.c;
                }
                if (i14 != 0) {
                    oVar = AbstractC0577i0.f10263d;
                }
                if ((i11 & 16) != 0) {
                    c0691n.U(2143182847);
                    c0691n.U(1816710665);
                    c0691n.U(-282936756);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e = C0466q.f(c0691n).f8761g;
                    c0691n.q(false);
                    c0691n.q(false);
                    androidx.compose.foundation.layout.P p3 = new androidx.compose.foundation.layout.P(c0454e, AbstractC0451b.f8685e | 16);
                    c0691n.q(false);
                    i10 &= -57345;
                    q0Var = p3;
                }
                if ((i11 & 32) != 0) {
                    j3P = AbstractC0581j.P(c0691n);
                    i10 &= -458753;
                }
            } else {
                c0691n.N();
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    i10 &= -458753;
                }
            }
            c0691n.r();
            AbstractC0625s.d(function2, pVar, function3, oVar, q0Var, j3P, c0691n, i10 & 4194302, 0);
        }
        Function2 function4 = function3;
        androidx.compose.ui.p pVar2 = pVar;
        J3 j3 = j3P;
        androidx.compose.foundation.layout.q0 q0Var2 = q0Var;
        p051dc.o oVar2 = oVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AppBarKt$SmallTopAppBar$1(function2, pVar2, function4, oVar2, q0Var2, j3, null, iV, i11);
        }
    }
}
