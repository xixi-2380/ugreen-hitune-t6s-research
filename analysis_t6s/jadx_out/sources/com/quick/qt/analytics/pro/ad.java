package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.quick.qt.analytics.process.UMProcessDBDatasSender;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ad implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23941a = "start_type";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23942b = "$$_app_install";
    public static final String c = "is_link";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f23944e = "UT1023Event";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23945f = "$$_app_start";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23948i = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23943d = ak.b().b(ak.f23982h);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f23946g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Context f23947h = null;
    private static ad j = new ad();

    private ad() {
        f23947h = UMGlobalContext.getAppContext();
    }

    private void g() {
        if (f23947h != null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ekv 1023: hot launch.");
            HashMap map = new HashMap();
            map.put(f23941a, 0);
            map.put("track_type", Integer.toString(1));
            HashMap map2 = new HashMap();
            map2.put("$$_ignore", "1");
            com.quick.qt.analytics.b.b().a(f23947h, f23945f, map2, -1L, map, null, null);
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void e(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }

    public static ad d() {
        return j;
    }

    private void e() {
        if (f23947h == null || !f23946g) {
            return;
        }
        if (!this.f23948i) {
            g();
        } else {
            f();
            this.f23948i = false;
        }
    }

    private void f() {
        Context context = f23947h;
        if (context != null) {
            if (a(context)) {
                HashMap map = new HashMap();
                map.put("track_type", Integer.toString(1));
                HashMap map2 = new HashMap();
                map2.put("$$_ignore", "1");
                com.quick.qt.analytics.b.b().a(f23947h, f23942b, map2, -1L, map, null, null);
                b(f23947h);
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ekv 1023: cold launch.");
            HashMap map3 = new HashMap();
            map3.put(f23941a, 1);
            map3.put("track_type", Integer.toString(1));
            HashMap map4 = new HashMap();
            map4.put("$$_ignore", "1");
            com.quick.qt.analytics.b.b().a(f23947h, f23945f, map4, -1L, map3, null, null);
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c() {
        if (UMUtils.isMainProgress(f23947h)) {
            e();
            if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                Context context = f23947h;
                UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public static void a(boolean z10) {
        f23946g = z10;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    private void a(Map<String, Object> map) {
        if (ae.d()) {
            map.put(c, 1);
        } else {
            map.put(c, 0);
        }
    }

    private static void b(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + f23943d);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context) {
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(filesDir.getAbsolutePath());
        sb2.append(File.separator);
        sb2.append(f23943d);
        return !new File(sb2.toString()).exists();
    }
}
