package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.state.ToggleableState;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CheckboxKt$Checkbox$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ W $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckboxKt$Checkbox$3(boolean z10, Function1 function1, androidx.compose.ui.p pVar, boolean z11, W w, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$checked = z10;
        this.$onCheckedChange = function1;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$colors = w;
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
        p051dc.a aVar;
        C0691n c0691n;
        androidx.compose.ui.p pVar;
        boolean z10;
        W w;
        androidx.compose.foundation.interaction.m mVar;
        final boolean z11 = this.$checked;
        final Function1 function1 = this.$onCheckedChange;
        androidx.compose.ui.p pVar2 = this.$modifier;
        boolean z12 = this.$enabled;
        W wB = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = Y.f10067a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1406741137);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar2) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z12) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.f(wB)) ? 16384 : 8192;
        }
        int i14 = i11 & 32;
        int i15 = 196608;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 196608) == 0) {
            i15 = c0691n2.f(mVar2) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i15;
        }
        if ((i10 & 74899) == 74898 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            mVar = mVar2;
            w = wB;
            z10 = z12;
            pVar = pVar2;
        } else {
            c0691n2.P();
            int i16 = iV & 1;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i16 == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if ((i11 & 16) != 0) {
                    wB = AbstractC0581j.B(c0691n2);
                    i10 &= -57345;
                }
                if (i14 != 0) {
                    c0691n2.U(1557792488);
                    Object objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
            }
            androidx.compose.ui.p pVar3 = pVar2;
            W w3 = wB;
            c0691n2.r();
            ToggleableState toggleableState = z11 ? ToggleableState.On : ToggleableState.Off;
            c0691n2.U(1557792614);
            if (function1 != null) {
                c0691n2.U(1557792657);
                boolean z13 = ((i10 & 112) == 32) | ((i10 & 14) == 4);
                Object objJ2 = c0691n2.J();
                if (z13 || objJ2 == t3) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m202invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m202invoke() {
                            function1.invoke(Boolean.valueOf(!z11));
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                aVar = (p051dc.a) objJ2;
                c0691n2.q(false);
            } else {
                aVar = null;
            }
            p051dc.a aVar2 = aVar;
            c0691n2.q(false);
            boolean z14 = z12;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n = c0691n2;
            Y.b(toggleableState, aVar2, pVar3, z14, w3, mVar3, c0691n, i10 & 524160, 0);
            pVar = pVar3;
            z10 = z14;
            w = w3;
            mVar = mVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CheckboxKt$Checkbox$3(z11, function1, pVar, z10, w, mVar, iV, i11);
        }
    }
}
