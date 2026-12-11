package com.jieli.jl_rcsp.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IRcspOp {
    void registerOnRcspCallback(OnRcspCallback onRcspCallback);

    void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener);

    void release();

    <T extends CommandBase> void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback<T> rcspCommandCallback);

    <T extends CommandBase> void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback<T> rcspCommandCallback);

    void switchConnectedDevice(BluetoothDevice bluetoothDevice);

    void unregisterOnRcspCallback(OnRcspCallback onRcspCallback);

    void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener);
}
