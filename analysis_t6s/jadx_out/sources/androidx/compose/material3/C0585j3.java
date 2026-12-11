package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import androidx.compose.ui.node.InterfaceC0788u;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0585j3 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.runtime.Q0 f10301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0373a f10304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0373a f10305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public T.e f10306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T.e f10307t;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, final long j2) {
        long jB;
        if (((List) this.f10301n.getValue()).isEmpty()) {
            return j.S(0, 0, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$1
                public final void invoke(androidx.compose.ui.layout.U u3) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.U) obj);
                    return kotlin.m.f33901a;
                }
            });
        }
        float f10 = ((C0605n3) ((List) this.f10301n.getValue()).get(this.f10302o)).c;
        if (this.f10303p) {
            T.e eVar = this.f10307t;
            if (eVar != null) {
                C0373a c0373a = this.f10305r;
                if (c0373a == null) {
                    c0373a = new C0373a(eVar, androidx.compose.animation.core.b0.c, null, 12);
                    this.f10305r = c0373a;
                }
                if (!T.e.a(f10, ((T.e) c0373a.f8204e.getValue()).f4783a)) {
                    kotlinx.coroutines.D.A(B0(), null, null, new TabIndicatorOffsetNode$measure$2(c0373a, f10, null), 3);
                }
            } else {
                this.f10307t = new T.e(f10);
            }
        }
        float f11 = ((C0605n3) ((List) this.f10301n.getValue()).get(this.f10302o)).f10373a;
        T.e eVar2 = this.f10306s;
        if (eVar2 != null) {
            C0373a c0373a2 = this.f10304q;
            if (c0373a2 == null) {
                c0373a2 = new C0373a(eVar2, androidx.compose.animation.core.b0.c, null, 12);
                this.f10304q = c0373a2;
            }
            if (!T.e.a(f11, ((T.e) c0373a2.f8204e.getValue()).f4783a)) {
                kotlinx.coroutines.D.A(B0(), null, null, new TabIndicatorOffsetNode$measure$3(c0373a2, f11, null), 3);
            }
        } else {
            this.f10306s = new T.e(f11);
        }
        C0373a c0373a3 = this.f10304q;
        if (c0373a3 != null) {
            f11 = ((T.e) c0373a3.d()).f4783a;
        }
        final float f12 = f11;
        if (this.f10303p) {
            C0373a c0373a4 = this.f10305r;
            if (c0373a4 != null) {
                f10 = ((T.e) c0373a4.d()).f4783a;
            }
            jB = T.a.b(j.L(f10), j2, j.L(f10), 0, 0, 12);
        } else {
            jB = j2;
        }
        final androidx.compose.ui.layout.V vC = g3.C(jB);
        return j.S(vC.f11483a, T.a.h(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$4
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
                androidx.compose.ui.layout.U.d(u3, vC, j.L(f12), T.a.h(j2) - vC.f11484b);
            }
        });
    }
}
