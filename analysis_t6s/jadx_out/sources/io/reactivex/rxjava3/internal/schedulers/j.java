package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements Callable, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask f33041f = new FutureTask(io.reactivex.rxjava3.internal.functions.c.f32732b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f33042a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f33044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f33045e;
    public final AtomicReference c = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33043b = new AtomicReference();

    public j(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f33042a = runnable;
        this.f33044d = scheduledExecutorService;
    }

    public final void a(Future future) {
        while (true) {
            AtomicReference atomicReference = this.c;
            Future future2 = (Future) atomicReference.get();
            if (future2 == f33041f) {
                future.cancel(this.f33045e != Thread.currentThread());
                return;
            } else {
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f33045e = Thread.currentThread();
        try {
            this.f33042a.run();
            this.f33045e = null;
            Future futureSubmit = this.f33044d.submit(this);
            AtomicReference atomicReference = this.f33043b;
            loop0: while (true) {
                Future future = (Future) atomicReference.get();
                if (future != f33041f) {
                    while (!atomicReference.compareAndSet(future, futureSubmit)) {
                        if (atomicReference.get() != future) {
                        }
                    }
                    break loop0;
                }
                futureSubmit.cancel(this.f33045e != Thread.currentThread());
                break;
            }
            return null;
        } catch (Throwable th) {
            this.f33045e = null;
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            throw th;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        AtomicReference atomicReference = this.c;
        FutureTask futureTask = f33041f;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f33045e != Thread.currentThread());
        }
        Future future2 = (Future) this.f33043b.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f33045e != Thread.currentThread());
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c.get() == f33041f;
    }
}
