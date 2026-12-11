package com.aliyun.alink.h2.utils;

import androidx.media3.common.d;
import com.aliyun.alink.h2.b.a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ThreadPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ExecutorService f15138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f15139b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DefaultThreadFactory implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f15140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ThreadGroup f15141b;
        private final AtomicInteger c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f15142d;

        public DefaultThreadFactory() {
            AtomicInteger atomicInteger = new AtomicInteger(1);
            this.f15140a = atomicInteger;
            this.c = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            this.f15141b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f15142d = "Shared-" + atomicInteger.getAndIncrement() + "-t-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f15141b, runnable, this.f15142d + this.c.getAndIncrement());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }
    }

    private static void a() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a.a("ThreadPool", "ThreadPoolcore maybe <0 which will cause crash in specific platform: " + iAvailableProcessors);
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        int iMax = Math.max(4, iAvailableProcessors);
        int iMin = Math.min(10, iAvailableProcessors * 2);
        int i3 = iMin < iMax ? iMin : iMax;
        StringBuilder sbL = d.l(i3, iMin, "ThreadPool Start a ThreadPool with scale between ", " -> ", "and core:");
        sbL.append(iAvailableProcessors);
        a.a("ThreadPool", sbL.toString());
        f15138a = new ThreadPoolExecutor(i3, iMin, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());
        f15139b = new ScheduledThreadPoolExecutor(i3, new DefaultThreadFactory());
    }

    public static void execute(Runnable runnable) {
        if (f15138a == null) {
            a();
        }
        f15138a.execute(runnable);
    }

    public static <T> Future<T> schedule(Callable<T> callable, long j, TimeUnit timeUnit) {
        if (f15139b == null) {
            a();
        }
        return f15139b.schedule(callable, j, timeUnit);
    }

    public static ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (f15139b == null) {
            a();
        }
        return f15139b.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    public static Future<?> submit(Runnable runnable) {
        if (f15138a == null) {
            a();
        }
        return f15138a.submit(runnable);
    }

    public static <T> Future<T> submit(Callable<T> callable) {
        if (f15138a == null) {
            a();
        }
        return f15138a.submit(callable);
    }
}
