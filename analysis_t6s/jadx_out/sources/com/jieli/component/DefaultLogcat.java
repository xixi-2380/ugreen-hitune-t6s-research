package com.jieli.component;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class DefaultLogcat implements Logcat.AbsLogcat {
    @Override // com.jieli.component.Logcat.AbsLogcat
    public void d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    public void e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    public void i(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    public void v(String str, String str2) {
        Log.v(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    public void w(String str, String str2) {
        Log.w(str, str2);
    }
}
