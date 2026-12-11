package androidx.compose.ui.viewinterop;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidView_androidKt$AndroidView$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1 $factory;
    final /* synthetic */ p $modifier;
    final /* synthetic */ Function1 $update;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$1(Function1 function1, p pVar, Function1 function2, int i3, int i10) {
        super(2);
        this.$factory = function1;
        this.$modifier = pVar;
        this.$update = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        p pVar;
        Function1 function1;
        Function1 function2 = this.$factory;
        p pVar2 = this.$modifier;
        Function1 function3 = this.$update;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        Function1 function4 = g.f12504a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1783766393);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | iV;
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
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.h(function3) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            function1 = function3;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            Function1 function5 = i13 != 0 ? function4 : function3;
            p pVar3 = pVar2;
            g.a(function2, pVar3, null, function4, function5, c0691n, (i10 & 14) | 3072 | (i10 & 112) | ((i10 << 6) & 57344), 4);
            pVar = pVar3;
            function1 = function5;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidView_androidKt$AndroidView$1(function2, pVar, function1, iV, i11);
        }
    }
}
