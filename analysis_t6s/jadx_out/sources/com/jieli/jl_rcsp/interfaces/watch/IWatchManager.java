package com.jieli.jl_rcsp.interfaces.watch;

import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IWatchManager extends IWatchOp {
    void destroy();

    OnWatchCallback getCallback();

    IRcspOp getRcspOp();

    FatFile getWatchFileByPath(String str);

    void init();

    boolean isInit();

    boolean isSysException();

    void sendWriteProtectFlag(boolean z10, OnWatchOpCallback<Boolean> onWatchOpCallback);
}
