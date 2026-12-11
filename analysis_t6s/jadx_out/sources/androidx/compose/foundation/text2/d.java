package androidx.compose.foundation.text2;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9535a = new d();

    public final void a(final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-186734623);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.f(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            function2.invoke(c0691n, Integer.valueOf(i10 & 14));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$DefaultTextFieldDecorator$1$Decoration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    this.$tmp0_rcvr.a(function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
