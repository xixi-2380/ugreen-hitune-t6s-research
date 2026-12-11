package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import Nb.x;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableDelay$Delay extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0243c, Runnable, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 465972761105851022L;
    final long delay;
    final boolean delayError;
    final InterfaceC0243c downstream;
    Throwable error;
    final x scheduler;
    final TimeUnit unit;

    public CompletableDelay$Delay(InterfaceC0243c interfaceC0243c, long j, TimeUnit timeUnit, x xVar, boolean z10) {
        this.downstream = interfaceC0243c;
        this.delay = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
        this.delayError = z10;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        DisposableHelper.replace(this, this.scheduler.f(this, this.delay, this.unit));
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.error = th;
        DisposableHelper.replace(this, this.scheduler.f(this, this.delayError ? this.delay : 0L, this.unit));
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th = this.error;
        this.error = null;
        if (th != null) {
            this.downstream.onError(th);
        } else {
            this.downstream.onComplete();
        }
    }
}
