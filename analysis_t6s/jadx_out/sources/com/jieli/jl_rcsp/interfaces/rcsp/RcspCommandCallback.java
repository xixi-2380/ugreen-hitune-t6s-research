package com.jieli.jl_rcsp.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RcspCommandCallback<T extends CommandBase> {
    void onCommandResponse(BluetoothDevice bluetoothDevice, T t3);

    void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError);
}
