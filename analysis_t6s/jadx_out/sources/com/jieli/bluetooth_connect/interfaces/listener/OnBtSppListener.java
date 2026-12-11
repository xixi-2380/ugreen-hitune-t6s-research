package com.jieli.bluetooth_connect.interfaces.listener;

import android.bluetooth.BluetoothDevice;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnBtSppListener {
    void onSppConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i3);

    void onSppDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

    void onSwitchSppDevice(BluetoothDevice bluetoothDevice);
}
