package I7;

import G7.x;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2692e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2696i;

    public a(G7.b bVar) {
        super(bVar);
        this.f2693f = bVar.f2185t;
        this.f2694g = bVar.f2186u;
        this.f2695h = bVar.o();
        this.f2696i = bVar.p();
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        switch (this.f2692e) {
            case 0:
                kotlin.jvm.internal.h.g(eventData, "eventData");
                super.a(eventData);
                eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f2693f));
                eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f2694g));
                eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f2695h));
                eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f2696i));
                break;
            default:
                kotlin.jvm.internal.h.g(eventData, "eventData");
                super.a(eventData);
                eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f2693f));
                eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f2694g));
                eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f2695h));
                eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f2696i));
                break;
        }
    }

    public a(x xVar) {
        super(xVar);
        this.f2693f = xVar.f2185t;
        this.f2694g = xVar.f2186u;
        this.f2695h = xVar.o();
        this.f2696i = xVar.p();
    }
}
