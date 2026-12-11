package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TestModifierUpdaterKt$TestModifierUpdaterLayout$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $onAttached;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestModifierUpdaterKt$TestModifierUpdaterLayout$2(Function1 function1, int i3) {
        super(2);
        this.$onAttached = function1;
        this.$$changed = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        final Function1 function1 = this.$onAttached;
        int iV = C0663c.V(this.$$changed | 1);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1673066036);
        if ((iV & 14) == 0) {
            i10 = (c0691n.h(function1) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            int i11 = c0691n.f10798P;
            final p051dc.a aVar = androidx.compose.ui.node.B.f11545K;
            c0691n.U(1886828752);
            c0691n.O(125, 1, null, null);
            c0691n.f10812q = true;
            if (c0691n.f10797O) {
                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$$inlined$ComposeNode$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                    @Override // p051dc.a
                    public final androidx.compose.ui.node.B invoke() {
                        return aVar.invoke();
                    }
                });
            } else {
                c0691n.g0();
            }
            InterfaceC0776h.f11724n1.getClass();
            C0663c.R(c0691n, f0.f11502a, C0775g.f11722f);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                d1.v(i11, c0691n, i11, function2);
            }
            C0663c.D(c0691n, new Function1() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.node.B) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.node.B b10) {
                    function1.invoke(new N(4));
                }
            });
            c0691n.q(true);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TestModifierUpdaterKt$TestModifierUpdaterLayout$2(function1, iV);
        }
    }
}
