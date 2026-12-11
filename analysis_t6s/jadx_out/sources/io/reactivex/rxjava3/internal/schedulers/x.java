package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends Nb.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityBlockingQueue f33074a = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f33075b = new AtomicInteger();
    public final AtomicInteger c = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f33076d;

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b a(Runnable runnable) {
        return f(runnable, Nb.x.a(TimeUnit.MILLISECONDS));
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j) + Nb.x.a(TimeUnit.MILLISECONDS);
        return f(new v(runnable, this, millis), millis);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f33076d = true;
    }

    public final io.reactivex.rxjava3.disposables.b f(Runnable runnable, long j) {
        if (this.f33076d) {
            return EmptyDisposable.INSTANCE;
        }
        w wVar = new w(runnable, Long.valueOf(j), this.c.incrementAndGet());
        this.f33074a.add(wVar);
        if (this.f33075b.getAndIncrement() != 0) {
            return io.reactivex.rxjava3.disposables.b.d(new f(2, this, wVar));
        }
        int iAddAndGet = 1;
        while (!this.f33076d) {
            w wVar2 = (w) this.f33074a.poll();
            if (wVar2 == null) {
                iAddAndGet = this.f33075b.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return EmptyDisposable.INSTANCE;
                }
            } else if (!wVar2.f33073d) {
                wVar2.f33071a.run();
            }
        }
        this.f33074a.clear();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33076d;
    }
}
