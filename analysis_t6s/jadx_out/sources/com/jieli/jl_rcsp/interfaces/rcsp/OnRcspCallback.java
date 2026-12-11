package com.jieli.jl_rcsp.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OnRcspCallback {
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
    }

    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
    }

    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
    }

    public void onPutDataToDataHandler(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
    }

    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
    }

    public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
    }

    public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
    }
}
