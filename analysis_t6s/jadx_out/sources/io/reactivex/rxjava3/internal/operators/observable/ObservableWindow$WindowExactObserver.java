package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindow$WindowExactObserver<T> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b, Runnable {
    private static final long serialVersionUID = -7481782523886138128L;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final int capacityHint;
    final long count;
    final Nb.t downstream;
    long size;
    io.reactivex.rxjava3.disposables.b upstream;
    io.reactivex.rxjava3.subjects.k window;

    public ObservableWindow$WindowExactObserver(Nb.t tVar, long j, int i3) {
        this.downstream = tVar;
        this.count = j;
        this.capacityHint = i3;
        lazySet(1);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true)) {
            run();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // Nb.t
    public void onComplete() {
        io.reactivex.rxjava3.subjects.k kVar = this.window;
        if (kVar != null) {
            this.window = null;
            kVar.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        io.reactivex.rxjava3.subjects.k kVar = this.window;
        if (kVar != null) {
            this.window = null;
            kVar.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        C1880n c1880n;
        io.reactivex.rxjava3.subjects.k kVarV = this.window;
        if (kVarV != null || this.cancelled.get()) {
            c1880n = null;
        } else {
            getAndIncrement();
            kVarV = io.reactivex.rxjava3.subjects.k.v(this.capacityHint, this);
            this.window = kVarV;
            c1880n = new C1880n(kVarV);
            this.downstream.onNext(c1880n);
        }
        if (kVarV != null) {
            kVarV.onNext(t3);
            long j = this.size + 1;
            this.size = j;
            if (j >= this.count) {
                this.size = 0L;
                this.window = null;
                kVarV.onComplete();
            }
            if (c1880n == null || !c1880n.u()) {
                return;
            }
            this.window = null;
            kVarV.onComplete();
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}
