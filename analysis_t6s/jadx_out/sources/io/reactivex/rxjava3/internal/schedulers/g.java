package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends Nb.w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f33036a;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f33038d = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.rxjava3.disposables.a f33039e = new io.reactivex.rxjava3.disposables.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.internal.queue.a f33037b = new io.reactivex.rxjava3.internal.queue.a();

    public g(Executor executor) {
        this.f33036a = executor;
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b a(Runnable runnable) {
        if (this.c) {
            return EmptyDisposable.INSTANCE;
        }
        ExecutorScheduler$ExecutorWorker$BooleanRunnable executorScheduler$ExecutorWorker$BooleanRunnable = new ExecutorScheduler$ExecutorWorker$BooleanRunnable(runnable);
        this.f33037b.offer(executorScheduler$ExecutorWorker$BooleanRunnable);
        if (this.f33038d.getAndIncrement() != 0) {
            return executorScheduler$ExecutorWorker$BooleanRunnable;
        }
        try {
            this.f33036a.execute(this);
            return executorScheduler$ExecutorWorker$BooleanRunnable;
        } catch (RejectedExecutionException e10) {
            this.c = true;
            this.f33037b.clear();
            com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return a(runnable);
        }
        if (this.c) {
            return EmptyDisposable.INSTANCE;
        }
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new H4.j(8, this, sequentialDisposable2, runnable), this.f33039e);
        this.f33039e.b(scheduledRunnable);
        Executor executor = this.f33036a;
        if (executor instanceof ScheduledExecutorService) {
            try {
                scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
            } catch (RejectedExecutionException e10) {
                this.c = true;
                com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            scheduledRunnable.setFuture(new e(h.f33040a.f(scheduledRunnable, j, timeUnit)));
        }
        sequentialDisposable.replace(scheduledRunnable);
        return sequentialDisposable2;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f33039e.dispose();
        if (this.f33038d.getAndIncrement() == 0) {
            this.f33037b.clear();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.reactivex.rxjava3.internal.queue.a aVar = this.f33037b;
        int iAddAndGet = 1;
        while (!this.c) {
            while (true) {
                Runnable runnable = (Runnable) aVar.poll();
                if (runnable == null) {
                    break;
                }
                runnable.run();
                if (this.c) {
                    aVar.clear();
                    return;
                }
            }
            if (this.c) {
                aVar.clear();
                return;
            } else {
                iAddAndGet = this.f33038d.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        aVar.clear();
    }
}
