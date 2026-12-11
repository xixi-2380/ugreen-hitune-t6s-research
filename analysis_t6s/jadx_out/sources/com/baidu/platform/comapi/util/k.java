package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f19063a = Executors.newSingleThreadExecutor(new c("Single"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f19064b = Executors.newFixedThreadPool(4, new c("FixedPool"));
    private static final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ExecutorService f19065d = g.a("DefaultPool");

    public static ExecutorService a() {
        return f19063a;
    }

    public static ExecutorService b() {
        return f19065d;
    }

    public static void a(Runnable runnable, long j) {
        c.postDelayed(runnable, j);
    }
}
