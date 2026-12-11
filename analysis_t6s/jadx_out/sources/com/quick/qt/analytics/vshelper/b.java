package com.quick.qt.analytics.vshelper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.pro.bf;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24624a = "RealTimeDebugSwitch";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24625b;

    @Override // com.quick.qt.analytics.pro.bf
    public void a() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
        f24625b--;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
        if (f24625b == 0) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> intent: " + intent);
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> uri: " + data);
                return;
            }
            String scheme = data.getScheme();
            if (scheme == null || !scheme.startsWith("atm.")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> scheme: " + scheme);
                return;
            }
            String queryParameter = data.getQueryParameter(AnalyticsConfig.DEBUG_KEY);
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            HashMap map = new HashMap();
            map.put(AnalyticsConfig.DEBUG_KEY, queryParameter);
            AnalyticsConfig.turnOnRealTimeDebug(map);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> turnOnRealTimeDebug dk: " + queryParameter);
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
        f24625b++;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void e(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }
}
