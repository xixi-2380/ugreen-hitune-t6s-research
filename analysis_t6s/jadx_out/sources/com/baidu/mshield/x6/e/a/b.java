package com.baidu.mshield.x6.e.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f18567a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f18568b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18569d;

    public b() {
        this(5);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.c + this.f18568b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i3 = this.f18569d;
        if (i3 != 5) {
            thread.setPriority(i3);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }

    public b(int i3) {
        this.f18568b = new AtomicInteger(1);
        System.getSecurityManager();
        this.c = "fin-" + f18567a.getAndIncrement() + "-thread-";
        this.f18569d = i3;
    }
}
