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
final class TextFieldDefaults$OutlinedBorderContainerBox$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0624r3 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ float $focusedBorderThickness;
    final /* synthetic */ androidx.compose.foundation.interaction.l $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ C0629s3 $tmp0_rcvr;
    final /* synthetic */ float $unfocusedBorderThickness;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$OutlinedBorderContainerBox$1(C0629s3 c0629s3, boolean z10, boolean z11, androidx.compose.foundation.interaction.l lVar, C0624r3 c0624r3, androidx.compose.ui.graphics.W w, float f10, float f11, int i3, int i10) {
        super(2);
        this.$tmp0_rcvr = c0629s3;
        this.$enabled = z10;
        this.$isError = z11;
        this.$interactionSource = lVar;
        this.$colors = c0624r3;
        this.$shape = w;
        this.$focusedBorderThickness = f10;
        this.$unfocusedBorderThickness = f11;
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
        C0624r3 c0624r3;
        androidx.compose.foundation.interaction.l lVar;
        boolean z10;
        boolean z11;
        float f10;
        float f11;
        C0629s3 c0629s3 = this.$tmp0_rcvr;
        boolean z12 = this.$enabled;
        boolean z13 = this.$isError;
        androidx.compose.foundation.interaction.l lVar2 = this.$interactionSource;
        C0624r3 c0624r4 = this.$colors;
        androidx.compose.ui.graphics.W wA = this.$shape;
        float f12 = this.$focusedBorderThickness;
        float f13 = this.$unfocusedBorderThickness;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        c0629s3.getClass();
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1998946250);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z12) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.g(z13) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(lVar2) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(c0624r4) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.f(wA)) ? 16384 : 8192;
        }
        int i12 = i11 & 32;
        int i13 = 196608;
        if (i12 != 0) {
            i10 |= i13;
        } else if ((196608 & iV) == 0) {
            i13 = c0691n.c(f12) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i13;
        }
        int i14 = i11 & 64;
        int i15 = 1572864;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((1572864 & iV) == 0) {
            i15 = c0691n.c(f13) ? 1048576 : 524288;
            i10 |= i15;
        }
        if ((599187 & i10) == 599186 && c0691n.z()) {
            c0691n.N();
            f11 = f13;
            f10 = f12;
            c0624r3 = c0624r4;
            lVar = lVar2;
            z10 = z13;
            z11 = z12;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if ((i11 & 16) != 0) {
                    wA = J2.a(p285y.K.f38583b, c0691n);
                    i10 &= -57345;
                }
                if (i12 != 0) {
                    f12 = C0574h2.f10258e;
                }
                if (i14 != 0) {
                    f13 = C0574h2.f10257d;
                }
            } else {
                c0691n.N();
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
            }
            float f14 = f13;
            int i16 = i10;
            androidx.compose.ui.graphics.W w = wA;
            float f15 = f12;
            c0691n.r();
            c0624r3 = c0624r4;
            lVar = lVar2;
            z10 = z13;
            z11 = z12;
            C0574h2.f10255a.a(z11, z10, lVar, c0624r3, w, f15, f14, c0691n, (i16 & 14) | 12582912 | (i16 & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
            wA = w;
            f10 = f15;
            f11 = f14;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$OutlinedBorderContainerBox$1(c0629s3, z11, z10, lVar, c0624r3, wA, f10, f11, iV, i11);
        }
    }
}
