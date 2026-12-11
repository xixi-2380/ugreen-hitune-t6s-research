package com.polidea.rxandroidble3.exceptions;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import e6.b;
import p005a6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleGattException extends BleException {
    public static final int UNKNOWN_STATUS = -1;
    private final a bleGattOperationType;
    private final BluetoothGatt gatt;
    private final int status;

    @Deprecated
    public BleGattException(int i3, a aVar) {
        super(createMessage(null, i3, aVar));
        this.gatt = null;
        this.status = i3;
        this.bleGattOperationType = aVar;
    }

    @SuppressLint({"DefaultLocale"})
    private static String createMessage(BluetoothGatt bluetoothGatt, int i3, a aVar) {
        if (i3 == -1) {
            return "GATT exception from MAC address " + getMacAddress(bluetoothGatt) + ", with type " + aVar;
        }
        String str = (String) p136k6.a.f33767a.get(Integer.valueOf(i3));
        if (str == null) {
            str = "UNKNOWN";
        }
        return String.format("GATT exception from %s, status %d (%s), type %s. (Look up status 0x%02x here %s)", b.b(bluetoothGatt), Integer.valueOf(i3), str, aVar, Integer.valueOf(i3), "https://cs.android.com/android/platform/superproject/+/master:packages/modules/Bluetooth/system/stack/include/gatt_api.h");
    }

    public a getBleGattOperationType() {
        return this.bleGattOperationType;
    }

    public String getMacAddress() {
        return getMacAddress(this.gatt);
    }

    public int getStatus() {
        return this.status;
    }

    private static String getMacAddress(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return null;
        }
        return bluetoothGatt.getDevice().getAddress();
    }

    public BleGattException(BluetoothGatt bluetoothGatt, int i3, a aVar) {
        super(createMessage(bluetoothGatt, i3, aVar));
        this.gatt = bluetoothGatt;
        this.status = i3;
        this.bleGattOperationType = aVar;
    }

    public BleGattException(BluetoothGatt bluetoothGatt, a aVar) {
        this(bluetoothGatt, -1, aVar);
    }
}
