package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableBuffer$BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -8223395059921494546L;
    final Ob.j bufferSupplier;
    final ArrayDeque<U> buffers = new ArrayDeque<>();
    final int count;
    final Nb.t downstream;
    long index;
    final int skip;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableBuffer$BufferSkipObserver(Nb.t tVar, int i3, int i10, Ob.j jVar) {
        this.downstream = tVar;
        this.count = i3;
        this.skip = i10;
        this.bufferSupplier = jVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.t
    public void onComplete() {
        while (!this.buffers.isEmpty()) {
            this.downstream.onNext(this.buffers.poll());
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.buffers.clear();
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        long j = this.index;
        this.index = 1 + j;
        if (j % ((long) this.skip) == 0) {
            try {
                Object obj = this.bufferSupplier.get();
                if (obj == null) {
                    throw io.reactivex.rxjava3.internal.util.d.b("The bufferSupplier returned a null Collection.");
                }
                Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
                this.buffers.offer((U) ((Collection) obj));
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                this.buffers.clear();
                this.upstream.dispose();
                this.downstream.onError(th2);
                return;
            }
        }
        Iterator<U> it = this.buffers.iterator();
        while (it.hasNext()) {
            U next = it.next();
            next.add(t3);
            if (this.count <= next.size()) {
                it.remove();
                this.downstream.onNext(next);
            }
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
