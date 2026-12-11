package com.polidea.rxandroidble3.exceptions;

import D0.c;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleCannotSetCharacteristicNotificationException extends BleException {
    public static final int CANNOT_FIND_CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR = 2;
    public static final int CANNOT_SET_LOCAL_NOTIFICATION = 1;
    public static final int CANNOT_WRITE_CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR = 3;

    @Deprecated
    public static final int UNKNOWN = -1;
    private final BluetoothGattCharacteristic bluetoothGattCharacteristic;
    private final int reason;

    @Deprecated
    public BleCannotSetCharacteristicNotificationException(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(createMessage(bluetoothGattCharacteristic, -1));
        this.bluetoothGattCharacteristic = bluetoothGattCharacteristic;
        this.reason = -1;
    }

    private static String createMessage(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        StringBuilder sb2 = new StringBuilder();
        c.v(i3, reasonDescription(i3), " (code ", ") with characteristic UUID ", sb2);
        sb2.append(bluetoothGattCharacteristic.getUuid());
        return sb2.toString();
    }

    private static String reasonDescription(int i3) {
        if (i3 == 1) {
            return "Cannot set local notification";
        }
        if (i3 != 2) {
            return i3 != 3 ? "Unknown error" : "Cannot write client characteristic config descriptor";
        }
        return "Cannot find client characteristic config descriptor";
    }

    public BluetoothGattCharacteristic getBluetoothGattCharacteristic() {
        return this.bluetoothGattCharacteristic;
    }

    public int getReason() {
        return this.reason;
    }

    public BleCannotSetCharacteristicNotificationException(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3, Throwable th) {
        super(createMessage(bluetoothGattCharacteristic, i3), th);
        this.bluetoothGattCharacteristic = bluetoothGattCharacteristic;
        this.reason = i3;
    }
}
