package t6;

import Q8.j;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static b k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37734b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CopyOnWriteArrayList f37735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BluetoothAdapter f37736e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B6.a f37740i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BluetoothHeadset f37737f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BluetoothA2dp f37738g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BluetoothProfile f37739h = null;
    public final j j = new j(this, 1);

    public b(Context context) {
        this.f37733a = false;
        this.f37734b = false;
        this.f37740i = null;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.f37733a = p195p6.a.c;
        this.f37734b = p195p6.a.f37125d;
        if (applicationContext == null) {
            F6.b.k("not initialized");
            return;
        }
        if (this.f37736e == null) {
            BluetoothAdapter bluetoothAdapterT = p195p6.a.t(applicationContext);
            this.f37736e = bluetoothAdapterT;
            if (bluetoothAdapterT == null) {
                F6.b.k("Unable to obtain a BluetoothAdapter.");
                return;
            }
        }
        if (this.f37736e == null) {
            F6.b.k("mBluetoothAdapter == null");
        } else {
            this.f37740i = new B6.a(this, 21);
            IntentFilter intentFilter = new IntentFilter();
            e(2);
            e(1);
            e(4);
            A6.a.i(applicationContext, this.f37740i, intentFilter);
        }
        this.f37740i = new B6.a(this, 21);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter2.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter2.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter2.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter2.addAction("android.bluetooth.input.profile.action.CONNECTION_STATE_CHANGED");
        A6.a.i(applicationContext, this.f37740i, intentFilter2);
    }

    public static void g(Context context) {
        if (k == null) {
            synchronized (b.class) {
                try {
                    if (k == null) {
                        k = new b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f37735d == null) {
            this.f37735d = new CopyOnWriteArrayList();
        }
        if (!this.f37735d.contains(aVar)) {
            this.f37735d.add(aVar);
        }
        F6.b.j("mManagerCallbacks.size=" + this.f37735d.size(), this.f37734b);
    }

    public final boolean b(String str) {
        BluetoothDevice bluetoothDeviceF = f(str);
        if (bluetoothDeviceF == null) {
            F6.b.k("can't find remote device.");
            return false;
        }
        if (this.f37738g == null) {
            F6.b.k("A2DP not initialized");
            e(2);
            return false;
        }
        BluetoothAdapter bluetoothAdapter = this.f37736e;
        if (bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled()) {
            F0.a.a0(this.f37738g, bluetoothDeviceF);
            return F0.a.o(this.f37738g, bluetoothDeviceF);
        }
        F6.b.k("BT not enabled");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final int c(int i3, BluetoothDevice bluetoothDevice) {
        BluetoothProfile bluetoothProfile;
        BluetoothAdapter bluetoothAdapter = this.f37736e;
        if (!(bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled())) {
            F6.b.d("BT not enabled");
            return -1;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 4) {
                }
                return 0;
            }
            bluetoothProfile = this.f37739h;
            if (bluetoothProfile != null) {
                return Build.VERSION.SDK_INT >= 28 ? F0.a.E(bluetoothProfile, "android.bluetooth.BluetoothHidHost", bluetoothDevice) : F0.a.E(bluetoothProfile, "android.bluetooth.BluetoothInputDevice", bluetoothDevice);
            }
            F6.b.d("HID_HOST profile not connected");
            e(4);
            return 0;
        }
        BluetoothHeadset bluetoothHeadset = this.f37737f;
        if (bluetoothHeadset != null) {
            return bluetoothHeadset.getConnectionState(bluetoothDevice);
        }
        F6.b.d("HEADSET profile not connected");
        e(1);
        BluetoothA2dp bluetoothA2dp = this.f37738g;
        if (bluetoothA2dp != null) {
            return bluetoothA2dp.getConnectionState(bluetoothDevice);
        }
        F6.b.d("A2DP profile not connected");
        e(2);
        bluetoothProfile = this.f37739h;
        if (bluetoothProfile != null) {
            if (Build.VERSION.SDK_INT >= 28) {
            }
        }
        F6.b.d("HID_HOST profile not connected");
        e(4);
        return 0;
    }

    public final int d(int i3, String str) {
        return c(i3, f(str));
    }

    public final void e(int i3) {
        try {
            if (!this.f37736e.getProfileProxy(this.c, this.j, i3)) {
                Locale locale = Locale.US;
                F6.b.k("getProfileProxy " + i3 + " failed");
                return;
            }
            if (this.f37734b) {
                Locale locale2 = Locale.US;
                F6.b.i("getProfileProxy " + i3 + " success");
            }
        } catch (Exception e10) {
            Locale locale3 = Locale.US;
            F6.b.k("getProfileProxy " + i3 + " exception: " + e10.toString());
        }
    }

    public final BluetoothDevice f(String str) {
        BluetoothAdapter bluetoothAdapter = this.f37736e;
        if (bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled()) {
            return bluetoothAdapter.getRemoteDevice(str);
        }
        F6.b.k("BT not enabled");
        return null;
    }
}
