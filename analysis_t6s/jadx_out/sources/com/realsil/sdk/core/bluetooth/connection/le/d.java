package com.realsil.sdk.core.bluetooth.connection.le;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.realsil.sdk.bbpro.core.gatt.GattLayer;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GattLayer f25834a;

    public d(GattLayer gattLayer) {
        this.f25834a = gattLayer;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        this.f25834a.processCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        this.f25834a.processCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i3);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void c(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        this.f25834a.processCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void d(BluetoothGatt bluetoothGatt, int i3, int i10) {
        if (i3 != 0) {
            j();
            return;
        }
        if (i10 != 2) {
            if (i10 == 0) {
                j();
            }
        } else {
            GattLayer gattLayer = this.f25834a;
            gattLayer.mBluetoothGatt = bluetoothGatt;
            gattLayer.f25838p = true;
            if (gattLayer.f25821d) {
                gattLayer.notifyConnLockWithState(1);
            }
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void e(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        this.f25834a.processDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void f(int i3, int i10) {
        GattLayer gattLayer = this.f25834a;
        int i11 = e.f25835t;
        synchronized (gattLayer.f25825h) {
            try {
                if (i10 == 0) {
                    GattLayer gattLayer2 = this.f25834a;
                    int i12 = i3 - 3;
                    gattLayer2.f25822e = i12;
                    gattLayer2.f25823f.c = i12;
                    gattLayer2.f25839q = true;
                } else {
                    this.f25834a.f25839q = false;
                }
                GattLayer gattLayer3 = this.f25834a;
                if (gattLayer3.f25831l == 3) {
                    try {
                        gattLayer3.f25825h.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void g(int i3, int i10, int i11) {
        GattLayer gattLayer = this.f25834a;
        if (i11 == 0) {
            int i12 = e.f25835t;
            com.realsil.sdk.core.bluetooth.connection.d dVar = gattLayer.f25823f;
            dVar.f25829a = i3;
            dVar.f25830b = i10;
        }
        gattLayer.notifyConnLockWithState(5);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void h(int i3, int i10, int i11) {
        GattLayer gattLayer = this.f25834a;
        if (i11 == 0) {
            int i12 = e.f25835t;
            com.realsil.sdk.core.bluetooth.connection.d dVar = gattLayer.f25823f;
            dVar.f25829a = i3;
            dVar.f25830b = i10;
        }
        gattLayer.notifyConnLockWithState(4);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void i(BluetoothGatt bluetoothGatt, int i3) {
        if (i3 == 0 && ((BluetoothClient) this.f25834a).DBG) {
            F6.b.i(p058e3.a.i(bluetoothGatt));
        }
        GattLayer gattLayer = this.f25834a;
        int i10 = e.f25835t;
        synchronized (gattLayer.f25825h) {
            GattLayer gattLayer2 = this.f25834a;
            gattLayer2.f25832m = i3 == 0;
            if (gattLayer2.f25831l == 2) {
                try {
                    gattLayer2.f25825h.notifyAll();
                } catch (Exception unused) {
                }
            }
        }
    }

    public final void j() {
        GattLayer gattLayer = this.f25834a;
        gattLayer.mBluetoothGatt = null;
        StringBuilder sb2 = new StringBuilder("onConnectionLostOrFailed.connectionProcedureStarted=");
        int i3 = e.f25835t;
        sb2.append(gattLayer.f25821d);
        F6.b.i(sb2.toString());
        if (!gattLayer.f25821d) {
            gattLayer.updateConnectionState(0);
            return;
        }
        gattLayer.f25838p = false;
        if (!gattLayer.f25837o) {
            gattLayer.closeGatt();
        }
        gattLayer.notifyConnLock();
    }
}
