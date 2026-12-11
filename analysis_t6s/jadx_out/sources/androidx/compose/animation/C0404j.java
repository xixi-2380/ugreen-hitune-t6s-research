package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.animation.core.T;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0761s;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0404j implements InterfaceC0761s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.S f8281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0662b0 f8282b;
    public final /* synthetic */ C0405k c;

    public C0404j(C0405k c0405k, androidx.compose.animation.core.S s10, InterfaceC0662b0 interfaceC0662b0) {
        this.c = c0405k;
        this.f8281a = s10;
        this.f8282b = interfaceC0662b0;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.A(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.t(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.B(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.d(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final V vC = g3.C(j2);
        final C0405k c0405k = this.c;
        androidx.compose.animation.core.Q qA = this.f8281a.a(new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                InterfaceC0394w interfaceC0394w;
                Q0 q3 = (Q0) c0405k.f8285d.get(t3.b());
                long j3 = q3 != null ? ((T.k) q3.getValue()).f4796a : 0L;
                Q0 q6 = (Q0) c0405k.f8285d.get(t3.a());
                long j9 = q6 != null ? ((T.k) q6.getValue()).f4796a : 0L;
                N n6 = (N) this.f8282b.getValue();
                return (n6 == null || (interfaceC0394w = (InterfaceC0394w) n6.f8114a.invoke(new T.k(j3), new T.k(j9))) == null) ? AbstractC0374b.w(7, null) : interfaceC0394w;
            }
        }, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m12invokeYEO4UFw(obj));
            }

            /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
            public final long m12invokeYEO4UFw(Object obj) {
                Q0 q3 = (Q0) c0405k.f8285d.get(obj);
                if (q3 != null) {
                    return ((T.k) q3.getValue()).f4796a;
                }
                return 0L;
            }
        });
        c0405k.f8286e = qA;
        final long jA = ((androidx.compose.ui.i) c0405k.f8284b).a(F0.a.a(vC.f11483a, vC.f11484b), ((T.k) qA.getValue()).f4796a, LayoutDirection.Ltr);
        return j.S((int) (((T.k) qA.getValue()).f4796a >> 32), (int) (((T.k) qA.getValue()).f4796a & 4294967295L), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                U.f(u3, vC, jA);
            }
        });
    }
}
