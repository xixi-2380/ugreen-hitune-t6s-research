package p220r6;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import p195p6.a;
import t6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f37507p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37509b;
    public final BluetoothManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BluetoothAdapter f37510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f37511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f37512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f37513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f37514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f37515i;
    public volatile boolean k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f37518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f37519o;
    public final Object j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f37516l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f37517m = new Object();

    static {
        UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    }

    public b(Context context) {
        this.f37508a = false;
        this.f37509b = false;
        com.realsil.sdk.core.bluetooth.connection.b bVar = new com.realsil.sdk.core.bluetooth.connection.b(this, 2);
        this.f37518n = context;
        this.f37512f = new HashMap();
        this.f37514h = new HashMap();
        this.f37513g = new HashMap();
        this.f37511e = new CopyOnWriteArrayList();
        boolean z10 = a.c;
        this.f37508a = z10;
        boolean z11 = a.f37125d;
        this.f37509b = z11;
        if (this.c == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
            this.c = bluetoothManager;
            if (bluetoothManager == null) {
                F6.b.k("BLUETOOTH_SERVICE not supported.");
                return;
            }
        }
        if (this.f37510d == null) {
            BluetoothAdapter bluetoothAdapterT = a.t(context);
            this.f37510d = bluetoothAdapterT;
            if (bluetoothAdapterT == null) {
                F6.b.k("BluetoothAdapter is not supported");
                return;
            }
        }
        d dVar = d.f37742e;
        this.f37519o = dVar;
        if (dVar == null) {
            d.b(context);
            this.f37519o = d.f37742e;
        }
        d dVar2 = this.f37519o;
        if (dVar2 != null) {
            dVar2.a(bVar);
        } else {
            F6.b.l("RtkBluetoothManager not initialized", z10);
        }
        F6.b.j("initialize BluetoothGattClientManager success", z11);
    }

    public final void a(String str, BluetoothGatt bluetoothGatt, int i3, int i10) {
        List list = (List) this.f37513g.get(str);
        if (list == null || list.isEmpty()) {
            F6.b.j("dispatchConnectionStateChanged.no callback registered for " + str, false);
            return;
        }
        Locale locale = Locale.US;
        F6.b.j("dispatchConnectionStateChanged " + list.size() + " for " + str, false);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).d(bluetoothGatt, i3, i10);
        }
    }

    public final synchronized void b(String str, boolean z10) {
        if (p078fc.b.I(str)) {
            F6.b.e("Invalid address", this.f37509b);
            return;
        }
        BluetoothGatt bluetoothGattF = f(str);
        if (bluetoothGattF != null) {
            if (z10) {
                if (this.f37509b) {
                    F6.b.i("closeGatt for ".concat(p058e3.a.j(str)));
                }
                bluetoothGattF.close();
            }
            this.f37512f.remove(str);
        }
        if (this.f37513g != null) {
            if (this.f37509b) {
                F6.b.i("clean callback for ".concat(p058e3.a.j(str)));
            }
            this.f37513g.remove(str);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f37511e;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(str);
        }
    }

    public final boolean c(String str, int i3, com.realsil.sdk.core.bluetooth.connection.le.a aVar) {
        return Build.VERSION.SDK_INT >= 26 ? d(str, i3, aVar) : d(str, i3, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean d(String str, int i3, com.realsil.sdk.core.bluetooth.connection.le.a aVar) {
        BluetoothGatt bluetoothGattConnectGatt;
        BluetoothGatt bluetoothGattF;
        boolean z10 = this.f37509b;
        HashMap map = this.f37514h;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f37511e;
        boolean z11 = this.f37508a;
        if (str == null) {
            F6.b.k("unspecified address.");
            return false;
        }
        BluetoothAdapter bluetoothAdapter = this.f37510d;
        BluetoothDevice remoteDevice = null;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            F6.b.k("BT not enabled");
        } else {
            try {
                remoteDevice = this.f37510d.getRemoteDevice(str);
            } catch (Exception unused) {
            }
        }
        BluetoothDevice bluetoothDevice = remoteDevice;
        if (bluetoothDevice == null) {
            F6.b.k("Device not found.  Unable to connect.");
            return false;
        }
        if (!copyOnWriteArrayList.contains(str) || (bluetoothGattF = f(str)) == null) {
            if (z11) {
                F6.b.i("create connection to ".concat(p058e3.a.j(str)));
            }
            j(str, aVar);
            map.put(str, 1);
            if (Build.VERSION.SDK_INT >= 26) {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.f37518n, false, new a(this), i3, 1);
            } else {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.f37518n, false, new a(this), i3);
            }
            if (bluetoothGattConnectGatt == null) {
                F6.b.l("unable to connect gatt.", z11);
                map.put(str, 0);
                synchronized (this) {
                    b(str, true);
                }
                return false;
            }
            this.f37512f.put(str, bluetoothGattConnectGatt);
            if (!copyOnWriteArrayList.contains(str)) {
                copyOnWriteArrayList.add(str);
            }
        } else if (g(str)) {
            if (z10) {
                F6.b.i(p058e3.a.j(str).concat(" already connected"));
            }
            j(str, aVar);
            if (aVar != null) {
                aVar.d(bluetoothGattF, 0, 2);
            }
        } else {
            F6.b.e("clean old connection cache.", z11);
            synchronized (this) {
                b(str, true);
            }
            if (z11) {
                F6.b.i("create connection to ".concat(p058e3.a.j(str)));
            }
            j(str, aVar);
            map.put(str, 1);
            if (Build.VERSION.SDK_INT >= 26) {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.f37518n, false, new a(this), i3, 1);
            } else {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.f37518n, false, new a(this), i3);
            }
            if (bluetoothGattConnectGatt == null) {
                F6.b.l("unable to connect gatt.", z11);
                map.put(str, 0);
                synchronized (this) {
                    b(str, true);
                    return false;
                }
            }
            this.f37512f.put(str, bluetoothGattConnectGatt);
            if (!copyOnWriteArrayList.contains(str)) {
                copyOnWriteArrayList.add(str);
            }
        }
        return true;
    }

    public final void e(String str) {
        BluetoothGatt bluetoothGattF = f(str);
        if (bluetoothGattF == null) {
            return;
        }
        boolean zG = g(str);
        boolean z10 = this.f37508a;
        if (!zG) {
            if (z10) {
                F6.b.i("connection already disconnected : ".concat(p058e3.a.j(str)));
            }
            a(str, bluetoothGattF, 0, 0);
            return;
        }
        if (z10) {
            F6.b.i("disconnect : ".concat(p058e3.a.j(str)));
        }
        bluetoothGattF.disconnect();
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e10) {
            F6.b.l(e10.toString(), this.f37509b);
        }
    }

    public final BluetoothGatt f(String str) {
        return (BluetoothGatt) this.f37512f.get(str);
    }

    public final boolean g(String str) {
        Integer num = (Integer) this.f37514h.get(str);
        return num != null && num.intValue() == 2;
    }

    public final synchronized boolean h(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f37510d == null) {
            F6.b.k("BluetoothAdapter not initialized");
            return false;
        }
        return bluetoothGatt.readCharacteristic(bluetoothGattCharacteristic);
    }

    public final synchronized boolean i(String str, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGatt bluetoothGattF = f(str);
        if (bluetoothGattF == null) {
            F6.b.k("readCharacteristic failed, unspecified address.");
            return false;
        }
        if (this.f37509b) {
            F6.b.i("readCharacteristic(" + p058e3.a.j(str) + ", " + bluetoothGattCharacteristic.getUuid().toString() + ")");
        }
        return h(bluetoothGattF, bluetoothGattCharacteristic);
    }

    public final synchronized void j(String str, com.realsil.sdk.core.bluetooth.connection.le.a aVar) {
        HashMap map = this.f37513g;
        List list = map != null ? (List) map.get(str) : null;
        if (list == null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(aVar);
            this.f37513g.put(str, copyOnWriteArrayList);
        } else {
            if (list.contains(aVar)) {
                return;
            }
            list.add(aVar);
            if (this.f37509b) {
                F6.b.i("append callback for ".concat(p058e3.a.j(str)));
            }
            this.f37513g.put(str, list);
        }
    }

    public final synchronized void k(String str, com.realsil.sdk.core.bluetooth.connection.le.a aVar) {
        HashMap map = this.f37513g;
        List list = map != null ? (List) map.get(str) : null;
        if (list == null) {
            if (this.f37509b) {
                F6.b.i("callback not registered, addr= ".concat(p058e3.a.j(str)));
            }
        } else if (list.contains(aVar)) {
            list.remove(aVar);
            if (this.f37508a) {
                F6.b.i("remove callback for ".concat(p058e3.a.j(str)));
            }
            this.f37513g.put(str, list);
        }
    }

    public final synchronized boolean l(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (this.f37510d == null) {
            F6.b.k("BluetoothAdapter not initialized");
            return false;
        }
        return p254u6.a.c(bluetoothGatt, bluetoothGattCharacteristic, bArr);
    }

    public final synchronized boolean m(String str, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (!g(str)) {
            F6.b.l("connection already disconnected", this.f37508a);
            return false;
        }
        BluetoothGatt bluetoothGattF = f(str);
        if (bluetoothGattF == null) {
            return false;
        }
        return l(bluetoothGattF, bluetoothGattCharacteristic, bArr);
    }

    public final boolean n(String str, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        synchronized (this.f37516l) {
            this.k = false;
        }
        if (!m(str, bluetoothGattCharacteristic, bArr)) {
            return false;
        }
        synchronized (this.f37516l) {
            if (!this.k) {
                try {
                    this.f37516l.wait(3000L);
                } catch (InterruptedException unused) {
                }
                if (!this.k && this.f37509b) {
                    Locale locale = Locale.US;
                    F6.b.i("writeCharacteristic(" + bluetoothGattCharacteristic.getInstanceId() + ") timeout(3000 ms)");
                }
            }
        }
        return true;
    }
}
