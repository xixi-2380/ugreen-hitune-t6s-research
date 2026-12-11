package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2199n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class FloatingActionButtonKt$LargeFloatingActionButton$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ C0593l1 $elevation;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonKt$LargeFloatingActionButton$2(p051dc.a aVar, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, C0593l1 c0593l1, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$elevation = c0593l1;
        this.$interactionSource = mVar;
        this.$content = function2;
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
        androidx.compose.foundation.interaction.m mVar;
        C0593l1 c0593l1;
        long j;
        long j2;
        androidx.compose.ui.graphics.W w;
        p051dc.a aVar = this.$onClick;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$shape;
        long jB = this.$containerColor;
        long jB2 = this.$contentColor;
        C0593l1 c0593l1A = this.$elevation;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0603n1.f10365a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1650866856);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.f(wA)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.e(jB)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.e(jB2)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 32) == 0 && c0691n.f(c0593l1A)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i13 = i11 & 64;
        int i14 = 1572864;
        if (i13 != 0) {
            i10 |= i14;
        } else if ((iV & 1572864) == 0) {
            i14 = c0691n.f(mVar2) ? 1048576 : 524288;
            i10 |= i14;
        }
        if ((i11 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(function2) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            mVar = mVar2;
            c0593l1 = c0593l1A;
            j = jB2;
            j2 = jB;
            w = wA;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    int i15 = AbstractC0583j1.f10298a;
                    c0691n.U(-1835912187);
                    wA = J2.a(AbstractC2199n.f38988b, c0691n);
                    c0691n.q(false);
                    i10 &= -897;
                }
                if ((i11 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n);
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n);
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n);
                    i10 &= -458753;
                }
                if (i13 != 0) {
                    c0691n.U(2133197715);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    i10 &= -458753;
                }
            }
            androidx.compose.ui.p pVar3 = pVar2;
            c0691n.r();
            androidx.compose.ui.graphics.W w3 = wA;
            AbstractC0603n1.a(aVar, androidx.compose.foundation.layout.j0.n(pVar3, AbstractC2199n.c, AbstractC2199n.f38987a, CropImageView.DEFAULT_ASPECT_RATIO, 12), w3, jB, jB2, c0593l1A, mVar2, function2, c0691n, i10 & 33554318, 0);
            pVar = pVar3;
            mVar = mVar2;
            c0593l1 = c0593l1A;
            j = jB2;
            j2 = jB;
            w = w3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new FloatingActionButtonKt$LargeFloatingActionButton$2(aVar, pVar, w, j2, j, c0593l1, mVar, function2, iV, i11);
        }
    }
}
