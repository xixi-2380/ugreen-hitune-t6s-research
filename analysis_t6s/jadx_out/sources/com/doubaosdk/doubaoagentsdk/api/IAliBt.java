package com.doubaosdk.doubaoagentsdk.api;

import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAliBt extends IAliBtSender {
    public static final int ERROR_CODE_NO_PERMISSION = 1001;

    void setBtDataUploadCallback(IBtDataUploadCallback iBtDataUploadCallback);
}
