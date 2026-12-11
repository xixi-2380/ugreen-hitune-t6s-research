package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SelectionContainerKt$SelectionContainer$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$SelectionContainer$2(androidx.compose.ui.p pVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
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
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1075498320);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            c0691n.U(-492369756);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = C0663c.J(null, androidx.compose.runtime.T.f10671f);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
            C0521n c0521n = (C0521n) interfaceC0662b0.getValue();
            c0691n.U(-861885378);
            boolean zF = c0691n.f(interfaceC0662b0);
            Object objJ2 = c0691n.J();
            if (zF || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((C0521n) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(C0521n c0521n2) {
                        interfaceC0662b0.setValue(c0521n2);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            AbstractC0508a.b(pVar, c0521n, (Function1) objJ2, function2, c0691n, (i10 & 14) | ((i10 << 6) & 7168), 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SelectionContainerKt$SelectionContainer$2(pVar, function2, iV, i11);
        }
    }
}
