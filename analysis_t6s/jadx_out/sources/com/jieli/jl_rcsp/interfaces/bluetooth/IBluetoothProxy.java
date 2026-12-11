package com.jieli.jl_rcsp.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.BasePacket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBluetoothProxy {
    <E extends BaseError> void callbackErrorEvent(E e10);

    BluetoothDevice getConnectedDevice();

    boolean isDeviceConnected(BluetoothDevice bluetoothDevice);

    void notifyBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3);

    void notifyReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    void receiveDataFromDevice(BluetoothDevice bluetoothDevice, BasePacket basePacket);

    boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);

    void setCmdSnGenerator(CmdSnGenerator cmdSnGenerator);
}
