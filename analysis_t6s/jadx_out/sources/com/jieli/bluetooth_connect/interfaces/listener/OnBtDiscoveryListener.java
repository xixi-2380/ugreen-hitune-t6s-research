package com.jieli.bluetooth_connect.interfaces.listener;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnBtDiscoveryListener {
    void onDiscoveryDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryError(ErrorInfo errorInfo);

    void onDiscoveryStatusChange(boolean z10, boolean z11);

    void onShowProductDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);
}
