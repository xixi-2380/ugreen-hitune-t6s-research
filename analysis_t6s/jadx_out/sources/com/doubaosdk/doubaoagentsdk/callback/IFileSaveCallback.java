package com.doubaosdk.doubaoagentsdk.callback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IFileSaveCallback {
    public static final int READYSAVE = 1;
    public static final int SAVEFAIL = 4;
    public static final int SAVEING = 2;
    public static final int SAVESUCCESS = 3;

    void onFileSaveStateChange(int i3, String str);
}
