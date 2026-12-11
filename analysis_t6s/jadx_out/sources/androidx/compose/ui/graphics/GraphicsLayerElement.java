package androidx.compose.ui.graphics;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/graphics/X;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class GraphicsLayerElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11114b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final W f11118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11120i;
    public final long j;

    public GraphicsLayerElement(float f10, float f11, float f12, float f13, float f14, long j, W w, boolean z10, long j2, long j3) {
        this.f11113a = f10;
        this.f11114b = f11;
        this.c = f12;
        this.f11115d = f13;
        this.f11116e = f14;
        this.f11117f = j;
        this.f11118g = w;
        this.f11119h = z10;
        this.f11120i = j2;
        this.j = j3;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        final X x = new X();
        x.f11149n = this.f11113a;
        x.f11150o = this.f11114b;
        x.f11151p = this.c;
        x.f11152q = this.f11115d;
        x.f11153r = this.f11116e;
        x.f11154s = 8.0f;
        x.f11155t = this.f11117f;
        x.f11156u = this.f11118g;
        x.f11157v = this.f11119h;
        x.w = this.f11120i;
        x.x = this.j;
        x.f11158y = new Function1() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((D) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(D d10) {
                T t3 = (T) d10;
                t3.i(x.f11149n);
                t3.j(x.f11150o);
                t3.a(x.f11151p);
                x.getClass();
                x.getClass();
                t3.r(CropImageView.DEFAULT_ASPECT_RATIO);
                t3.k(x.f11152q);
                x.getClass();
                x.getClass();
                X x8 = x;
                float f10 = x8.f11153r;
                if (t3.f11138i != f10) {
                    t3.f11131a |= 1024;
                    t3.f11138i = f10;
                }
                float f11 = x8.f11154s;
                if (t3.j != f11) {
                    t3.f11131a |= 2048;
                    t3.j = f11;
                }
                t3.q(x8.f11155t);
                t3.m(x.f11156u);
                t3.e(x.f11157v);
                x.getClass();
                t3.h(null);
                t3.d(x.w);
                t3.p(x.x);
                x.getClass();
            }
        };
        return x;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        X x = (X) oVar;
        x.f11149n = this.f11113a;
        x.f11150o = this.f11114b;
        x.f11151p = this.c;
        x.f11152q = this.f11115d;
        x.f11153r = this.f11116e;
        x.f11154s = 8.0f;
        x.f11155t = this.f11117f;
        x.f11156u = this.f11118g;
        x.f11157v = this.f11119h;
        x.w = this.f11120i;
        x.x = this.j;
        androidx.compose.ui.node.Y y6 = androidx.compose.ui.node.E.y(x, 2).j;
        if (y6 != null) {
            y6.g1(x.f11158y, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GraphicsLayerElement) {
            GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
            if (Float.compare(this.f11113a, graphicsLayerElement.f11113a) == 0 && Float.compare(this.f11114b, graphicsLayerElement.f11114b) == 0 && Float.compare(this.c, graphicsLayerElement.c) == 0 && Float.compare(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(this.f11115d, graphicsLayerElement.f11115d) == 0 && Float.compare(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(this.f11116e, graphicsLayerElement.f11116e) == 0 && Float.compare(8.0f, 8.0f) == 0) {
                long j = graphicsLayerElement.f11117f;
                int i3 = c0.c;
                if (this.f11117f == j && kotlin.jvm.internal.h.b(this.f11118g, graphicsLayerElement.f11118g) && this.f11119h == graphicsLayerElement.f11119h && C0737u.c(this.f11120i, graphicsLayerElement.f11120i) && C0737u.c(this.j, graphicsLayerElement.j)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iB = d1.b(d1.b(d1.b(d1.b(d1.b(d1.b(d1.b(d1.b(d1.b(Float.hashCode(this.f11113a) * 31, this.f11114b, 31), this.c, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), this.f11115d, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), this.f11116e, 31), 8.0f, 31);
        int i3 = c0.c;
        int iE = d1.e((this.f11118g.hashCode() + d1.d(iB, 31, this.f11117f)) * 31, 961, this.f11119h);
        int i10 = C0737u.f11264g;
        return Integer.hashCode(0) + d1.d(d1.d(iE, 31, this.f11120i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f11113a);
        sb2.append(", scaleY=");
        sb2.append(this.f11114b);
        sb2.append(", alpha=");
        sb2.append(this.c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f11115d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f11116e);
        sb2.append(", cameraDistance=8.0, transformOrigin=");
        sb2.append((Object) c0.a(this.f11117f));
        sb2.append(", shape=");
        sb2.append(this.f11118g);
        sb2.append(", clip=");
        sb2.append(this.f11119h);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        d1.B(sb2, ", spotShadowColor=", this.f11120i);
        sb2.append((Object) C0737u.i(this.j));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
