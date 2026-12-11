package com.doubaosdk.doubaoagentsdk.callback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IFileSendProgressCallback {
    public static final int READYSEND = 1;
    public static final int SEND = 2;
    public static final int SENDFAIL = 4;
    public static final int SENDSUCCESS = 3;

    void onFileSendStateChange(int i3);

    void onProgressChange(int i3);
}
