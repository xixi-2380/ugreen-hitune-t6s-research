package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class ag implements af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f23953a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.quick.qt.analytics.pro.af
    public void a(long j) {
        this.f23953a = j;
    }

    @Override // com.quick.qt.analytics.pro.af
    public long a() {
        return this.f23953a;
    }

    @Override // com.quick.qt.analytics.pro.af
    public String a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(jCurrentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.quick.qt.analytics.pro.af
    public boolean a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j == 0 || jCurrentTimeMillis - j >= this.f23953a) && j2 > 0 && jCurrentTimeMillis - j2 > this.f23953a;
    }

    @Override // com.quick.qt.analytics.pro.af
    public void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString("session_id", str);
            editorEdit.putLong(aa.f23916b, 0L);
            editorEdit.putLong(aa.f23918e, jCurrentTimeMillis);
            editorEdit.putLong(aa.f23919f, 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
