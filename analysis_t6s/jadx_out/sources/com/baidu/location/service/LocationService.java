package com.baidu.location.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.b.aa;
import com.baidu.location.b.b;
import com.baidu.location.b.c;
import com.baidu.location.b.l;
import com.baidu.location.b.p;
import com.baidu.location.b.w;
import com.baidu.location.b.x;
import com.baidu.location.b.z;
import com.baidu.location.c.h;
import com.baidu.location.d.g;
import com.baidu.location.d.m;
import com.baidu.location.developerextra.Battery;
import com.baidu.location.developerextra.d;
import com.baidu.location.e.o;
import com.baidu.location.f;
import com.baidu.location.indoor.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class LocationService extends Service implements LLSInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static a f17242a;
    public static long c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f17243g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Messenger f17244b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Looper f17245d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f17246e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17247f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17248h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17249i = true;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LocationService> f17250a;

        public a(Looper looper, LocationService locationService) {
            super(looper);
            this.f17250a = new WeakReference<>(locationService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LocationService locationService = this.f17250a.get();
            if (locationService == null) {
                return;
            }
            if (f.isServing) {
                int i3 = message.what;
                if (i3 == 11) {
                    locationService.a(message);
                } else if (i3 == 12) {
                    locationService.b(message);
                } else if (i3 == 15) {
                    locationService.c(message);
                } else if (i3 == 22) {
                    p.c().b(message);
                } else if (i3 == 28) {
                    p.c().a(true, true);
                } else if (i3 == 41) {
                    p.c().j();
                } else if (i3 == 114) {
                    Object obj = message.obj;
                    if (obj != null) {
                        n.a().a((Bundle) obj);
                    }
                } else if (i3 == 401) {
                    try {
                        message.getData();
                    } catch (Exception unused) {
                    }
                } else if (i3 == 406) {
                    l.a().e();
                } else if (i3 != 705) {
                    switch (i3) {
                        case 110:
                            n.a().c();
                            break;
                        case 111:
                            n.a().d();
                            break;
                        case 112:
                            n.a().b();
                            break;
                    }
                } else {
                    b.a().a(message.getData().getBoolean("foreground"));
                }
            }
            if (message.what == 1) {
                locationService.d();
            }
            if (message.what == 0) {
                locationService.c();
            }
            super.handleMessage(message);
        }
    }

    public static long b() {
        return f17243g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        d.a().b();
        com.baidu.location.e.b.a();
        c.a().a(f.getServiceContext());
        try {
            aa.a().e();
        } catch (Exception unused) {
        }
        l.a().b();
        g.a().b();
        com.baidu.location.d.b.a().b();
        p.c().d();
        com.baidu.location.c.a.a().c();
        Battery.a().b();
        com.baidu.location.developerextra.f.a().b();
        com.baidu.location.developerextra.a.a().b();
        m.a().c();
        this.f17248h = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        g.a().e();
        m.a().e();
        if (this.f17249i) {
            h.a().n();
        }
        aa.a().f();
        d.a().c();
        Battery.a().c();
        com.baidu.location.developerextra.b.a().c();
        com.baidu.location.developerextra.a.a().c();
        com.baidu.location.b.d.a().b();
        com.baidu.location.d.b.a().c();
        p.c().e();
        n.a().d();
        l.a().c();
        if (this.f17249i) {
            z.d();
        }
        b.a().b();
        try {
            x.a().d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f17248h = 4;
        if (this.f17247f) {
            return;
        }
        Process.killProcess(Process.myPid());
    }

    @Override // com.baidu.location.LLSInterface
    public double getVersion() {
        return 9.401000022888184d;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public IBinder onBind(Intent intent) {
        boolean z10;
        String string;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            com.baidu.location.e.b.f16808h = extras.getString("key");
            com.baidu.location.e.b.f16807g = extras.getString(TmpConstant.KEY_SIGN_VALUE);
            this.f17247f = extras.getBoolean("kill_process");
            z10 = extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
        } else {
            z10 = false;
            string = null;
        }
        if (string != null) {
            com.baidu.location.a.a.a().a(f.getServiceContext(), string);
        }
        com.baidu.location.a.a.a().a(f.getServiceContext());
        if (!z10) {
            Thread.setDefaultUncaughtExceptionHandler(com.baidu.location.developerextra.f.a());
        }
        return this.f17244b.getBinder();
    }

    @Override // com.baidu.location.LLSInterface
    public void onCreate(Context context) {
        LBSAuthManager.getInstance(f.getServiceContext()).setPrivacyMode(true);
        try {
            o.aw = context.getPackageName();
        } catch (Exception unused) {
        }
        f17243g = System.currentTimeMillis();
        HandlerThread handlerThreadA = w.a();
        this.f17246e = handlerThreadA;
        if (handlerThreadA != null) {
            this.f17245d = handlerThreadA.getLooper();
        }
        f17242a = this.f17245d == null ? new a(Looper.getMainLooper(), this) : new a(this.f17245d, this);
        c = System.currentTimeMillis();
        this.f17244b = new Messenger(f17242a);
        f17242a.sendEmptyMessage(0);
        this.f17248h = 1;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onDestroy() {
        try {
            f17242a.sendEmptyMessage(1);
        } catch (Exception unused) {
            Log.d("baidu_location_service", "baidu location service stop exception...");
            this.f17249i = false;
            d();
            Process.killProcess(Process.myPid());
        }
        this.f17248h = 3;
        new Handler(Looper.getMainLooper()).postDelayed(new com.baidu.location.service.a(this, new WeakReference(this)), 1000L);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public int onStartCommand(Intent intent, int i3, int i10) {
        return 2;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onTaskRemoved(Intent intent) {
        Log.d("baidu_location_service", "baidu location service remove task...");
    }

    @Override // com.baidu.location.LLSInterface
    public boolean onUnBind(Intent intent) {
        return false;
    }

    public static Handler a() {
        return f17242a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        b.a().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        b.a().c(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        b.a().a(message);
        h.a();
        d.a().d();
    }
}
