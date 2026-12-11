package L7;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.h;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3203b;
    public final Object c;

    public a(ReactContext reactContext, int i3) {
        h.g(reactContext, "reactContext");
        this.f3203b = reactContext;
        this.f3202a = i3;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, i3);
        if (eventDispatcherForReactTag == null) {
            throw new IllegalStateException(B.b(i3, "[RNScreens] Nullish event dispatcher for view with tag: ").toString());
        }
        this.c = eventDispatcherForReactTag;
    }

    public a(p268w0.h hVar) {
        this.f3202a = 0;
        this.c = new p268w0.c();
        this.f3203b = hVar;
    }
}
