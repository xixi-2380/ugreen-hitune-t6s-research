package com.jieli.bmp_convert;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnConvertListener {
    void onStart(String str);

    void onStop(ConvertResult convertResult, String str);

    @Deprecated
    void onStop(boolean z10, String str);
}
