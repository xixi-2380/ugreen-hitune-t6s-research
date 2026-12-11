package com.jieli.jl_filebrowse.interfaces;

import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface FileObserver {
    void OnFlayCallback(boolean z10);

    void onFileReadFailed(int i3);

    void onFileReadStart();

    void onFileReadStop(boolean z10);

    void onFileReceiver(List<FileStruct> list);

    void onSdCardStatusChange(List<SDCardBean> list);
}
