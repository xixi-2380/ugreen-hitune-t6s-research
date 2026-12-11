package com.baidu.location.developerextra;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import com.baidu.location.b.p;
import com.baidu.location.e.o;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f16748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16749b = false;
    private Handler c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AlarmManager f16750d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f16751e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PendingIntent f16752f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16753g = 0;

    public class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (b.this.f16749b && intent.getAction().equals("com.baidu.location.autonotifyloc_9.4.0.1") && b.this.c != null) {
                b.this.f16752f = null;
                b.this.c.sendEmptyMessage(1);
            }
        }

        public /* synthetic */ a(b bVar, c cVar) {
            this();
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (System.currentTimeMillis() - this.f16753g < 1000) {
            return;
        }
        PendingIntent pendingIntent = this.f16752f;
        if (pendingIntent != null) {
            this.f16750d.cancel(pendingIntent);
            this.f16752f = null;
        }
        if (this.f16752f == null) {
            this.f16752f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.4.0.1"), 201326592);
            this.f16750d.set(0, System.currentTimeMillis() + ((long) o.f16884W), this.f16752f);
        }
        Message message = new Message();
        message.what = 22;
        if (System.currentTimeMillis() - this.f16753g < o.f16885X) {
            return;
        }
        this.f16753g = System.currentTimeMillis();
        if (com.baidu.location.d.g.a().k()) {
            return;
        }
        p.c().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f16749b) {
            try {
                PendingIntent pendingIntent = this.f16752f;
                if (pendingIntent != null) {
                    this.f16750d.cancel(pendingIntent);
                    this.f16752f = null;
                }
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.f16751e);
            } catch (Exception unused) {
            }
            this.f16750d = null;
            this.f16751e = null;
            this.c = null;
            this.f16749b = false;
        }
    }

    public void b() {
        if (!this.f16749b && o.f16884W >= 10000) {
            if (this.c == null) {
                this.c = new c(this);
            }
            this.f16750d = (AlarmManager) com.baidu.location.f.getServiceContext().getSystemService("alarm");
            this.f16751e = new a(this, null);
            com.baidu.location.f.getServiceContext().registerReceiver(this.f16751e, new IntentFilter("com.baidu.location.autonotifyloc_9.4.0.1"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f16752f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.4.0.1"), 201326592);
            this.f16750d.set(0, System.currentTimeMillis() + ((long) o.f16884W), this.f16752f);
            this.f16749b = true;
            this.f16753g = System.currentTimeMillis();
        }
    }

    public void c() {
        Handler handler;
        if (this.f16749b && (handler = this.c) != null) {
            handler.sendEmptyMessage(2);
        }
    }

    public void e() {
        Handler handler;
        if (this.f16749b && (handler = this.c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    public static synchronized b a() {
        try {
            if (f16748a == null) {
                f16748a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16748a;
    }

    public void d() {
        Handler handler;
        if (this.f16749b && (handler = this.c) != null) {
            handler.sendEmptyMessage(1);
        }
    }
}
