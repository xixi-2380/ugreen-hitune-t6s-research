package androidx.compose.material3;

import androidx.compose.ui.node.InterfaceC0788u;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0555d3 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0565f3 f10136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10139q;

    @Override // androidx.compose.ui.o
    public final void G0() {
        this.f10139q = false;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        if (j.F() || !this.f10139q) {
            final float f10 = vC.f11483a;
            C0601n.k(this.f10136n.f10226b, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.SwipeToDismissAnchorsNode$measure$newAnchors$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((T0) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(T0 t3) {
                    t3.a(SwipeToDismissBoxValue.Settled, CropImageView.DEFAULT_ASPECT_RATIO);
                    if (this.this$0.f10137o) {
                        t3.a(SwipeToDismissBoxValue.StartToEnd, f10);
                    }
                    if (this.this$0.f10138p) {
                        t3.a(SwipeToDismissBoxValue.EndToStart, -f10);
                    }
                }
            }));
        }
        this.f10139q = j.F() || this.f10139q;
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SwipeToDismissAnchorsNode$measure$1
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
                float f11;
                if (j.F()) {
                    f11 = ((D1) this.f10136n.f10226b.d()).c((SwipeToDismissBoxValue) this.f10136n.f10226b.f10358h.getValue());
                } else {
                    f11 = this.f10136n.f10226b.f();
                }
                androidx.compose.ui.layout.U.d(u3, vC, p078fc.b.X(f11), 0);
            }
        });
    }
}
