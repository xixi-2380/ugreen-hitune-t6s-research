package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBluetoothSpp extends IBluetoothBase<OnBtSppListener> {
    boolean connectSPPDevice(BluetoothDevice bluetoothDevice);

    boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice);

    BluetoothDevice getConnectedSPPDevice();

    List<BluetoothDevice> getConnectedSppDevices();

    BluetoothDevice getSppConnectingDevice();

    boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice);

    boolean isSppConnecting();

    void setConnectedSppDevice(BluetoothDevice bluetoothDevice);

    void setConnectingSppDevice(BluetoothDevice bluetoothDevice);

    boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
}
