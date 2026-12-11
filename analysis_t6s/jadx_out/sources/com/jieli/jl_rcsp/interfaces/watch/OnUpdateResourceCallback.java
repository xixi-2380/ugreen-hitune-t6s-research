package com.jieli.jl_rcsp.interfaces.watch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnUpdateResourceCallback {
    void onError(int i3, String str);

    void onProgress(int i3, String str, float f10);

    void onStart(String str, int i3);

    void onStop(String str);
}
