package com.quick.qt.commonsdk;

import android.content.Context;
import com.quick.qt.commonsdk.statistics.SdkVersion;
import com.quick.qt.commonsdk.utils.UMUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static void a(Context context) {
        if (context == null || !UMUtils.isMainProgress(context) || SdkVersion.SDK_TYPE == 1) {
            return;
        }
        try {
            UMInnerImpl.initAndSendInternal(context);
        } catch (Throwable unused) {
        }
    }
}
