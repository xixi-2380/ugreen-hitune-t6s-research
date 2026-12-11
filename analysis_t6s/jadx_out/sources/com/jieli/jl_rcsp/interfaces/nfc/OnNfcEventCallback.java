package com.jieli.jl_rcsp.interfaces.nfc;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnNfcEventCallback {
    void onDefaultNfc(BluetoothDevice bluetoothDevice, short s10);

    void onModifyNfcMsg(BluetoothDevice bluetoothDevice, NfcMsg nfcMsg);

    void onNfcMsgChange(BluetoothDevice bluetoothDevice, List<NfcMsg> list);

    void onRequestSynNfcMsg(BluetoothDevice bluetoothDevice);
}
