package androidx.compose.foundation;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CanvasKt$Canvas$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onDraw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasKt$Canvas$3(androidx.compose.ui.p pVar, String str, Function1 function1, int i3) {
        super(2);
        this.$modifier = pVar;
        this.$contentDescription = str;
        this.$onDraw = function1;
        this.$$changed = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar = this.$modifier;
        final String str = this.$contentDescription;
        Function1 function1 = this.$onDraw;
        int iV = C0663c.V(this.$$changed | 1);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1162737955);
        if ((iV & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 112) == 0) {
            i10 |= c0691n.f(str) ? 32 : 16;
        }
        if ((iV & 896) == 0) {
            i10 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.p pVarD = androidx.compose.ui.draw.f.d(pVar, function1);
            c0691n.U(-403028284);
            boolean zF = c0691n.f(str);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.foundation.CanvasKt$Canvas$2$1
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
                        androidx.compose.ui.semantics.t.k(vVar, str);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0451b.d(c0691n, androidx.compose.ui.semantics.n.b(pVarD, false, (Function1) objJ));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CanvasKt$Canvas$3(pVar, str, function1, iV);
        }
    }
}
