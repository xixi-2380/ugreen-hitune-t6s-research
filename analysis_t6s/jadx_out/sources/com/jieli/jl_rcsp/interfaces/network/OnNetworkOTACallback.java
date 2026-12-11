package com.jieli.jl_rcsp.interfaces.network;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnNetworkOTACallback {
    void onCancel();

    void onError(int i3, String str);

    void onProgress(int i3);

    void onStart();

    void onStop();
}
