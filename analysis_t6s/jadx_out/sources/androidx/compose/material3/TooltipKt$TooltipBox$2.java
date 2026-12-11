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
final class TooltipKt$TooltipBox$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enableUserInput;
    final /* synthetic */ boolean $focusable;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.window.r $positionProvider;
    final /* synthetic */ H3 $state;
    final /* synthetic */ p051dc.o $tooltip;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$TooltipBox$2(androidx.compose.ui.window.r rVar, p051dc.o oVar, H3 h10, androidx.compose.ui.p pVar, boolean z10, boolean z11, Function2 function2, int i3, int i10) {
        super(2);
        this.$positionProvider = rVar;
        this.$tooltip = oVar;
        this.$modifier = pVar;
        this.$focusable = z10;
        this.$enableUserInput = z11;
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
        androidx.compose.ui.window.r rVar = this.$positionProvider;
        p051dc.o oVar = this.$tooltip;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z10 = this.$focusable;
        boolean z11 = this.$enableUserInput;
        Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = G3.f9877a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1836749106);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(rVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(oVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(null) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(pVar) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.g(z10) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n.g(z11) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i11 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n.h(function2) ? 1048576 : 524288;
        }
        if ((i10 & 599187) != 599186 || !c0691n.z()) {
            throw null;
        }
        c0691n.N();
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TooltipKt$TooltipBox$2(rVar, oVar, null, pVar, z10, z11, function2, iV, i11);
        }
    }
}
