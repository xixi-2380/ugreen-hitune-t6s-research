package I7;

import G7.w;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f2704i;

    public c(G7.h hVar) {
        super(hVar);
        this.f2700e = hVar.f2185t;
        this.f2701f = hVar.f2186u;
        this.f2702g = hVar.o();
        this.f2703h = hVar.p();
        this.f2704i = hVar.f2206O;
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        kotlin.jvm.internal.h.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f2700e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f2701f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f2702g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f2703h));
        w wVar = this.f2704i;
        if (wVar.f2295e == -1.0d) {
            return;
        }
        eventData.putMap("stylusData", wVar.a());
    }
}
