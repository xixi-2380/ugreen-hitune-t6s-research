package com.jieli.component.permission;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IPermissionActivityCallback {
    void onCreate(Activity activity);

    void onDestroy();

    void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr);

    void onResume();
}
