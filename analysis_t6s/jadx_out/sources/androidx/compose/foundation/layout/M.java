package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M extends androidx.compose.ui.o implements InterfaceC0788u {
    public abstract long M0(androidx.compose.ui.layout.G g3, long j);

    public abstract boolean O0();

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.A(i3);
    }

    public int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.t(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.B(i3);
    }

    public int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return interfaceC0755l.d(i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        long jM0 = M0(g3, j2);
        if (O0()) {
            jM0 = kotlin.reflect.full.a.l(j2, jM0);
        }
        final androidx.compose.ui.layout.V vC = g3.C(jM0);
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.IntrinsicSizeModifier$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.V v3 = vC;
                long j3 = T.i.f4791b;
                if (u3.a() == LayoutDirection.Ltr || u3.b() == 0) {
                    long j9 = v3.f11486e;
                    v3.a0(ve.a.k(((int) (j3 >> 32)) + ((int) (j9 >> 32)), ((int) (j3 & 4294967295L)) + ((int) (j9 & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, null);
                } else {
                    long jK = ve.a.k((u3.b() - v3.f11483a) - ((int) (j3 >> 32)), (int) (j3 & 4294967295L));
                    long j10 = v3.f11486e;
                    v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j10 >> 32)), ((int) (jK & 4294967295L)) + ((int) (j10 & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, null);
                }
            }
        });
    }
}
