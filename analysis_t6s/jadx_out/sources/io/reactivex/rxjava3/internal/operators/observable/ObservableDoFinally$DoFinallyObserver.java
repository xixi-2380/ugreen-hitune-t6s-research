package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableDoFinally$DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Nb.t {
    private static final long serialVersionUID = 4109457741734051389L;
    final Nb.t downstream;
    final Ob.a onFinally;

    /* JADX INFO: renamed from: qd, reason: collision with root package name */
    io.reactivex.rxjava3.operators.b f32876qd;
    boolean syncFused;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableDoFinally$DoFinallyObserver(Nb.t tVar, Ob.a aVar) {
        this.downstream = tVar;
        this.onFinally = aVar;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public void clear() {
        this.f32876qd.clear();
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.f32876qd.isEmpty();
    }

    @Override // Nb.t
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                this.f32876qd = (io.reactivex.rxjava3.operators.b) bVar;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public T poll() throws Throwable {
        T t3 = (T) this.f32876qd.poll();
        if (t3 == null && this.syncFused) {
            runFinally();
        }
        return t3;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        io.reactivex.rxjava3.operators.b bVar = this.f32876qd;
        if (bVar == null || (i3 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = bVar.requestFusion(i3);
        if (iRequestFusion != 0) {
            this.syncFused = iRequestFusion == 1;
        }
        return iRequestFusion;
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
    }
}
