package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback;
import com.jieli.jl_rcsp.model.RecordState;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RecordStateCallbackHelper extends BaseCallbackManager<OnRecordStateCallback> implements OnRecordStateCallback {
    public void addOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        registerCallback(onRecordStateCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback
    public void onStateChange(BluetoothDevice bluetoothDevice, RecordState recordState) {
        callbackEvent(new f(bluetoothDevice, recordState, 6));
    }

    public void removeOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        unregisterCallback(onRecordStateCallback);
    }
}
