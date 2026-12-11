package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableRefCount$RefCountObserver<T> extends AtomicBoolean implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7419642935409022375L;
    final ObservableRefCount$RefConnection connection;
    final Nb.t downstream;
    final U parent;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableRefCount$RefCountObserver(Nb.t tVar, U u3, ObservableRefCount$RefConnection observableRefCount$RefConnection) {
        this.downstream = tVar;
        this.parent = u3;
        this.connection = observableRefCount$RefConnection;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
        if (compareAndSet(false, true)) {
            U u3 = this.parent;
            ObservableRefCount$RefConnection observableRefCount$RefConnection = this.connection;
            synchronized (u3) {
                try {
                    ObservableRefCount$RefConnection observableRefCount$RefConnection2 = u3.c;
                    if (observableRefCount$RefConnection2 != null && observableRefCount$RefConnection2 == observableRefCount$RefConnection) {
                        long j = observableRefCount$RefConnection.subscriberCount - 1;
                        observableRefCount$RefConnection.subscriberCount = j;
                        if (j == 0 && observableRefCount$RefConnection.connected) {
                            u3.v(observableRefCount$RefConnection);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.t
    public void onComplete() {
        if (compareAndSet(false, true)) {
            this.parent.u(this.connection);
            this.downstream.onComplete();
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.parent.u(this.connection);
            this.downstream.onError(th);
        }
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
