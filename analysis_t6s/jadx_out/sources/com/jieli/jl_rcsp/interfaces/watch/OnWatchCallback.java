package com.jieli.jl_rcsp.interfaces.watch;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OnWatchCallback extends OnRcspCallback {
    public void onResourceUpdateUnfinished(BluetoothDevice bluetoothDevice) {
    }

    public void onWatchSystemInit(int i3) {
    }

    public void onBigDataError(BluetoothDevice bluetoothDevice, BaseError baseError) {
    }

    public void onCurrentWatchInfo(BluetoothDevice bluetoothDevice, String str) {
    }

    public void onDevicePower(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
    }

    public void onExternalFlashMsg(BluetoothDevice bluetoothDevice, ExternalFlashMsgResponse externalFlashMsgResponse) {
    }

    public void onExternalFlashWriteFlag(BluetoothDevice bluetoothDevice, boolean z10) {
    }

    public void onNetworkModuleException(BluetoothDevice bluetoothDevice, NetworkInfo networkInfo) {
    }

    public void onWatchSystemException(BluetoothDevice bluetoothDevice, int i3) {
    }

    public void onReceiveBigData(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
    }
}
