package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RcspCallbackManager extends BaseCallbackManager<OnRcspCallback> {
    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.d(bluetoothDevice, i3, 13));
    }

    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.a(3, bluetoothDevice));
    }

    public void onPutDataToDataHandler(BluetoothDevice bluetoothDevice, byte[] bArr) {
        callbackEvent(new F8.d(10, bluetoothDevice, bArr));
    }

    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        callbackEvent(new a(bluetoothDevice, commandBase, 0));
    }

    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        callbackEvent(new a(bluetoothDevice, commandBase, 1));
    }

    public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        callbackEvent(new F8.d(9, bluetoothDevice, baseError));
    }

    public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
        callbackEvent(new b(bluetoothDevice, z10, 0));
    }

    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.a(4, bluetoothDevice));
    }
}
