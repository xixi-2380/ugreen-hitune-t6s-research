package t6;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d f37742e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37744b;
    public CopyOnWriteArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BluetoothAdapter f37745d;

    public d(Context context) {
        this.f37743a = false;
        this.f37744b = false;
        Context applicationContext = context.getApplicationContext();
        this.f37743a = p195p6.a.c;
        this.f37744b = p195p6.a.f37125d;
        if (applicationContext == null) {
            F6.b.k("not initialized");
            return;
        }
        if (this.f37745d == null) {
            BluetoothAdapter bluetoothAdapterT = p195p6.a.t(applicationContext);
            this.f37745d = bluetoothAdapterT;
            if (bluetoothAdapterT == null) {
                F6.b.k("Unable to obtain a BluetoothAdapter.");
                return;
            }
        }
        if (this.f37745d == null) {
            F6.b.k("mBluetoothAdapter == null");
            return;
        }
        B6.a aVar = new B6.a(this, 22);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.BLE_ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.adapter.action.BLE_ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
        A6.a.i(applicationContext, aVar, intentFilter);
    }

    public static void b(Context context) {
        if (f37742e == null) {
            synchronized (d.class) {
                try {
                    if (f37742e == null) {
                        f37742e = new d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void a(e eVar) {
        if (this.c == null) {
            this.c = new CopyOnWriteArrayList();
        }
        if (this.c.contains(eVar)) {
            return;
        }
        this.c.add(eVar);
    }
}
