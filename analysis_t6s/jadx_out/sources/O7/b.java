package O7;

import L7.c;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Event implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p183o6.a f3903b = new p183o6.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3904a;

    public b(int i3, int i10, String str) {
        super(i3, i10);
        this.f3904a = str;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    /* JADX INFO: renamed from: getEventData */
    public final WritableMap getAccessibilityEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("tabKey", this.f3904a);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "topNativeFocusChange";
    }

    @Override // L7.c
    public final String m() {
        return "onNativeFocusChange";
    }
}
