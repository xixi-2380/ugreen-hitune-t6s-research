package com.quick.qt.commonsdk.debug;

import android.util.Log;
import com.quick.qt.analytics.pro.be;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class E implements UInterface {
    @Override // com.quick.qt.commonsdk.debug.UInterface
    public void log(String str, String str2) {
        Log.e(str, str2);
        be.a("", 4, 5, str2, null);
    }
}
