package com.quick.qt.analytics.filter;

import com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.quick.qt.commonsdk.statistics.internal.UMImprintPreProcessCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c implements UMImprintChangeCallback, UMImprintPreProcessCallback {
    public boolean onPreProcessImprintKey(String str, String str2) {
        return false;
    }

    @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
    }
}
