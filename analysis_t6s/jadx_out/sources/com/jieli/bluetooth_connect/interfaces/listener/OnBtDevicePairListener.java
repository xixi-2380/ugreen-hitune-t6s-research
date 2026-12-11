package com.jieli.bluetooth_connect.interfaces.listener;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnBtDevicePairListener {
    void onAdapterStatus(boolean z10, boolean z11);

    void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3);

    void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo);
}
