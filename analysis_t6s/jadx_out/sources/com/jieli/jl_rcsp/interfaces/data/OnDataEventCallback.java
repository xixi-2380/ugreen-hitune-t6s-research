package com.jieli.jl_rcsp.interfaces.data;

import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface OnDataEventCallback {
    void onBegin(int i3);

    void onError(BaseError baseError);

    void onProgress(float f10);

    void onStop(int i3, byte[] bArr);
}
