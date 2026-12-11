package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleTimeout$TimeoutMainObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, Runnable, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 37497744973048446L;
    final A downstream;
    final TimeoutFallbackObserver<T> fallback;
    C other;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> task = new AtomicReference<>();
    final long timeout;
    final TimeUnit unit;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class TimeoutFallbackObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A {
        private static final long serialVersionUID = 2071387740092105509L;
        final A downstream;

        public TimeoutFallbackObserver(A a2) {
            this.downstream = a2;
        }

        @Override // Nb.A
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // Nb.A
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // Nb.A
        public void onSuccess(T t3) {
            this.downstream.onSuccess(t3);
        }
    }

    public SingleTimeout$TimeoutMainObserver(A a2, C c, long j, TimeUnit timeUnit) {
        this.downstream = a2;
        this.other = c;
        this.timeout = j;
        this.unit = timeUnit;
        if (c != null) {
            this.fallback = new TimeoutFallbackObserver<>(a2);
        } else {
            this.fallback = null;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.task);
        TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
        if (timeoutFallbackObserver != null) {
            DisposableHelper.dispose(timeoutFallbackObserver);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            DisposableHelper.dispose(this.task);
            this.downstream.onError(th);
        }
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            return;
        }
        DisposableHelper.dispose(this.task);
        this.downstream.onSuccess(t3);
    }

    @Override // java.lang.Runnable
    public void run() {
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            return;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        C c = this.other;
        if (c == null) {
            this.downstream.onError(new TimeoutException(io.reactivex.rxjava3.internal.util.d.e(this.timeout, this.unit)));
            return;
        }
        this.other = null;
        ((y) c).e(this.fallback);
    }
}
