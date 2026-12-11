package H7;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.core.util.e f2483d = new androidx.core.util.e(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I7.b f2484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f2485b;
    public boolean c;

    @Override // com.facebook.react.uimanager.events.Event
    public final boolean canCoalesce() {
        return true;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return this.f2485b;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        I7.b bVar = this.f2484a;
        kotlin.jvm.internal.h.d(bVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        bVar.a(writableMapCreateMap);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return this.c ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final void onDispose() {
        this.f2484a = null;
        f2483d.release(this);
    }
}
