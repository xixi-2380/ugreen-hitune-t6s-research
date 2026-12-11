package com.baidu.mshield.x6.e;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f18573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f18574b;

    public c() {
        super("BackgroundThread", 10);
    }

    public static void a() {
        if (f18573a == null) {
            f18573a = new c();
            f18573a.start();
            f18574b = new Handler(f18573a.getLooper());
        }
    }

    public static Handler b() {
        Handler handler;
        try {
            synchronized (c.class) {
                a();
                handler = f18574b;
            }
            return handler;
        } catch (Throwable th) {
            f.a(th);
            return f18574b;
        }
    }
}
