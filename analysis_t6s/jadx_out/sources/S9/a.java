package S9;

import com.ugreen.iot.adapter.C1541e;
import com.ugreen.rnmodule.ear.controller.c;
import com.ugreen.rnmodule.ear.controller.j;
import com.ugreen.rnmodule.ear.controller.k;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f4692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f4693b;
    public volatile j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile k f4694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.ugreen.iot.utils.j f4695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile k f4696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile k f4697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile c f4698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile C1541e f4699i;
    public Map k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4700l;
    public BluetoothConnectionState j = BluetoothConnectionState.DISCONNECTED;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4701m = "";

    public final BluetoothConnectionState a(String mac) {
        h.g(mac, "mac");
        return !mac.equals(this.f4692a) ? BluetoothConnectionState.DISCONNECTED : this.j;
    }

    public final void b(String mac, BluetoothConnectionState state) {
        h.g(mac, "mac");
        h.g(state, "state");
        if (mac.equals(this.f4692a)) {
            this.j = state;
        }
    }
}
