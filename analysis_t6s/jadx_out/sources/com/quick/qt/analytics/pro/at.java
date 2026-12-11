package com.quick.qt.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class at implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24014a = false;

    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f24014a) {
            Ge.c cVar = Ge.b.f2349a;
            Context applicationContext = context.getApplicationContext();
            cVar.getClass();
            G2.a.f2108d = Ge.c.a(applicationContext);
            G2.a.c = true;
            this.f24014a = true;
        }
        if (!G2.a.c) {
            throw new RuntimeException("SDK Need Init First!");
        }
        boolean z10 = G2.a.f2108d;
        ay.a("getOAID", "isSupported", Boolean.valueOf(z10));
        if (!z10) {
            return null;
        }
        if (!G2.a.c) {
            throw new RuntimeException("SDK Need Init First!");
        }
        Ge.c cVar2 = Ge.b.f2349a;
        Context applicationContext2 = context.getApplicationContext();
        synchronized (cVar2) {
            try {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot run on MainThread");
                }
                if (cVar2.f2350a != null) {
                    try {
                        return cVar2.b(applicationContext2);
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                        return "";
                    }
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                if (applicationContext2.bindService(intent, cVar2.f2353e, 1)) {
                    synchronized (cVar2.f2352d) {
                        try {
                            cVar2.f2352d.wait(3000L);
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                if (cVar2.f2350a == null) {
                    return "";
                }
                try {
                    return cVar2.b(applicationContext2);
                } catch (RemoteException e12) {
                    e12.printStackTrace();
                    return "";
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
