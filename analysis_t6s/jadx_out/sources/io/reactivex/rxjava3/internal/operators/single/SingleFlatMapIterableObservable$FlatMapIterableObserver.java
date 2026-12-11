package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMapIterableObservable$FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements A {
    private static final long serialVersionUID = -8938804753851907758L;
    volatile boolean cancelled;
    final t downstream;
    volatile Iterator<? extends R> it;
    final Ob.h mapper;
    boolean outputFused;
    io.reactivex.rxjava3.disposables.b upstream;

    public SingleFlatMapIterableObservable$FlatMapIterableObserver(t tVar, Ob.h hVar) {
        this.downstream = tVar;
        this.mapper = hVar;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public void clear() {
        this.it = null;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.it == null;
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        t tVar = this.downstream;
        try {
            Iterator<? extends R> it = ((Iterable) this.mapper.apply(t3)).iterator();
            if (!it.hasNext()) {
                tVar.onComplete();
                return;
            }
            if (this.outputFused) {
                this.it = it;
                tVar.onNext(null);
                tVar.onComplete();
                return;
            }
            while (!this.cancelled) {
                try {
                    tVar.onNext(it.next());
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            tVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        tVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    tVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            com.facebook.imagepipeline.nativecode.b.j0(th3);
            this.downstream.onError(th3);
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public R poll() {
        Iterator<? extends R> it = this.it;
        if (it == null) {
            return null;
        }
        R next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.it = null;
        }
        return next;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        if ((i3 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
