package com.jieli.jl_fatfs.interfaces;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBluetoothCtrl {
    BluetoothDevice getConnectedDevice();

    void readFatDataFromDevice(BluetoothDevice bluetoothDevice, int i3, int i10);

    void release();

    void sendWriteFlag(BluetoothDevice bluetoothDevice, boolean z10);

    void writeFatDataToDevice(BluetoothDevice bluetoothDevice, int i3, byte[] bArr);
}
