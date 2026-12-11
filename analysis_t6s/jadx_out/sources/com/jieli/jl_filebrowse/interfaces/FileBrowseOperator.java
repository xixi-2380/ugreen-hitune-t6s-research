package com.jieli.jl_filebrowse.interfaces;

import com.jieli.jl_filebrowse.bean.PathData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface FileBrowseOperator {
    boolean dataHasPacket();

    void deleteFile(int i3, byte b10, int i10, boolean z10, boolean z11, OperatCallback operatCallback);

    void formatDevice(int i3, OperatCallback operatCallback);

    void sendPathDataCmd(PathData pathData, byte[] bArr, OperatCallback operatCallback);
}
