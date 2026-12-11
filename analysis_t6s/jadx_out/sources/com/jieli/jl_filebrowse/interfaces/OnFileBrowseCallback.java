package com.jieli.jl_filebrowse.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnFileBrowseCallback {
    void OnFlayCallback(boolean z10);

    void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i3);

    void onFileDataReceive(byte[] bArr);

    void onFileReadFailed(int i3);

    void onFileReadStart();

    void onFileReadStop(boolean z10);

    void onFileStructureChange(FileChangeInfo fileChangeInfo);

    void onSdCardChange(List<SDCardBean> list);
}
