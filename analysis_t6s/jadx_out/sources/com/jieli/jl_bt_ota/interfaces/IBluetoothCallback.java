package com.jieli.jl_bt_ota.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBluetoothCallback {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onAdapterStatus(boolean z10, boolean z11);

    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i10);

    void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3);

    void onConnection(BluetoothDevice bluetoothDevice, int i3);

    void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryStatus(boolean z10, boolean z11);

    void onError(BaseError baseError);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onMandatoryUpgrade(BluetoothDevice bluetoothDevice);

    void onReceiveCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase);
}
