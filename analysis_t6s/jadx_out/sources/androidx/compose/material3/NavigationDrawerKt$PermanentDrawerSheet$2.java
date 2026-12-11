package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationDrawerKt$PermanentDrawerSheet$2 extends Lambda implements Function2 {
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
    public NavigationDrawerKt$PermanentDrawerSheet$2(androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, float f10, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar, int i3, int i10) {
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
        int i11;
        androidx.compose.ui.p pVar;
        float f10;
        int i12;
        long j;
        androidx.compose.ui.graphics.W w;
        int i13;
        p051dc.o oVar;
        C0691n c0691n;
        long j2;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.p pVar3 = this.$modifier;
        androidx.compose.ui.graphics.W w3 = this.$drawerShape;
        long jA = this.$drawerContainerColor;
        long jB = this.$drawerContentColor;
        float f11 = this.$drawerTonalElevation;
        androidx.compose.foundation.layout.q0 q0VarB = this.$windowInsets;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f12 = AbstractC0559e2.f10150a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1733353241);
        int i15 = i14 & 1;
        if (i15 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i14 & 2;
        if (i16 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(w3) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i14 & 4) == 0 && c0691n2.e(jA)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i14 & 8) == 0 && c0691n2.e(jB)) ? 2048 : 1024;
        }
        int i17 = i14 & 16;
        if (i17 != 0) {
            i10 |= 24576;
            i11 = i17;
        } else {
            i11 = i17;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.c(f11) ? 16384 : 8192;
            }
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i14 & 32) == 0 && c0691n2.f(q0VarB)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i14 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.h(oVar2) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n2.z()) {
            c0691n2.N();
            w = w3;
            i13 = i14;
            j = jB;
            oVar = oVar2;
            c0691n = c0691n2;
            pVar2 = pVar3;
            j2 = jA;
            f10 = f11;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i15 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i16 != 0) {
                    w3 = androidx.compose.ui.graphics.C.f11108a;
                }
                if ((i14 & 4) != 0) {
                    jA = U0.a(c0691n2);
                    i10 &= -897;
                }
                if ((i14 & 8) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i10 &= -7169;
                }
                if (i11 != 0) {
                    f11 = U0.f10023b;
                }
                if ((i14 & 32) != 0) {
                    q0VarB = U0.b(c0691n2);
                    i10 &= -458753;
                }
                pVar = pVar4;
                f10 = f11;
                i12 = i10;
                j = jB;
            } else {
                c0691n2.N();
                if ((i14 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i14 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i14 & 32) != 0) {
                    i10 &= -458753;
                }
                i12 = i10;
                pVar = pVar3;
                j = jB;
                f10 = f11;
            }
            c0691n2.r();
            final String strL = AbstractC0581j.L(c0691n2, R.string.navigation_menu);
            c0691n2.U(705343847);
            boolean zF = c0691n2.f(strL);
            Object objJ = c0691n2.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$PermanentDrawerSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.m(vVar, strL);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, false, (Function1) objJ);
            int i18 = i12 << 3;
            w = w3;
            i13 = i14;
            oVar = oVar2;
            c0691n = c0691n2;
            j2 = jA;
            AbstractC0559e2.a(q0VarB, pVarB, w, j2, j, f10, oVar, c0691n, ((i12 >> 15) & 14) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (i18 & 458752) | (i12 & 3670016), 0);
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$PermanentDrawerSheet$2(pVar2, w, j2, j, f10, q0VarB, oVar, iV, i13);
        }
    }
}
