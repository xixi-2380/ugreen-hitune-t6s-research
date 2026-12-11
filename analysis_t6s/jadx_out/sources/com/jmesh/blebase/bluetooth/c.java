package com.jmesh.blebase.bluetooth;

import J5.e;
import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jmesh.blebase.exception.OtherException;
import com.quick.qt.analytics.pro.az;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f23591n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L5.b f23592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I5.d f23593b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BleBluetooth$LastState f23597g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N5.b f23599i;
    public BluetoothGatt j;
    public final HashMap c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f23594d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f23595e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f23596f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23598h = false;
    public final b k = new b(this, Looper.getMainLooper(), 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f23600l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f23601m = new a(this);

    public c(N5.b bVar) {
        this.f23599i = bVar;
    }

    public final synchronized void a() {
        try {
            HashMap map = this.c;
            if (map != null) {
                map.clear();
            }
            HashMap map2 = this.f23594d;
            if (map2 != null) {
                map2.clear();
            }
            HashMap map3 = this.f23595e;
            if (map3 != null) {
                map3.clear();
            }
            HashMap map4 = this.f23596f;
            if (map4 != null) {
                map4.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        BluetoothGatt bluetoothGatt = this.j;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
    }

    public final synchronized BluetoothGatt c(N5.b bVar, L5.b bVar2, long j) {
        try {
            StringBuilder sb2 = new StringBuilder("connect device: ");
            BluetoothDevice bluetoothDevice = bVar.f3748a;
            sb2.append(bluetoothDevice != null ? bluetoothDevice.getName() : null);
            sb2.append("\nmac: ");
            sb2.append(bVar.a());
            sb2.append("\nautoConnect: false\ncurrentThread: ");
            sb2.append(Thread.currentThread().getId());
            Log.i(az.aF, sb2.toString());
            synchronized (this) {
                this.f23592a = bVar2;
            }
            return this.j;
        } catch (Throwable th) {
            throw th;
        }
        this.f23597g = BleBluetooth$LastState.CONNECT_CONNECTING;
        BluetoothDevice bluetoothDevice2 = bVar.f3748a;
        e eVar = J5.d.f2913a;
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice2.connectGatt((Application) eVar.f2916b, false, this.f23601m, 2);
        this.j = bluetoothGattConnectGatt;
        if (bluetoothGattConnectGatt != null) {
            L5.b bVar3 = this.f23592a;
            if (bVar3 != null) {
                bVar3.d();
            }
            Message messageObtainMessage = this.k.obtainMessage();
            messageObtainMessage.what = 7;
            this.k.sendMessageDelayed(messageObtainMessage, j);
        } else {
            e();
            h();
            b();
            this.f23597g = BleBluetooth$LastState.CONNECT_FAILURE;
            ((y) eVar.f2918e).D(this);
            L5.b bVar4 = this.f23592a;
            if (bVar4 != null) {
                bVar4.a(bVar, new OtherException("GATT connect exception occurred!"));
            }
        }
        return this.j;
    }

    public final synchronized void d() {
        this.f23598h = true;
        e();
    }

    public final synchronized void e() {
        BluetoothGatt bluetoothGatt = this.j;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }

    public final Integer f() {
        return Integer.valueOf(this.f23599i.f3751e);
    }

    public final I2.b g() {
        I2.b bVar = new I2.b();
        bVar.f2615d = this;
        bVar.f2613a = this.j;
        bVar.f2616e = new d(bVar, Looper.getMainLooper(), this);
        return bVar;
    }

    public final synchronized void h() {
        BluetoothGatt bluetoothGatt;
        try {
            Method method = BluetoothGatt.class.getMethod("refresh", null);
            if (method != null && (bluetoothGatt = this.j) != null) {
                Log.i(az.aF, "refreshDeviceCache, is success:  " + ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue());
            }
        } catch (Exception e10) {
            Log.i(az.aF, "exception occur while refreshing device: " + e10.getMessage());
            e10.printStackTrace();
        }
    }
}
