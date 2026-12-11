package I7;

import G7.o;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2710e;

    public f(o oVar) {
        super(oVar);
        this.f2710e = oVar.f2176i;
    }

    @Override // I7.b
    public final void a(WritableMap eventData) {
        kotlin.jvm.internal.h.g(eventData, "eventData");
        super.a(eventData);
        eventData.putBoolean("pointerInside", this.f2710e);
    }
}
