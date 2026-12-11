package com.realsil.sdk.bbpro.core.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClient;
import com.realsil.sdk.core.bluetooth.connection.le.b;
import com.realsil.sdk.core.bluetooth.connection.le.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GattLayer extends e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BluetoothGattCharacteristic f25282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public BluetoothGattCharacteristic f25283v;
    public GattTransportConnParams w;

    public GattLayer(b bVar) {
        super(bVar);
        this.w = new GattTransportConnParams.Builder().build();
    }

    public boolean connect(GattTransportConnParams gattTransportConnParams) {
        this.w = gattTransportConnParams;
        F6.b.i(gattTransportConnParams.toString());
        return connect(gattTransportConnParams.getConnParams());
    }

    public boolean enableCccd() {
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException unused) {
        }
        F6.b.j("enable notification", this.DBG);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f25283v;
        if (bluetoothGattCharacteristic != null) {
            return setCharacteristicNotification(bluetoothGattCharacteristic, true);
        }
        return true;
    }

    public void processCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (bluetoothGattCharacteristic.getUuid().equals(this.w.getRxUuid())) {
            dispatchDataReceived(bArr);
        }
    }

    public void processDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        notifyCccdEnabled(i3 == 0);
        if (i3 == 0) {
            if (BluetoothGattClient.CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID.equals(bluetoothGattDescriptor.getUuid()) && bluetoothGattDescriptor.getCharacteristic().getUuid().equals(this.f25283v.getUuid())) {
                notifyCccdEnabled(true);
                return;
            }
            return;
        }
        if (this.DBG) {
            F6.b.k("Descriptor write error: " + i3);
        }
        notifyCccdEnabled(false);
    }

    public boolean processServices(BluetoothGatt bluetoothGatt) {
        BluetoothGattService service = bluetoothGatt.getService(this.w.getServiceUuid());
        if (service == null) {
            F6.b.k("not find AUDIO_CONNECT_SERVICE_UUID:" + this.w.getServiceUuid());
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(this.w.getTxUuid());
        this.f25282u = characteristic;
        if (characteristic == null) {
            F6.b.k("not find BBPRO_TX_CHARACTERISTIC_UUID:" + this.w.getTxUuid());
            return false;
        }
        BluetoothGattCharacteristic characteristic2 = service.getCharacteristic(this.w.getRxUuid());
        this.f25283v = characteristic2;
        if (characteristic2 != null) {
            return true;
        }
        F6.b.k("not find BBPRO_RX_CHARACTERISTIC_UUID:" + this.w.getRxUuid());
        return false;
    }

    public boolean sendData(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f25282u;
        if (bluetoothGattCharacteristic != null) {
            this.mGlobalGatt.n(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
            return true;
        }
        if (!this.DBG) {
            return false;
        }
        F6.b.k("mTXCharacteristic == null.");
        return false;
    }
}
