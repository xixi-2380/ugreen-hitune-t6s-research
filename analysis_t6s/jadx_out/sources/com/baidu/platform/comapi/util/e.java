package com.baidu.platform.comapi.util;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public static int[] a(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr2[i3] = Color.argb(Color.alpha(iArr[i3]), Color.blue(iArr[i3]), Color.green(iArr[i3]), Color.red(iArr[i3]));
        }
        return iArr2;
    }
}
