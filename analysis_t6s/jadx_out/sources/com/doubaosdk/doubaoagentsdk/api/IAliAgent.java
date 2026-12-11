package com.doubaosdk.doubaoagentsdk.api;

import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAliAgent {
    void checkFgsState(IFgsStateCheckCallback iFgsStateCheckCallback);

    void connectLp();

    boolean connectState();

    void customBtImpl(IAliBt iAliBt);

    void customGTDDataHandler(IGTDDataHandler iGTDDataHandler);

    void disconnectLp();

    void getSignByTokenFromDevice(String str, String str2, String str3);

    void setLpConnectedCallback(IConnectCallback iConnectCallback);
}
