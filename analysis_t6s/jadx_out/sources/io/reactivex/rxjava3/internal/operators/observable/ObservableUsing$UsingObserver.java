package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableUsing$UsingObserver<T, D> extends AtomicBoolean implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 5904473792286235046L;
    final Ob.g disposer;
    final Nb.t downstream;
    final boolean eager;
    final D resource;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableUsing$UsingObserver(Nb.t tVar, D d10, Ob.g gVar, boolean z10) {
        this.downstream = tVar;
        this.resource = d10;
        this.disposer = gVar;
        this.eager = z10;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.eager) {
            disposeResource();
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        } else {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            disposeResource();
        }
    }

    public void disposeResource() {
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }

    @Override // Nb.t
    public void onComplete() {
        if (!this.eager) {
            this.downstream.onComplete();
            disposeResource();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                this.downstream.onError(th);
                return;
            }
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (!this.eager) {
            this.downstream.onError(th);
            disposeResource();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                th = new CompositeException(th, th2);
            }
        }
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
