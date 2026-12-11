package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k0 f8592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8594p;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8594p ? interfaceC0755l.A(Integer.MAX_VALUE) : interfaceC0755l.A(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8594p ? interfaceC0755l.t(i3) : interfaceC0755l.t(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8594p ? interfaceC0755l.B(Integer.MAX_VALUE) : interfaceC0755l.B(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8594p ? interfaceC0755l.d(i3) : interfaceC0755l.d(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        AbstractC0446i.d(j2, this.f8594p ? Orientation.Vertical : Orientation.Horizontal);
        final androidx.compose.ui.layout.V vC = g3.C(T.a.b(0, j2, this.f8594p ? T.a.i(j2) : Integer.MAX_VALUE, 0, this.f8594p ? Integer.MAX_VALUE : T.a.h(j2), 5));
        int i3 = vC.f11483a;
        int i10 = T.a.i(j2);
        if (i3 > i10) {
            i3 = i10;
        }
        int i11 = vC.f11484b;
        int iH = T.a.h(j2);
        if (i11 > iH) {
            i11 = iH;
        }
        final int i12 = vC.f11484b - i11;
        int i13 = vC.f11483a - i3;
        if (!this.f8594p) {
            i12 = i13;
        }
        this.f8592n.f(i12);
        this.f8592n.f8586b.l(this.f8594p ? i11 : i3);
        return j.S(i3, i11, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.ScrollingLayoutNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                int iP = p000a.a.p(this.this$0.f8592n.f8585a.k(), 0, i12);
                l0 l0Var = this.this$0;
                int i14 = l0Var.f8593o ? iP - i12 : -iP;
                boolean z10 = l0Var.f8594p;
                androidx.compose.ui.layout.U.h(u3, vC, z10 ? 0 : i14, z10 ? i14 : 0);
            }
        });
    }
}
