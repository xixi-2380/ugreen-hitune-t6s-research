package com.realsil.sdk.core.bluetooth.connection.le;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BluetoothGattClient extends BluetoothClient {
    public static final UUID CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public static final int GATT_HEADER_SIZE = 3;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25832m;

    @p080g.a
    protected BluetoothGatt mBluetoothGatt;

    @p080g.a
    protected g mGattConnParams;

    @p080g.a
    protected t6.c mGlobalGatt;

    public final void a(long j) {
        synchronized (this.f25825h) {
            try {
                try {
                    if (this.TVDBG) {
                        F6.b.i("waitConnLock");
                    }
                    this.f25825h.wait(j);
                } catch (InterruptedException unused) {
                    if (this.VDBG) {
                        F6.b.i("wait conn lock interrupted: ");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public final void c() {
        super.c();
        this.mGattConnParams = new g(null);
        t6.c cVar = t6.c.f37741q;
        this.mGlobalGatt = cVar;
        if (cVar == null) {
            t6.c.o(this.mContext);
            this.mGlobalGatt = t6.c.f37741q;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public synchronized void destroy() {
        super.destroy();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public boolean isConnected() {
        t6.c cVar = this.mGlobalGatt;
        if (cVar == null) {
            return false;
        }
        return cVar.g(this.mDeviceAddress);
    }

    public void notifyCccdEnabled(boolean z10) {
        this.k = z10;
        notifyConnLock();
    }

    public void notifyConnLock() {
        synchronized (this.f25825h) {
            if (this.TVDBG) {
                F6.b.i("notifyConnLock");
            }
            try {
                this.f25825h.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    public void notifyConnLockWithState(int i3) {
        synchronized (this.f25825h) {
            try {
                if (this.f25831l == i3) {
                    try {
                        if (this.TVDBG) {
                            F6.b.i("notifyConnLockWithState:" + i3);
                        }
                        this.f25825h.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean readCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        try {
            if (bluetoothGattCharacteristic == null) {
                if (this.DBG) {
                    F6.b.k("characteristic can not be null.");
                }
                return false;
            }
            if (isConnected()) {
                this.mGlobalGatt.i(this.mDeviceAddress, bluetoothGattCharacteristic);
                return true;
            }
            if (this.DBG) {
                F6.b.k("connection disconnected.");
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean setCharacteristicNotification(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z10) {
        if (bluetoothGattCharacteristic == null) {
            F6.b.l("setCharacteristicNotification failed, characteristic can not be null", this.DBG);
            return false;
        }
        int properties = bluetoothGattCharacteristic.getProperties();
        if ((properties & 16) == 0) {
            F6.b.l("check properties failed: " + properties, this.DBG);
            return false;
        }
        if (this.mBluetoothGatt == null) {
            F6.b.j("device disconnected", this.DBG);
            return false;
        }
        this.k = false;
        if (this.VDBG) {
            F6.b.i("setCharacteristicNotification(" + p058e3.a.j(this.mDeviceAddress) + ") - uuid:" + bluetoothGattCharacteristic.getUuid() + ", enabled:" + z10 + " ");
        }
        if (!this.mBluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z10)) {
            F6.b.l("setCharacteristicNotification failed", this.DBG);
            return false;
        }
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID);
        if (descriptor == null) {
            F6.b.l("no descriptor exist", this.DBG);
            return false;
        }
        if (!p254u6.a.d(this.mBluetoothGatt, descriptor, z10 ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE)) {
            F6.b.l("writeDescriptor failed", this.DBG);
            return false;
        }
        if (this.k) {
            return true;
        }
        a(5000L);
        if (this.k) {
            return true;
        }
        F6.b.l("setCharacteristicNotification timeout", this.DBG);
        return false;
    }

    public synchronized boolean writeCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, boolean z10) {
        try {
            if (bluetoothGattCharacteristic == null) {
                if (this.DBG) {
                    F6.b.k("characteristic can not be null.");
                }
                return false;
            }
            if (!isConnected()) {
                if (this.DBG) {
                    F6.b.k("connection disconnected.");
                }
                return false;
            }
            if (z10) {
                this.mGlobalGatt.m(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
                return true;
            }
            return this.mGlobalGatt.n(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
        } catch (Throwable th) {
            throw th;
        }
    }
}
