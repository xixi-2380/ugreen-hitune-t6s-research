package com.polidea.rxandroidble3.exceptions;

import android.bluetooth.BluetoothGatt;
import p005a6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleGattCannotStartException extends BleGattException {
    @Deprecated
    public BleGattCannotStartException(a aVar) {
        super((BluetoothGatt) null, aVar);
    }

    public BleGattCannotStartException(BluetoothGatt bluetoothGatt, a aVar) {
        super(bluetoothGatt, aVar);
    }
}
