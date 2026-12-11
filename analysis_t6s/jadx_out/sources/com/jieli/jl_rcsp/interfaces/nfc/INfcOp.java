package com.jieli.jl_rcsp.interfaces.nfc;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd;
import com.jieli.jl_rcsp.task.TaskListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface INfcOp {
    void addNfcFile(BluetoothDevice bluetoothDevice, String str, int i3, TaskListener taskListener);

    void addOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback);

    void getDefaultNfc(BluetoothDevice bluetoothDevice, int i3, OnOperationCallback<Short> onOperationCallback);

    void modifyNfcMsg(BluetoothDevice bluetoothDevice, NFCOperationCmd.ModifyMsgParam modifyMsgParam, OnOperationCallback<Boolean> onOperationCallback);

    void removeNfcMsg(BluetoothDevice bluetoothDevice, int i3, short s10, OnOperationCallback<Boolean> onOperationCallback);

    void removeOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback);

    void setDefaultNfc(BluetoothDevice bluetoothDevice, int i3, short s10, OnOperationCallback<Boolean> onOperationCallback);

    void syncNfcMsg(BluetoothDevice bluetoothDevice, int i3, OnSyncNfcMsgListener onSyncNfcMsgListener);
}
