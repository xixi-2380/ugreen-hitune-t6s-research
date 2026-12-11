package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CrossfadeKt$Crossfade$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ InterfaceC0394w $animationSpec;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Object $targetState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$2(Object obj, androidx.compose.ui.p pVar, InterfaceC0394w interfaceC0394w, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$targetState = obj;
        this.$modifier = pVar;
        this.$animationSpec = interfaceC0394w;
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
        p051dc.o oVar;
        androidx.compose.ui.p pVar;
        InterfaceC0394w interfaceC0394w;
        Object obj = this.$targetState;
        androidx.compose.ui.p pVar2 = this.$modifier;
        InterfaceC0394w interfaceC0394wX = this.$animationSpec;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(523603005);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(obj) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.h(oVar2) ? 2048 : 1024;
        }
        if (i13 == 4 && (i10 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            interfaceC0394w = interfaceC0394wX;
            oVar = oVar2;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            androidx.compose.ui.p pVar3 = pVar2;
            if (i13 != 0) {
                interfaceC0394wX = AbstractC0374b.x(0, 0, null, 7);
            }
            oVar = oVar2;
            InterfaceC0394w interfaceC0394w2 = interfaceC0394wX;
            AbstractC0398d.i(AbstractC0374b.A(obj, null, c0691n, i10 & 14, 2), pVar3, interfaceC0394w2, null, oVar, c0691n, (i10 & 112) | 512 | ((i10 << 3) & 57344), 4);
            pVar = pVar3;
            interfaceC0394w = interfaceC0394w2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CrossfadeKt$Crossfade$2(obj, pVar, interfaceC0394w, oVar, iV, i11);
        }
    }
}
