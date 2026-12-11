package com.quick.qt.analytics.pro;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class av implements al {
    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) {
        if (context != null) {
            boolean zD = Je.c.e(context) == null ? false : Je.c.d();
            ay.a("getOAID", "isSupported", Boolean.valueOf(zD));
            if (zD && Je.c.e(context) != null) {
                String str = Je.c.f3005g;
                if (str != null) {
                    Je.c.f(0, str);
                    return Je.c.f3005g;
                }
                Object obj = Je.c.f3000a;
                synchronized (obj) {
                    Je.c.c(0);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    try {
                        obj.wait(2000L);
                    } catch (InterruptedException unused) {
                        Log.e("VMS_SDK_Client", "queryId: lock error");
                    }
                    if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                        Log.d("VMS_SDK_Client", "query timeout");
                    }
                }
                if (Je.c.f3002d == null) {
                    Context context2 = Je.c.f3001b;
                    synchronized (Je.c.class) {
                        if (Je.c.f3002d == null) {
                            Je.c cVar = Je.c.j;
                            Je.d dVar = new Je.d(null);
                            dVar.f3020b = cVar;
                            dVar.f3019a = 0;
                            Je.c.f3002d = dVar;
                            context2.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, Je.c.f3002d);
                        }
                    }
                }
                Je.c.f(0, Je.c.f3005g);
                return Je.c.f3005g;
            }
        }
        return null;
    }
}
