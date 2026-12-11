package com.yalantis.ucrop.callback;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface BitmapCropCallback {
    void onBitmapCropped(Uri uri, int i3, int i10, int i11, int i12);

    void onCropFailure(Throwable th);
}
