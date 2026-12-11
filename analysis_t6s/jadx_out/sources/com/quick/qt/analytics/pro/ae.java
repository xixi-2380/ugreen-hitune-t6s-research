package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ae implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23949a = "UtmMonitor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f23950b = new Object();
    private static Map<String, String> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f23951d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f23952e = 0;

    public static boolean d() {
        return f23951d;
    }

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
    public void e(Activity activity) {
    }

    private String[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split("=");
            if (strArrSplit != null && strArrSplit.length == 2 && strArrSplit[0].startsWith("utm_")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> utm key: " + strArrSplit[0] + "; value: " + strArrSplit[1]);
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    return strArrSplit;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Map<String, String> e() {
        Map<String, String> map;
        synchronized (f23950b) {
            map = c;
        }
        return map;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
        f23952e++;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
        f23952e--;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
        if (f23952e == 0) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> utm intent: " + intent);
                        return;
                    }
                    String scheme = data.getScheme();
                    String query = data.getQuery();
                    if (!TextUtils.isEmpty(query)) {
                        String[] strArrSplit = query.split("&");
                        if (strArrSplit != null) {
                            synchronized (f23950b) {
                                for (String str : strArrSplit) {
                                    try {
                                        String[] strArrA = a(str);
                                        if (strArrA != null) {
                                            c.put(strArrA[0], strArrA[1]);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                c.put("_dlink", data.toString());
                                f23951d = true;
                                be.b(UMConfigure.sAppkey);
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> utm query: " + c);
                            }
                        }
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> utm scheme: " + scheme);
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> utm uri: " + data);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }
}
