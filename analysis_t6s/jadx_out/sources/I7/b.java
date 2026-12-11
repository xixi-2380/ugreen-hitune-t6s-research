package I7;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2698b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2699d;

    public b(G7.e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        this.f2697a = handler.f2188y;
        this.f2698b = handler.f2171d;
        this.c = handler.f2173f;
        this.f2699d = handler.f2163D;
    }

    public void a(WritableMap eventData) {
        kotlin.jvm.internal.h.g(eventData, "eventData");
        eventData.putInt("numberOfPointers", this.f2697a);
        eventData.putInt("handlerTag", this.f2698b);
        eventData.putInt("state", this.c);
        eventData.putInt("pointerType", this.f2699d);
    }
}
