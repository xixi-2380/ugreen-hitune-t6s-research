package com.jieli.jl_rcsp.interfaces.network;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTAState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnNetworkListener {
    void onNetworkInfo(BluetoothDevice bluetoothDevice, NetworkInfo networkInfo);

    void onNetworkOTAState(BluetoothDevice bluetoothDevice, NetworkOTAState networkOTAState);
}
