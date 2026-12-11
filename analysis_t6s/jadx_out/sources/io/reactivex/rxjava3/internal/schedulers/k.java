package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f33047b;
    public final io.reactivex.rxjava3.disposables.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f33048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledFuture f33049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThreadFactory f33050f;

    public k(ThreadFactory threadFactory, long j, TimeUnit timeUnit) {
        k kVar;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.f33046a = nanos;
        this.f33047b = new ConcurrentLinkedQueue();
        this.c = new io.reactivex.rxjava3.disposables.a();
        this.f33050f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, n.f33055e);
            kVar = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(kVar, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            kVar = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        kVar.f33048d = scheduledExecutorServiceNewScheduledThreadPool;
        kVar.f33049e = scheduledFutureScheduleWithFixedDelay;
    }

    public final void a() {
        this.c.dispose();
        ScheduledFuture scheduledFuture = this.f33049e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = this.f33048d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<m> concurrentLinkedQueue = this.f33047b;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (m mVar : concurrentLinkedQueue) {
            if (mVar.c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(mVar)) {
                this.c.a(mVar);
            }
        }
    }
}
