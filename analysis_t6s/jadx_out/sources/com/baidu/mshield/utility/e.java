package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f18440a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f18441b = new HandlerThread("rp_th", 10);
    public Handler c;

    public e() {
        b();
        this.c = new Handler(this.f18441b.getLooper());
    }

    public static Looper a() {
        return f18440a.c.getLooper();
    }

    public final void b() {
        this.f18441b.start();
    }
}
