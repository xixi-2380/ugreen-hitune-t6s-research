package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class o extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f16023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f16024b;
    private boolean c;

    public o() {
        this.f16023a = null;
        this.f16024b = new Object();
        this.c = false;
    }

    public void a() {
        if (b.f16000a) {
            b.a("Looper thread quit()");
        }
        Handler handler = this.f16023a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f16023a.getLooper().quit();
    }

    public void b() {
        synchronized (this.f16024b) {
            try {
                if (!this.c) {
                    this.f16024b.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    public void c() {
        synchronized (this.f16024b) {
            this.c = true;
            this.f16024b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f16023a = new Handler();
        if (b.f16000a) {
            b.a("new Handler() finish!!");
        }
        Looper.loop();
        if (b.f16000a) {
            b.a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }

    public o(String str) {
        super(str);
        this.f16023a = null;
        this.f16024b = new Object();
        this.c = false;
    }
}
