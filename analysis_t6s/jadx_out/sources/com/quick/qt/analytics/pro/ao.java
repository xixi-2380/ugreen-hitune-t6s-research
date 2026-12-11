package com.quick.qt.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class ao implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24000a = "";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f24001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f24002b;

        public IBinder a() throws InterruptedException {
            if (this.f24001a) {
                throw new IllegalStateException();
            }
            this.f24001a = true;
            return this.f24002b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f24002b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        private a() {
            this.f24001a = false;
            this.f24002b = new LinkedBlockingQueue<>();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class b extends com.quick.qt.analytics.pro.a.b {
        @Override // com.quick.qt.analytics.pro.a
        public void a(int i3, long j, boolean z10, float f10, double d10, String str) throws RemoteException {
        }

        private b() {
        }

        @Override // com.quick.qt.analytics.pro.a
        public void a(int i3, Bundle bundle) throws RemoteException {
            if (i3 != 0 || bundle == null) {
                return;
            }
            String string = bundle.getString(c.f24004b);
            if (ao.c(string)) {
                String unused = ao.f24000a = string;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f24003a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f24004b = "oa_id_flag";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str) {
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("00000000-0000-0000-0000-000000000000")) ? false : true;
    }

    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!Boolean.parseBoolean(Settings.Secure.getString(context.getContentResolver(), "oaid_limit_state"))) {
                String string = Settings.Global.getString(context.getContentResolver(), "oaid");
                if (c(string)) {
                    f24000a = string;
                    return string;
                }
            }
        } catch (Throwable unused) {
        }
        a aVar = new a();
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        if (context.bindService(intent, aVar, 1)) {
            try {
                com.quick.qt.analytics.pro.b.AbstractBinderC0121b.a(aVar.a()).a(new b());
                return f24000a;
            } catch (Exception unused2) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }
}
