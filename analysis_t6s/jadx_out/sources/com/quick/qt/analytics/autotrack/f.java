package com.quick.qt.analytics.autotrack;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.quick.qt.commonsdk.statistics.common.MLog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f23776a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f23777b;
    private Handler c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f23778a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f23778a;
    }

    public void b() {
        this.f23777b.removeCallbacksAndMessages(null);
    }

    public synchronized Handler c() {
        try {
            try {
                if (this.c == null) {
                    this.c = new Handler(Looper.getMainLooper());
                }
            } catch (Exception e10) {
                MLog.e(e10);
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    private f() {
        HandlerThread handlerThread = new HandlerThread(f23776a);
        handlerThread.start();
        this.f23777b = new Handler(handlerThread.getLooper());
    }

    public void a(Runnable runnable) {
        a(runnable, 0L);
    }

    public void a(Runnable runnable, long j) {
        this.f23777b.removeCallbacks(runnable);
        this.f23777b.postDelayed(runnable, j);
    }
}
