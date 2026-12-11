package com.quick.qt.analytics;

import android.content.Context;
import com.quick.qt.analytics.pro.u;
import com.quick.qt.commonsdk.framework.UMLogDataProtocol;
import com.quick.qt.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f23717a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final CoreProtocol f23718a = new CoreProtocol();

        private a() {
        }
    }

    public static CoreProtocol getInstance(Context context) {
        if (f23717a == null && context != null) {
            f23717a = context.getApplicationContext();
        }
        return a.f23718a;
    }

    @Override // com.quick.qt.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        u.a(f23717a).a();
    }

    @Override // com.quick.qt.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        u.a(f23717a).b();
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        u.a(f23717a).a(obj);
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return u.a(f23717a).a(j);
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i3) {
        u.a(f23717a).a(obj, i3);
    }

    private CoreProtocol() {
    }
}
