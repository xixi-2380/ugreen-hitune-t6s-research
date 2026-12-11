package I7;

import G7.q;
import G7.w;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2715i;
    public final float j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f2716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f2717m;

    public g(q qVar) {
        super(qVar);
        this.f2711e = qVar.f2185t;
        this.f2712f = qVar.f2186u;
        this.f2713g = qVar.o();
        this.f2714h = qVar.p();
        this.f2715i = (qVar.f2247h0 - qVar.f2243d0) + qVar.f2245f0;
        this.j = (qVar.f2248i0 - qVar.f2244e0) + qVar.f2246g0;
        this.k = qVar.f2227M;
        this.f2716l = qVar.f2228N;
        this.f2717m = qVar.f2253o0;
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        kotlin.jvm.internal.h.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f2711e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f2712f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f2713g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f2714h));
        eventData.putDouble("translationX", PixelUtil.toDIPFromPixel(this.f2715i));
        eventData.putDouble("translationY", PixelUtil.toDIPFromPixel(this.j));
        eventData.putDouble("velocityX", PixelUtil.toDIPFromPixel(this.k));
        eventData.putDouble("velocityY", PixelUtil.toDIPFromPixel(this.f2716l));
        w wVar = this.f2717m;
        if (wVar.f2295e == -1.0d) {
            return;
        }
        eventData.putMap("stylusData", wVar.a());
    }
}
