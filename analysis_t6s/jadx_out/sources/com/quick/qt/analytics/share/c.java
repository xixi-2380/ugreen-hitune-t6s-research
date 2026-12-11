package com.quick.qt.analytics.share;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.bf;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24619a = "ShareParamsMonitor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f24620b = new Object();
    private static Map<String, String> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f24621d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f24622e = 0;

    public static boolean d() {
        return f24621d;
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
            if (strArrSplit != null && strArrSplit.length == 2 && "$sid".equals(strArrSplit[0])) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> $sid key: " + strArrSplit[0] + "; value: " + strArrSplit[1]);
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    return strArrSplit;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    public static Map<String, String> e() {
        Map<String, String> map;
        synchronized (f24620b) {
            map = c;
        }
        return map;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
        f24622e++;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
        f24622e--;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    private String b(String str) {
        String strReplaceAll = str.replaceAll("\\$sid=[^&]*&?", "");
        if (strReplaceAll.contains("?&")) {
            strReplaceAll = strReplaceAll.replace("?&", "?");
        } else if (strReplaceAll.contains("&&")) {
            strReplaceAll = strReplaceAll.replace("&&", "&");
        }
        if (strReplaceAll.endsWith("&")) {
            strReplaceAll = AbstractC1141j.l(1, 0, strReplaceAll);
        }
        return strReplaceAll.endsWith("?") ? AbstractC1141j.l(1, 0, strReplaceAll) : strReplaceAll;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
        if (f24622e == 0) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> shareParams intent: " + intent);
                        return;
                    }
                    String scheme = data.getScheme();
                    String query = data.getQuery();
                    if (!TextUtils.isEmpty(query)) {
                        String[] strArrSplit = query.split("&");
                        if (strArrSplit != null) {
                            synchronized (f24620b) {
                                for (String str : strArrSplit) {
                                    try {
                                        String[] strArrA = a(str);
                                        if (strArrA != null) {
                                            c.put("$$_ref_share_id", strArrA[1]);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                c.put("$$_ref_share_url", b(data.toString()));
                                f24621d = true;
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> shareParams query: " + c);
                            }
                        }
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> shareParams scheme: " + scheme);
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> shareParams uri: " + data);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }
}
