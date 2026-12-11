package androidx.compose.foundation.layout;

import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Direction f8786n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Lambda f8787o;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.a(this.f8786n != Direction.Vertical ? 0 : T.a.k(j2), T.a.i(j2), this.f8786n == Direction.Horizontal ? T.a.j(j2) : 0, T.a.h(j2)));
        final int iP = p000a.a.p(vC.f11483a, T.a.k(j2), T.a.i(j2));
        final int iP2 = p000a.a.p(vC.f11484b, T.a.j(j2), T.a.h(j2));
        return j.S(iP, iP2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.WrapContentNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
            public final void invoke(androidx.compose.ui.layout.U u3) {
                ?? r3 = this.this$0.f8787o;
                int i3 = iP;
                androidx.compose.ui.layout.V v3 = vC;
                androidx.compose.ui.layout.U.f(u3, vC, ((T.i) r3.invoke(new T.k(F0.a.a(i3 - v3.f11483a, iP2 - v3.f11484b)), j.getLayoutDirection())).f4792a);
            }
        });
    }
}
