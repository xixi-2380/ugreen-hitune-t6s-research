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
final class AppBarKt$BottomAppBar$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$BottomAppBar$4(androidx.compose.ui.p pVar, long j, long j2, float f10, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$tonalElevation = f10;
        this.$contentPadding = u3;
        this.$windowInsets = q0Var;
        this.$content = oVar;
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
        int i11;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.layout.U u3;
        int i12;
        p051dc.o oVar;
        C0691n c0691n;
        androidx.compose.foundation.layout.U u5;
        float f10;
        long j;
        long j2;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.p pVar3 = this.$modifier;
        long jA = this.$containerColor;
        long jB = this.$contentColor;
        float f11 = this.$tonalElevation;
        androidx.compose.foundation.layout.U u9 = this.$contentPadding;
        androidx.compose.foundation.layout.q0 q0VarB = this.$windowInsets;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f12 = AbstractC0625s.f10476a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1391700845);
        int i14 = i13 & 1;
        if (i14 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i13 & 2) == 0 && c0691n2.e(jA)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i13 & 4) == 0 && c0691n2.e(jB)) ? 256 : 128;
        }
        int i15 = i13 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.c(f11) ? 2048 : 1024;
        }
        int i16 = i13 & 16;
        if (i16 != 0) {
            i10 |= 24576;
            i11 = i16;
        } else {
            i11 = i16;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.f(u9) ? 16384 : 8192;
            }
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i13 & 32) == 0 && c0691n2.f(q0VarB)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i13 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.h(oVar2) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n2.z()) {
            c0691n2.N();
            j = jB;
            f10 = f11;
            u5 = u9;
            c0691n = c0691n2;
            pVar2 = pVar3;
            j2 = jA;
            oVar = oVar2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i14 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if ((i13 & 2) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i10 &= -113;
                }
                if ((i13 & 4) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i10 &= -897;
                }
                if (i15 != 0) {
                    f11 = AbstractC0655z.f10573a;
                }
                if (i11 != 0) {
                    u9 = AbstractC0655z.f10574b;
                }
                if ((i13 & 32) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i10 &= -458753;
                }
                pVar = pVar4;
                u3 = u9;
                i12 = i10;
            } else {
                c0691n2.N();
                if ((i13 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i13 & 32) != 0) {
                    i10 &= -458753;
                }
                u3 = u9;
                i12 = i10;
                pVar = pVar3;
            }
            float f13 = f11;
            c0691n2.r();
            oVar = oVar2;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar5 = pVar;
            long j3 = jB;
            long j9 = jA;
            AbstractC0625s.a(pVar5, j9, j3, f13, u3, q0VarB, oVar, c0691n, (i12 & 14) | 1572864 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | ((i12 << 3) & 29360128), 0);
            u5 = u3;
            f10 = f13;
            j = j3;
            j2 = j9;
            pVar2 = pVar5;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AppBarKt$BottomAppBar$4(pVar2, j2, j, f10, u5, q0VarB, oVar, iV, i13);
        }
    }
}
