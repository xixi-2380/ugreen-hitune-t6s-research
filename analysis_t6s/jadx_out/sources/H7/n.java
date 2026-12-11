package H7;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.core.util.e f2501d = new androidx.core.util.e(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I7.b f2502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2503b;
    public int c;

    @Override // com.facebook.react.uimanager.events.Event
    public final boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        I7.b bVar = this.f2502a;
        kotlin.jvm.internal.h.d(bVar);
        return f.b(bVar, this.f2503b, this.c);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "onGestureHandlerStateChange";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final void onDispose() {
        this.f2502a = null;
        this.f2503b = 0;
        this.c = 0;
        f2501d.release(this);
    }
}
