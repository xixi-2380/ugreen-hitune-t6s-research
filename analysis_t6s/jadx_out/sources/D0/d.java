package D0;

import Ba.m;
import android.os.Handler;
import android.os.Looper;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f793b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f794d;

    public d(int i3) {
        switch (i3) {
            case 1:
                this.f793b = new ArrayList();
                this.c = new Handler(Looper.getMainLooper());
                this.f792a = false;
                this.f794d = new HashMap();
                break;
            default:
                this.f793b = new e();
                this.c = new LinkedHashMap();
                this.f794d = new LinkedHashSet();
                break;
        }
    }

    public static void b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                c.A(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public void a(com.ugreen.unisdk.h6magic.custom.ota.a aVar) {
        synchronized (this) {
            JL_Log.i("BtEventCbManager", "callbackEvent handler...");
            ((Handler) this.c).post(new m(this, aVar));
        }
    }

    public void c(p199pa.a aVar) {
        if (this.f792a) {
            ((HashMap) this.f794d).put("removeBluetoothEventListener", aVar);
            return;
        }
        JL_Log.i("BtEventCbManager", "removeBluetoothEventListener...");
        if (aVar != null) {
            ((ArrayList) this.f793b).remove(aVar);
        }
        ((HashMap) this.f794d).remove("removeBluetoothEventListener");
    }
}
