package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AppBarKt$MediumTopAppBar$1 extends Lambda implements Function2 {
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
    public AppBarKt$MediumTopAppBar$1(Function2 function2, androidx.compose.ui.p pVar, Function2 function3, p051dc.o oVar, androidx.compose.foundation.layout.q0 q0Var, J3 j3, K3 k10, int i3, int i10) {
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
        boolean z10;
        int i11;
        Function2 function2;
        p051dc.o oVar;
        androidx.compose.foundation.layout.q0 q0Var;
        J3 j3;
        Function2 function3 = this.$title;
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function4 = this.$navigationIcon;
        p051dc.o oVar2 = this.$actions;
        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
        J3 j9 = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0625s.f10476a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1805417862);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i14 = i12 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(function4) ? 256 : 128;
        }
        int i15 = i12 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(oVar2) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.f(q0Var2)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i12 & 32) == 0 && c0691n.f(j9)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i12 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n.f(null) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n.z()) {
            c0691n.N();
            i11 = i12;
            j3 = j9;
            q0Var = q0Var2;
            oVar = oVar2;
            function2 = function4;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    function4 = AbstractC0577i0.f10266g;
                }
                if (i15 != 0) {
                    oVar2 = AbstractC0577i0.f10267h;
                }
                if ((i12 & 16) != 0) {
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
                    q0Var2 = p3;
                }
                if ((i12 & 32) != 0) {
                    c0691n.U(1268886463);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    J3 j10 = c0562f0.f10183b0;
                    if (j10 == null) {
                        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.f0.f38828a;
                        J3 j11 = new J3(AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), C0737u.c(AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), c0562f0.f10206p) ? AbstractC0572h0.e(c0562f0, p285y.h0.f38878f) : AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), AbstractC0572h0.c(c0562f0, p285y.f0.f38831e), AbstractC0572h0.c(c0562f0, p285y.f0.c), AbstractC0572h0.c(c0562f0, p285y.f0.f38832f));
                        c0562f0.f10183b0 = j11;
                        j9 = j11;
                        z10 = false;
                    } else {
                        j9 = j10;
                        z10 = false;
                    }
                    c0691n.q(z10);
                    i10 &= -458753;
                } else {
                    pVar = pVar;
                }
                pVar = pVar;
            } else {
                c0691n.N();
                if ((i12 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    i10 &= -458753;
                }
            }
            J3 j12 = j9;
            int i16 = i10;
            androidx.compose.foundation.layout.q0 q0Var3 = q0Var2;
            c0691n.r();
            androidx.compose.runtime.R0 r3 = Q3.f9996a;
            p051dc.o oVar3 = oVar2;
            int i17 = ((i16 >> 3) & 14) | 3072 | ((i16 << 3) & 112);
            int i18 = i16 << 12;
            int i19 = ((i16 >> 12) & 896) | 54;
            Function2 function5 = function4;
            i11 = i12;
            AbstractC0625s.e(pVar, function3, Q3.a((O3) c0691n.k(r3), p285y.f0.f38830d), AbstractC0625s.f10480f, function3, Q3.a((O3) c0691n.k(r3), p285y.h0.f38876d), function5, oVar3, q0Var3, j12, p285y.f0.f38829b, p285y.h0.f38875b, c0691n, i17 | (i18 & 57344) | (i18 & 3670016) | (i18 & 29360128) | (i18 & 234881024) | (i18 & 1879048192), i19, 0);
            function2 = function5;
            oVar = oVar3;
            q0Var = q0Var3;
            j3 = j12;
        }
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AppBarKt$MediumTopAppBar$1(function3, pVar2, function2, oVar, q0Var, j3, null, iV, i11);
        }
    }
}
