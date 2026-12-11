package com.facebook.soloader;

import android.os.StrictMode;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends u {
    @Override // com.facebook.soloader.u
    public final String b() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e10) {
            Log.e("SoLoader", "Error loading library: " + str, e10);
            return 0;
        }
    }

    @Override // com.facebook.soloader.u
    public final String toString() {
        return "SystemLoadWrapperSoSource[" + v.getClassLoaderLdLoadLibrary() + "]";
    }
}
