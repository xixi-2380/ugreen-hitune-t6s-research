package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends Nb.w implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f33052b;
    public final m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f33053d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.rxjava3.disposables.a f33051a = new io.reactivex.rxjava3.disposables.a();

    public l(k kVar) {
        m mVar;
        m mVar2;
        this.f33052b = kVar;
        if (kVar.c.f32726b) {
            mVar2 = n.f33058h;
        } else {
            do {
                if (kVar.f33047b.isEmpty()) {
                    mVar = new m(kVar.f33050f);
                    kVar.c.b(mVar);
                    break;
                }
                mVar = (m) kVar.f33047b.poll();
            } while (mVar == null);
            mVar2 = mVar;
        }
        this.c = mVar2;
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f33051a.f32726b ? EmptyDisposable.INSTANCE : this.c.f(runnable, j, timeUnit, this.f33051a);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f33053d.compareAndSet(false, true)) {
            this.f33051a.dispose();
            if (n.f33059i) {
                this.c.f(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            k kVar = this.f33052b;
            kVar.getClass();
            long jNanoTime = System.nanoTime() + kVar.f33046a;
            m mVar = this.c;
            mVar.c = jNanoTime;
            kVar.f33047b.offer(mVar);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33053d.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f33052b;
        kVar.getClass();
        long jNanoTime = System.nanoTime() + kVar.f33046a;
        m mVar = this.c;
        mVar.c = jNanoTime;
        kVar.f33047b.offer(mVar);
    }
}
