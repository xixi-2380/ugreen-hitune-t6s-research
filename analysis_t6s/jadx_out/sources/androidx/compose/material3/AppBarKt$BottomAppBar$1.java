package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AppBarKt$BottomAppBar$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $actions;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
    final /* synthetic */ Function2 $floatingActionButton;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$BottomAppBar$1(p051dc.o oVar, androidx.compose.ui.p pVar, Function2 function2, long j, long j2, float f10, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.layout.q0 q0Var, int i3, int i10) {
        super(2);
        this.$actions = oVar;
        this.$modifier = pVar;
        this.$floatingActionButton = function2;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$tonalElevation = f10;
        this.$contentPadding = u3;
        this.$windowInsets = q0Var;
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
        p051dc.o oVar;
        p051dc.o oVar2 = this.$actions;
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function2 = this.$floatingActionButton;
        long jA = this.$containerColor;
        long jB = this.$contentColor;
        float f10 = this.$tonalElevation;
        androidx.compose.foundation.layout.U u3 = this.$contentPadding;
        androidx.compose.foundation.layout.q0 q0VarB = this.$windowInsets;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f11 = AbstractC0625s.f10476a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2141738945);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(oVar2) ? 4 : 2) | iV;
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
            i10 |= c0691n.h(function2) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.e(jA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.e(jB)) ? 16384 : 8192;
        }
        int i14 = i11 & 32;
        int i15 = 196608;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 196608) == 0) {
            i15 = c0691n.c(f10) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i15;
        }
        int i16 = i11 & 64;
        int i17 = 1572864;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 1572864) == 0) {
            i17 = c0691n.f(u3) ? 1048576 : 524288;
            i10 |= i17;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i11 & 128) == 0 && c0691n.f(q0VarB)) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            oVar = oVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    function2 = null;
                }
                if ((i11 & 8) != 0) {
                    jA = AbstractC0655z.a(c0691n);
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n);
                    i10 &= -57345;
                }
                if (i14 != 0) {
                    f10 = AbstractC0655z.f10573a;
                }
                if (i16 != 0) {
                    u3 = AbstractC0655z.f10574b;
                }
                if ((i11 & 128) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n);
                    i10 &= -29360129;
                }
            } else {
                c0691n.N();
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 128) != 0) {
                    i10 &= -29360129;
                }
            }
            c0691n.r();
            oVar = oVar2;
            AbstractC0625s.b(oVar, pVar, function2, jA, jB, f10, u3, q0VarB, c0691n, 100663296 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (29360128 & i10), 0);
        }
        androidx.compose.foundation.layout.q0 q0Var = q0VarB;
        androidx.compose.foundation.layout.U u5 = u3;
        float f12 = f10;
        long j = jB;
        long j2 = jA;
        Function2 function3 = function2;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AppBarKt$BottomAppBar$1(oVar, pVar2, function3, j2, j, f12, u5, q0Var, iV, i11);
        }
    }
}
