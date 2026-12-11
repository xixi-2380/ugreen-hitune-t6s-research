package com.doubaosdk.doubaoagentsdk.api;

import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class IJustDataTransportAliBt implements IAliBt {
    private static final String TAG = "IJustDataTransportAliBt";

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliBtSender
    public abstract void sendData(byte[] bArr, ISend2BtCallback iSend2BtCallback);

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliBt
    public abstract void setBtDataUploadCallback(IBtDataUploadCallback iBtDataUploadCallback);
}
