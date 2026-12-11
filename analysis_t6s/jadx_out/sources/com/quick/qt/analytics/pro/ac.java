package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.quick.qt.analytics.process.UMProcessDBDatasSender;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ac implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23933a = "$$_app_end";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23934b = "duration";
    private static Context c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f23935d = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ac f23936i = new ac();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f23937e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23938f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23939g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23940h = false;

    private ac() {
        c = UMGlobalContext.getAppContext();
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a() {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void d(Activity activity) {
    }

    public static ac d() {
        return f23936i;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void a(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b(Activity activity, Bundle bundle) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void c() {
        this.f23937e = SystemClock.elapsedRealtime();
    }

    public void a(boolean z10) {
        f23935d = z10;
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void b() {
        a(SystemClock.elapsedRealtime() - this.f23937e);
        this.f23938f = SystemClock.elapsedRealtime();
    }

    private void a(long j) {
        Context context = c;
        if (context == null || f23935d) {
            return;
        }
        if (this.f23939g) {
            this.f23939g = false;
            this.f23940h = UMUtils.isMainProgress(context);
        }
        if (this.f23940h) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ekv 1010: ForegroundStay : " + j);
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(j));
            map.put("track_type", Integer.toString(1));
            HashMap map2 = new HashMap();
            map2.put("$$_ignore", "1");
            com.quick.qt.analytics.b.b().a(c, f23933a, map2, -1L, map, null, null);
            if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                Context context2 = c;
                UMWorkDispatch.sendEvent(context2, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void e(Activity activity) {
    }

    @Override // com.quick.qt.analytics.pro.bf
    public void f(Activity activity) {
    }
}
