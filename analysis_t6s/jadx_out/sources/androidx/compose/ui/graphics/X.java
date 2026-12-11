package androidx.compose.ui.graphics;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class X extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11149n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11150o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11151p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11152q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11153r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11154s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11155t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public W f11156u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11157v;
    public long w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Function1 f11158y;

    @Override // androidx.compose.ui.o
    public final boolean C0() {
        return false;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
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
                androidx.compose.ui.layout.U.k(u3, vC, 0, 0, this.f11158y, 4);
            }
        });
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f11149n);
        sb2.append(", scaleY=");
        sb2.append(this.f11150o);
        sb2.append(", alpha = ");
        sb2.append(this.f11151p);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f11152q);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f11153r);
        sb2.append(", cameraDistance=");
        sb2.append(this.f11154s);
        sb2.append(", transformOrigin=");
        sb2.append((Object) c0.a(this.f11155t));
        sb2.append(", shape=");
        sb2.append(this.f11156u);
        sb2.append(", clip=");
        sb2.append(this.f11157v);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        d1.B(sb2, ", spotShadowColor=", this.w);
        sb2.append((Object) C0737u.i(this.x));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
