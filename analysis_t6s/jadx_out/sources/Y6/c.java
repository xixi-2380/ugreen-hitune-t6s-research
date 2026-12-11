package Y6;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.jieli.jl_rcsp.BuildConfig;
import com.realsil.sdk.dfu.exception.ConnectionException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f6292A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f6293B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Object f6294C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6296b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t6.c f6298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BluetoothGatt f6299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BluetoothGattCharacteristic f6300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BluetoothGattCharacteristic f6301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BluetoothGattService f6302i;
    public BluetoothGattCharacteristic j;
    public BluetoothGattCharacteristic k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BluetoothGattCharacteristic f6303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f6304m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f6305n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final BluetoothGattService f6306o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public BluetoothGattCharacteristic f6307p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f6308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Z6.k f6309r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f6310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f6311t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final P f6312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f6313v;
    public Ba.c w;
    public final b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f6314y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6315z;

    public c(a aVar, P p3) {
        int i3 = aVar.f6286a;
        p095h3.c cVar = (p095h3.c) aVar.f6287b;
        String str = (String) aVar.c;
        BluetoothGattService bluetoothGattService = (BluetoothGattService) aVar.f6288d;
        BluetoothGattService bluetoothGattService2 = (BluetoothGattService) aVar.f6289e;
        this.f6295a = true;
        this.f6296b = true;
        this.c = false;
        this.f6310s = new ArrayList();
        this.f6313v = 1;
        b bVar = new b(this, 0);
        this.x = bVar;
        this.f6314y = new Object();
        this.f6315z = true;
        this.f6292A = 0;
        this.f6293B = false;
        this.f6294C = new Object();
        boolean z10 = p000a.a.f6897a;
        this.f6296b = z10;
        this.f6295a = z10;
        boolean z11 = p000a.a.f6898b;
        this.c = z11;
        this.f6297d = i3;
        this.f6311t = str;
        t6.c cVar2 = t6.c.f37741q;
        this.f6298e = cVar2;
        BluetoothGatt bluetoothGattF = cVar2.f(str);
        this.f6299f = bluetoothGattF;
        this.f6302i = bluetoothGattService;
        this.f6306o = bluetoothGattService2;
        this.f6312u = p3;
        this.f6310s = new ArrayList();
        this.f6308q = new ArrayList();
        this.f6304m = new ArrayList();
        this.f6305n = new ArrayList();
        if (cVar != null) {
            this.f6313v = 1;
        } else {
            this.f6313v = 1;
        }
        if (bluetoothGattF != null) {
            BluetoothGattService service = bluetoothGattF.getService(d.f6316a);
            if (service == null) {
                F6.b.j("BATTERY_SERVICE not found", z11);
            } else {
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(d.f6317b);
                this.f6300g = characteristic;
                if (characteristic == null) {
                    F6.b.j("BAS_READ_CHARACTERITIC not found", z11);
                }
            }
            UUID uuid = i.f6344a;
            BluetoothGattService service2 = bluetoothGattF.getService(uuid);
            if (service2 == null) {
                F6.b.j("DEVICE_INFORMATION_SERVICE not found", z10);
            } else {
                F6.b.e("find DEVICE_INFORMATION_SERVICE: " + uuid.toString(), false);
                UUID uuid2 = i.f6345b;
                BluetoothGattCharacteristic characteristic2 = service2.getCharacteristic(uuid2);
                this.f6301h = characteristic2;
                if (characteristic2 == null) {
                    F6.b.e("DIS_PNP_ID_CHARACTERISTIC not found", z11);
                } else {
                    F6.b.e("find DIS_PNP_ID_CHARACTERISTIC: " + uuid2.toString(), false);
                }
            }
        }
        j();
        i();
        t6.c.f37741q.j(str, bVar);
    }

    public final void a() {
        Ba.c cVar = this.w;
        if (cVar != null) {
            cVar.interrupt();
            this.w = null;
        }
        this.f6292A = 0;
        t6.c.f37741q.k(this.f6311t, this.x);
    }

    public abstract void c(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3);

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public final void d(byte[] bArr) {
        short s10;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        if (this.f6313v == 1) {
            if (bArr.length > 0) {
                s10 = byteBufferWrap.get();
            } else {
                s10 = 0;
            }
        } else if (bArr.length >= 2) {
            s10 = byteBufferWrap.getShort();
        } else if (bArr.length > 0) {
            s10 = byteBufferWrap.get();
        } else {
            s10 = 0;
        }
        F6.b.j("current battery: " + ((int) s10), this.f6296b);
        Z6.k kVarG = g();
        kVarG.f6772d = true;
        kVarG.f6774e = s10;
    }

    public final boolean e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        int properties = bluetoothGattCharacteristic.getProperties();
        if ((properties & 16) == 0) {
            F6.b.k("check properties failed: " + properties);
            this.f6315z = false;
            return false;
        }
        if (this.f6295a) {
            F6.b.i("setCharacteristicNotification() - uuid: " + bluetoothGattCharacteristic.getUuid() + " enabled: true");
        } else {
            F6.b.i("setCharacteristicNotification()  enabled: true");
        }
        bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(m.f6354b);
        if (descriptor != null) {
            boolean z10 = descriptor.getValue() != null && descriptor.getValue().length == 2 && descriptor.getValue()[0] > 0 && descriptor.getValue()[1] == 0;
            AbstractC1141j.B("current cccd state: ", z10, this.c);
            if (z10) {
                this.f6315z = true;
                F6.b.k("cccd already enabled");
                return true;
            }
            if (p254u6.a.d(bluetoothGatt, descriptor, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)) {
                synchronized (this.f6314y) {
                    F6.b.j("wait write Characteristic Notification 15000ms", false);
                    try {
                        this.f6315z = false;
                        this.f6314y.wait(30000L);
                    } catch (InterruptedException unused) {
                    }
                }
                return this.f6315z;
            }
        }
        return false;
    }

    public final boolean f(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f6299f == null) {
            F6.b.k("mBluetoothGatt is null maybe disconnected just now");
            return false;
        }
        if (bluetoothGattCharacteristic == null) {
            F6.b.k("characteristic can not be null");
            return false;
        }
        if (this.f6295a) {
            Locale locale = Locale.US;
            F6.b.i("readCharacteristic:(" + bluetoothGattCharacteristic.getInstanceId() + ") " + bluetoothGattCharacteristic.getUuid().toString());
        }
        this.f6293B = false;
        t6.c cVar = this.f6298e;
        String str = this.f6311t;
        synchronized (cVar.j) {
            cVar.f37515i = false;
        }
        if (!cVar.i(str, bluetoothGattCharacteristic)) {
            F6.b.k("readCharacteristic failed");
            return false;
        }
        synchronized (cVar.j) {
            if (!cVar.f37515i) {
                try {
                    cVar.j.wait(3000L);
                } catch (InterruptedException unused) {
                }
                if (!cVar.f37515i && cVar.f37509b) {
                    Locale locale2 = Locale.US;
                    F6.b.i("readCharacteristic timeout(3000 ms)");
                }
            }
        }
        m();
        return this.f6292A != 2;
    }

    public final Z6.k g() {
        if (this.f6309r == null) {
            this.f6309r = new Z6.k(this.f6297d);
        }
        return this.f6309r;
    }

    public final void h(int i3) {
        F6.b.d(String.format("syncState: 0x%04X >> 0x%04X", Integer.valueOf(this.f6292A), Integer.valueOf(i3)));
        this.f6292A = i3;
        P p3 = this.f6312u;
        if (p3 == null) {
            F6.b.j("no callback registered", this.c);
            return;
        }
        p127j7.b bVar = (p127j7.b) p3.f20693b;
        if (i3 != 1) {
            if (i3 == 2) {
                if (!bVar.f()) {
                    int i10 = bVar.f33486i;
                    if ((i10 & 2048) != 2048) {
                        F6.b.d(String.format("ignore, is not in preparing state: 0x%04X", Integer.valueOf(i10)));
                        return;
                    }
                }
                ConnectionException connectionException = new ConnectionException(5);
                bVar.d();
                int errType = connectionException.getErrType();
                int errCode = connectionException.getErrCode();
                F6.b.i(String.format("onError: 0x%04X", Integer.valueOf(errCode)));
                p127j7.a aVar = new p127j7.a();
                aVar.f33466a = errType;
                aVar.f33467b = errCode;
                Ba.b bVar2 = bVar.f33490o;
                bVar2.sendMessage(bVar2.obtainMessage(2, aVar));
                return;
            }
            return;
        }
        if (bVar.f()) {
            bVar.h(BuildConfig.VERSION_CODE);
            return;
        }
        int i11 = bVar.f33486i;
        if ((i11 & 2048) != 2048) {
            F6.b.j(String.format("ignore, is not in preparing or back connect state: 0x%04X", Integer.valueOf(i11)), bVar.f33480b);
            return;
        }
        Z6.g gVar = bVar.f33488m;
        if (gVar == null || !gVar.f6696P) {
            bVar.h(2063);
            return;
        }
        bVar.h(2077);
        bVar.e();
        if (bVar.f33487l != null) {
            bVar.h(2063);
        } else {
            F6.b.d("cacheDeviceInfo has already been clean");
            bVar.h(2061);
        }
    }

    public void i() {
        boolean z10 = this.c;
        BluetoothGattService bluetoothGattService = this.f6306o;
        if (bluetoothGattService == null) {
            this.f6307p = null;
            F6.b.j("not find DFU_SERVICE_UUID = " + h.f6342a, z10);
            return;
        }
        F6.b.j("find DFU_SERVICE_UUID = " + bluetoothGattService.getUuid(), z10);
        UUID uuid = h.c;
        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(uuid);
        this.f6307p = characteristic;
        if (characteristic == null) {
            F6.b.j("not found DFU_CONTROL_POINT_CHARACTERISTIC: " + uuid, z10);
        } else {
            if (z10) {
                F6.b.i("find DFU_CONTROL_POINT_CHARACTERISTIC: " + uuid);
            }
            this.f6307p.setWriteType(2);
        }
    }

    public boolean j() {
        boolean z10 = this.f6296b;
        BluetoothGattService bluetoothGattService = this.f6302i;
        if (bluetoothGattService == null) {
            F6.b.l("mOtaService is null", z10);
            return false;
        }
        UUID uuid = m.c;
        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(uuid);
        this.j = characteristic;
        if (characteristic != null) {
            F6.b.j("find OTA_CONTROL_ENTER_OTA_MODE_CHARACTERISTIC = " + uuid, false);
        } else if (z10) {
            F6.b.d("OTA_CONTROL_ENTER_OTA_MODE_CHARACTERISTIC not found");
        }
        BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(m.f6355d);
        this.f6303l = characteristic2;
        if (characteristic2 == null) {
            F6.b.e("OTA_DEVICE_MAC_CHARACTERISTIC_UUID not found", z10);
        }
        BluetoothGattCharacteristic characteristic3 = bluetoothGattService.getCharacteristic(m.f6356e);
        this.k = characteristic3;
        if (characteristic3 != null || !z10) {
            return true;
        }
        F6.b.d("OTA_DEVICE_INFO_CHARACTERISTIC_UUID not found");
        return true;
    }

    public abstract void k();

    public final void l() {
        synchronized (this.f6294C) {
            this.f6293B = true;
            this.f6294C.notifyAll();
        }
    }

    public final void m() {
        synchronized (this.f6294C) {
            try {
                if (!this.f6293B) {
                    this.f6294C.wait(6000L);
                }
            } catch (InterruptedException e10) {
                F6.b.e("wait sync data interrupted: " + e10.toString(), this.f6296b);
            }
        }
    }

    public void b(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
    }
}
