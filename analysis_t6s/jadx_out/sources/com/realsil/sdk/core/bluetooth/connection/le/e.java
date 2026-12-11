package com.realsil.sdk.core.bluetooth.connection.le;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.Build;
import com.realsil.sdk.bbpro.core.gatt.GattLayer;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends BluetoothGattClient {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f25835t = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ThreadPoolExecutor f25836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f25839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Runnable f25840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f25841s;

    public e(b bVar) {
        this.k = false;
        this.f25831l = 0;
        this.f25832m = false;
        this.f25837o = false;
        this.f25838p = false;
        this.f25839q = false;
        GattLayer gattLayer = (GattLayer) this;
        this.f25840r = new c(gattLayer);
        this.f25841s = new d(gattLayer);
        this.mContext = null;
        this.mCallback = bVar;
        c();
        this.f25836n = new ThreadPoolExecutor(10, 10, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());
    }

    public static boolean d(e eVar) {
        eVar.f25838p = false;
        eVar.f25831l = 1;
        F6.b.j("establishConnection.connectionEstablished=" + eVar.f25838p, eVar.DBG);
        t6.c cVar = eVar.mGlobalGatt;
        String str = eVar.mDeviceAddress;
        eVar.mGattConnParams.getClass();
        boolean zC = cVar.c(str, 2, eVar.f25841s);
        if (zC) {
            if (!eVar.f25838p || eVar.mBluetoothGatt == null) {
                eVar.a(30000L);
                if (!eVar.f25838p) {
                    zC = false;
                }
            }
            eVar.f25838p = eVar.isConnected();
            F6.b.j("connectionEstablished=" + eVar.f25838p, eVar.DBG);
        } else {
            F6.b.k("establish connection failed");
        }
        eVar.f25831l = 0;
        return zC;
    }

    public static void f(e eVar) {
        eVar.f25837o = true;
        if (eVar.isConnected()) {
            eVar.disconnect();
            F6.b.j("disconnectAndCheckState.wait connection disconnect", eVar.TVDBG);
            eVar.a(OkHttpUtils.DEFAULT_MILLISECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public static int g(e eVar) {
        int i3;
        if (eVar.mBluetoothGatt == null) {
            F6.b.j("device disconnected", eVar.DBG);
            return 9;
        }
        F6.b.j("discoverServices ...", eVar.DBG);
        eVar.f25831l = 2;
        if (!eVar.mBluetoothGatt.discoverServices()) {
            F6.b.k("discoverServices failed");
            i3 = 3;
        } else if (eVar.f25832m) {
            i3 = 0;
        } else {
            eVar.a(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
            if (eVar.f25832m) {
                i3 = 0;
            } else {
                F6.b.k("discover Services timeout");
                i3 = 4;
            }
        }
        eVar.f25831l = 0;
        return i3;
    }

    public static void h(e eVar) {
        BluetoothGatt bluetoothGatt = eVar.mBluetoothGatt;
        if (bluetoothGatt == null) {
            F6.b.j("device disconnected", eVar.DBG);
            return;
        }
        eVar.f25839q = false;
        eVar.f25831l = 3;
        if (!bluetoothGatt.requestMtu(256)) {
            F6.b.k("requestMtu failed");
        } else if (!eVar.f25839q) {
            eVar.a(OkHttpUtils.DEFAULT_MILLISECONDS);
            if (!eVar.f25839q) {
                F6.b.k("requestMtu timeout");
            }
        }
        eVar.f25831l = 0;
    }

    public static void i(e eVar) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (eVar.mBluetoothGatt == null) {
            F6.b.j("device disconnected", eVar.DBG);
            return;
        }
        eVar.f25831l = 5;
        F6.b.j("readPhy...", eVar.DBG);
        eVar.mBluetoothGatt.readPhy();
        if (eVar.f25831l == 5) {
            eVar.a(OkHttpUtils.DEFAULT_MILLISECONDS);
        }
    }

    public void closeGatt() {
        if (isConnected()) {
            disconnect();
        }
        this.mGlobalGatt.b(this.mDeviceAddress, true);
    }

    public boolean connect(g gVar) {
        if (gVar == null) {
            F6.b.k("connectParams can not be null");
            return false;
        }
        String str = gVar.f25843a;
        if (str == null) {
            F6.b.k("address is null");
            return false;
        }
        if (this.f25821d) {
            F6.b.j("connection procedure already started", this.VDBG);
            return true;
        }
        if (this.DBG) {
            F6.b.d(gVar.toString());
        }
        this.mGattConnParams = gVar;
        this.mDeviceAddress = str;
        this.f25836n.execute(this.f25840r);
        return true;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClient, com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void destroy() {
        super.destroy();
        this.f25837o = true;
        closeGatt();
        ThreadPoolExecutor threadPoolExecutor = this.f25836n;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    public void disconnect() {
        synchronized (this) {
            this.f25821d = false;
        }
        notifyConnLock();
        this.mGlobalGatt.e(this.mDeviceAddress);
        this.f25836n.remove(this.f25840r);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void processBondStateChanged(BluetoothDevice bluetoothDevice, int i3) {
        if (b(bluetoothDevice.getAddress())) {
            F6.b.j(androidx.media3.common.d.i("bonded device(", p058e3.a.j(bluetoothDevice.getAddress()), ") not match with current device(", p058e3.a.j(this.mDeviceAddress), ")"), this.TVDBG);
            return;
        }
        this.mBondState = i3;
        if (i3 == 10) {
            if (this.c == 5) {
                notifyConnLock();
            }
        } else if (i3 == 12 && this.c == 5) {
            notifyConnLock();
        }
    }

    public boolean processConnectionTask() {
        return true;
    }

    public synchronized boolean writeCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        try {
            if (bluetoothGattCharacteristic == null) {
                if (this.DBG) {
                    F6.b.k("mTXCharacteristic == null.");
                }
                return false;
            }
            if (isConnected()) {
                this.mGlobalGatt.m(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
                return true;
            }
            if (this.DBG) {
                F6.b.k("disconnect.");
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(e eVar, int i3) {
        F6.b.j("connection procedure complete:" + i3, eVar.VDBG);
        if (eVar.isConnected()) {
            eVar.updateConnectionState(2, i3);
        } else {
            eVar.updateConnectionState(0, i3);
        }
        eVar.f25821d = false;
    }

    public static boolean b(e eVar, int i3) {
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        if (eVar.mBluetoothGatt == null) {
            F6.b.j("device disconnected", eVar.DBG);
            return false;
        }
        eVar.f25831l = 4;
        F6.b.j("setPreferredPhy:" + i3, eVar.DBG);
        if (i3 == 0) {
            eVar.mBluetoothGatt.setPreferredPhy(1, 1, 0);
        } else if (i3 == 1) {
            eVar.mBluetoothGatt.setPreferredPhy(2, 2, 0);
        } else if (i3 == 2) {
            eVar.mBluetoothGatt.setPreferredPhy(4, 4, 1);
        } else if (i3 != 3) {
            eVar.mBluetoothGatt.setPreferredPhy(2, 2, 0);
        } else {
            eVar.mBluetoothGatt.setPreferredPhy(4, 4, 2);
        }
        if (eVar.f25831l == 4) {
            eVar.a(OkHttpUtils.DEFAULT_MILLISECONDS);
        }
        return true;
    }

    public void processCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
    }

    public void processCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
    }
}
