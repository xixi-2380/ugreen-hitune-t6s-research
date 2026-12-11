package I7;

import G7.r;
import G7.t;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2718e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f2722i;

    public h(r rVar) {
        super(rVar);
        this.f2719f = rVar.f2254M;
        this.f2720g = rVar.f2256O;
        this.f2721h = rVar.f2257P;
        this.f2722i = rVar.f2255N;
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        switch (this.f2718e) {
            case 0:
                kotlin.jvm.internal.h.g(eventData, "eventData");
                super.a(eventData);
                eventData.putDouble("scale", this.f2719f);
                eventData.putDouble("focalX", PixelUtil.toDIPFromPixel(this.f2720g));
                eventData.putDouble("focalY", PixelUtil.toDIPFromPixel(this.f2721h));
                eventData.putDouble("velocity", this.f2722i);
                break;
            default:
                kotlin.jvm.internal.h.g(eventData, "eventData");
                super.a(eventData);
                eventData.putDouble("rotation", this.f2719f);
                eventData.putDouble("anchorX", PixelUtil.toDIPFromPixel(this.f2720g));
                eventData.putDouble("anchorY", PixelUtil.toDIPFromPixel(this.f2721h));
                eventData.putDouble("velocity", this.f2722i);
                break;
        }
    }

    public h(t tVar) {
        super(tVar);
        this.f2719f = tVar.f2271N;
        this.f2720g = tVar.f2273P;
        this.f2721h = tVar.f2274Q;
        this.f2722i = tVar.f2272O;
    }
}
