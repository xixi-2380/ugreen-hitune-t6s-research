package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindow$WindowSkipObserver<T> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b, Runnable {
    private static final long serialVersionUID = 3366976432059579510L;
    final int capacityHint;
    final long count;
    final Nb.t downstream;
    long firstEmission;
    long index;
    final long skip;
    io.reactivex.rxjava3.disposables.b upstream;
    final ArrayDeque<io.reactivex.rxjava3.subjects.k> windows = new ArrayDeque<>();
    final AtomicBoolean cancelled = new AtomicBoolean();

    public ObservableWindow$WindowSkipObserver(Nb.t tVar, long j, long j2, int i3) {
        this.downstream = tVar;
        this.count = j;
        this.skip = j2;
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
        ArrayDeque<io.reactivex.rxjava3.subjects.k> arrayDeque = this.windows;
        while (!arrayDeque.isEmpty()) {
            arrayDeque.poll().onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        ArrayDeque<io.reactivex.rxjava3.subjects.k> arrayDeque = this.windows;
        while (!arrayDeque.isEmpty()) {
            arrayDeque.poll().onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        C1880n c1880n;
        ArrayDeque<io.reactivex.rxjava3.subjects.k> arrayDeque = this.windows;
        long j = this.index;
        long j2 = this.skip;
        if (j % j2 != 0 || this.cancelled.get()) {
            c1880n = null;
        } else {
            getAndIncrement();
            io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.capacityHint, this);
            c1880n = new C1880n(kVarV);
            arrayDeque.offer(kVarV);
            this.downstream.onNext(c1880n);
        }
        long j3 = this.firstEmission + 1;
        Iterator<io.reactivex.rxjava3.subjects.k> it = arrayDeque.iterator();
        while (it.hasNext()) {
            it.next().onNext(t3);
        }
        if (j3 >= this.count) {
            arrayDeque.poll().onComplete();
            if (arrayDeque.isEmpty() && this.cancelled.get()) {
                return;
            } else {
                this.firstEmission = j3 - j2;
            }
        } else {
            this.firstEmission = j3;
        }
        this.index = j + 1;
        if (c1880n == null || !c1880n.u()) {
            return;
        }
        ((io.reactivex.rxjava3.subjects.k) c1880n.f32955b).onComplete();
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
