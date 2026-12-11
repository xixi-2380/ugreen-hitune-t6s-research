package com.baidu.xclient.gdid.e;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class b extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f19218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f19219b;

    public b() {
        super("BackgroundThread", 10);
    }

    public static void a() {
        if (f19218a == null) {
            b bVar = new b();
            f19218a = bVar;
            bVar.start();
            f19219b = new Handler(f19218a.getLooper());
        }
    }

    public static b b() {
        b bVar;
        synchronized (b.class) {
            a();
            bVar = f19218a;
        }
        return bVar;
    }

    public static Handler c() {
        Handler handler;
        synchronized (b.class) {
            a();
            handler = f19219b;
        }
        return handler;
    }

    public void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            c().post(runnable);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
