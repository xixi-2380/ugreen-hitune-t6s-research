package I7;

import G7.i;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2709i;

    public d(i iVar) {
        super(iVar);
        this.f2705e = iVar.f2185t;
        this.f2706f = iVar.f2186u;
        this.f2707g = iVar.o();
        this.f2708h = iVar.p();
        this.f2709i = (int) (iVar.f2214T - iVar.f2213S);
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        kotlin.jvm.internal.h.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f2705e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f2706f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f2707g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f2708h));
        eventData.putInt("duration", this.f2709i);
    }
}
