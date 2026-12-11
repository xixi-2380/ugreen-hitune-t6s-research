package com.luck.picture.lib.interfaces;

import androidx.fragment.app.H;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface OnPermissionsInterceptListener {
    boolean hasPermissions(H h10, String[] strArr);

    void requestPermission(H h10, String[] strArr, OnRequestPermissionListener onRequestPermissionListener);
}
