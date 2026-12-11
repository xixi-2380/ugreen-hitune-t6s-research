package H7;

import B4.C0165e;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.events.Event;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.ReanimatedModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements G7.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReactApplicationContext f2486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0165e f2487b = new C0165e(2, false);

    public e(ReactApplicationContext reactApplicationContext) {
        this.f2486a = reactApplicationContext;
    }

    public final void a(String str, WritableMap writableMap) {
        JavaScriptModule jSModule = this.f2486a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule).emit(str, writableMap);
    }

    public final void b(Event event) {
        NodesManager nodesManager;
        C0165e c0165e = this.f2487b;
        if (((ReanimatedModule) c0165e.f234b) == null) {
            c0165e.f234b = (ReanimatedModule) this.f2486a.getNativeModule(ReanimatedModule.class);
        }
        ReanimatedModule reanimatedModule = (ReanimatedModule) c0165e.f234b;
        if (reanimatedModule == null || (nodesManager = reanimatedModule.getNodesManager()) == null) {
            return;
        }
        nodesManager.onEventDispatch(event);
    }
}
