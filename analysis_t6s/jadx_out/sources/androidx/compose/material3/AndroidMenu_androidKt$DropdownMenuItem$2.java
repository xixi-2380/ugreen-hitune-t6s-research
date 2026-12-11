package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidMenu_androidKt$DropdownMenuItem$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ J1 $colors;
    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ Function2 $text;
    final /* synthetic */ Function2 $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidMenu_androidKt$DropdownMenuItem$2(Function2 function2, p051dc.a aVar, androidx.compose.ui.p pVar, Function2 function3, Function2 function4, boolean z10, J1 j2, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$text = function2;
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$leadingIcon = function3;
        this.$trailingIcon = function4;
        this.$enabled = z10;
        this.$colors = j2;
        this.$contentPadding = u3;
        this.$interactionSource = mVar;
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
        Function2 function2;
        Function2 function3 = this.$text;
        p051dc.a aVar = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function4 = this.$leadingIcon;
        Function2 function5 = this.$trailingIcon;
        boolean z10 = this.$enabled;
        J1 j2 = this.$colors;
        androidx.compose.foundation.layout.U u3 = this.$contentPadding;
        androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1826340448);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(aVar) ? 32 : 16;
        }
        int i13 = i12 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar) ? 256 : 128;
        }
        int i14 = i12 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(function4) ? 2048 : 1024;
        }
        int i15 = i12 & 16;
        if (i15 != 0) {
            i10 |= 24576;
            i11 = i15;
        } else {
            i11 = i15;
            if ((iV & 24576) == 0) {
                i10 |= c0691n.h(function5) ? 16384 : 8192;
            }
        }
        int i16 = i12 & 32;
        int i17 = 196608;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 196608) == 0) {
            i17 = c0691n.g(z10) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i17;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i12 & 64) == 0 && c0691n.f(j2)) ? 1048576 : 524288;
        }
        int i18 = i12 & 128;
        int i19 = 12582912;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 12582912) == 0) {
            i19 = c0691n.f(u3) ? 8388608 : 4194304;
            i10 |= i19;
        }
        int i20 = i12 & 256;
        int i21 = 100663296;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 100663296) == 0) {
            i21 = c0691n.f(mVar) ? 67108864 : 33554432;
            i10 |= i21;
        }
        if ((i10 & 38347923) == 38347922 && c0691n.z()) {
            c0691n.N();
            function2 = function3;
            aVar = aVar;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    function4 = null;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if (i16 != 0) {
                    z10 = true;
                }
                if ((i12 & 64) != 0) {
                    androidx.compose.foundation.layout.W w = I1.f9902a;
                    c0691n.U(1326531516);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    j2 = c0562f0.f10192g0;
                    if (j2 == null) {
                        J1 j3 = new J1(AbstractC0572h0.c(c0562f0, p285y.B.f38518f), AbstractC0572h0.c(c0562f0, p285y.B.f38521i), AbstractC0572h0.c(c0562f0, p285y.B.f38522l), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.B.f38517e)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.B.f38520h)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.B.k)));
                        c0562f0.f10192g0 = j3;
                        j2 = j3;
                    }
                    c0691n.q(false);
                    i10 &= -3670017;
                } else {
                    aVar = aVar;
                }
                if (i18 != 0) {
                    u3 = I1.f9902a;
                }
                if (i20 != 0) {
                    c0691n.U(1989948114);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
                if ((i12 & 64) != 0) {
                    i10 &= -3670017;
                }
                aVar = aVar;
            }
            c0691n.r();
            function2 = function3;
            K1.b(function2, aVar, pVar, function4, function5, z10, j2, u3, mVar, c0691n, i10 & 268435454);
        }
        androidx.compose.foundation.interaction.m mVar2 = mVar;
        androidx.compose.foundation.layout.U u5 = u3;
        J1 j9 = j2;
        boolean z11 = z10;
        Function2 function6 = function5;
        Function2 function7 = function4;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidMenu_androidKt$DropdownMenuItem$2(function2, aVar, pVar2, function7, function6, z11, j9, u5, mVar2, iV, i12);
        }
    }
}
