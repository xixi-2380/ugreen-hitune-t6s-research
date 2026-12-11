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
final class NavigationDrawerKt$ModalDrawerSheet$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $drawerContainerColor;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ androidx.compose.ui.graphics.W $drawerShape;
    final /* synthetic */ float $drawerTonalElevation;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$ModalDrawerSheet$1(androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, float f10, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$drawerShape = w;
        this.$drawerContainerColor = j;
        this.$drawerContentColor = j2;
        this.$drawerTonalElevation = f10;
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
        androidx.compose.ui.p pVar;
        float f10;
        int i11;
        long j;
        p051dc.o oVar;
        C0691n c0691n;
        androidx.compose.ui.p pVar2;
        long j2;
        androidx.compose.ui.graphics.W w;
        androidx.compose.ui.p pVar3 = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$drawerShape;
        long jA = this.$drawerContainerColor;
        long jB = this.$drawerContentColor;
        float f11 = this.$drawerTonalElevation;
        androidx.compose.foundation.layout.q0 q0VarB = this.$windowInsets;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f12 = AbstractC0559e2.f10150a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1001163336);
        int i13 = i12 & 1;
        if (i13 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i12 & 2) == 0 && c0691n2.f(wA)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i12 & 4) == 0 && c0691n2.e(jA)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n2.e(jB)) ? 2048 : 1024;
        }
        int i14 = i12 & 16;
        if (i14 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.c(f11) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i12 & 32) == 0 && c0691n2.f(q0VarB)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i12 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.h(oVar2) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n2.z()) {
            c0691n2.N();
            j = jB;
            oVar = oVar2;
            c0691n = c0691n2;
            pVar2 = pVar3;
            w = wA;
            j2 = jA;
            f10 = f11;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i13 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if ((i12 & 2) != 0) {
                    float f13 = U0.f10022a;
                    c0691n2.U(928378975);
                    wA = J2.a(p285y.E.f38541g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -113;
                }
                if ((i12 & 4) != 0) {
                    jA = U0.a(c0691n2);
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i10 &= -7169;
                }
                if (i14 != 0) {
                    f11 = U0.f10022a;
                }
                if ((i12 & 32) != 0) {
                    q0VarB = U0.b(c0691n2);
                    i10 &= -458753;
                }
                pVar = pVar4;
                f10 = f11;
                i11 = i10;
                j = jB;
            } else {
                c0691n2.N();
                if ((i12 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i12 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i12 & 32) != 0) {
                    i10 &= -458753;
                }
                i11 = i10;
                pVar = pVar3;
                j = jB;
                f10 = f11;
            }
            c0691n2.r();
            int i15 = i11 << 3;
            oVar = oVar2;
            c0691n = c0691n2;
            pVar2 = pVar;
            j2 = jA;
            w = wA;
            AbstractC0559e2.a(q0VarB, pVar2, w, j2, j, f10, oVar, c0691n, ((i11 >> 15) & 14) | (i15 & 112) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (i15 & 458752) | (i11 & 3670016), 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$ModalDrawerSheet$1(pVar2, w, j2, j, f10, q0VarB, oVar, iV, i12);
        }
    }
}
