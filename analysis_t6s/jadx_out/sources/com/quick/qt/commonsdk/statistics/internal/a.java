package com.quick.qt.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.utils.UMUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f24930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24931b;
    private String c;

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0131a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f24932a = new a();

        private C0131a() {
        }
    }

    public static a a(Context context) {
        if (f24930a == null && context != null) {
            f24930a = context.getApplicationContext();
        }
        return C0131a.f24932a;
    }

    private void e(String str) {
        try {
            this.f24931b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/") + "/Android/" + Build.DISPLAY + "/" + Build.MODEL + "/" + Build.VERSION.RELEASE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f24930a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f24930a, th);
        }
    }

    private void f(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(az.aP);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith("=")) {
                        strSubstring = strSubstring.replace("=", "");
                    }
                    sb2.append(strSubstring);
                }
            }
            this.c = sb2.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f24930a, th);
        }
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(az.aH);
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("z");
    }

    public void d(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        f(strSubstring);
        e(strSubstring);
    }

    private a() {
        this.f24931b = null;
        this.c = null;
    }

    public String b() {
        return this.f24931b;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(az.av);
    }

    public String a() {
        return this.c;
    }
}
