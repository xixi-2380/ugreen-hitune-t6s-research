package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableCreate$BaseEmitter<T> extends AtomicLong implements Nb.h, Ae.d {
    private static final long serialVersionUID = 7326289992464377023L;
    final Ae.c downstream;
    final SequentialDisposable serial = new SequentialDisposable();

    public FlowableCreate$BaseEmitter(Ae.c cVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public final void cancel() {
        this.serial.dispose();
        onUnsubscribed();
    }

    public void completeDownstream() {
        if (isCancelled()) {
            return;
        }
        try {
            this.downstream.onComplete();
        } finally {
            this.serial.dispose();
        }
    }

    public boolean errorDownstream(Throwable th) {
        if (isCancelled()) {
            return false;
        }
        try {
            this.downstream.onError(th);
            return true;
        } finally {
            this.serial.dispose();
        }
    }

    public final boolean isCancelled() {
        return this.serial.isDisposed();
    }

    @Override // Nb.f
    public void onComplete() {
        completeDownstream();
    }

    @Override // Nb.f
    public final void onError(Throwable th) {
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
        }
        if (signalError(th)) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.f
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // Ae.d
    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
            onRequested();
        }
    }

    public final long requested() {
        return get();
    }

    public final Nb.h serialize() {
        return new FlowableCreate$SerializedEmitter(this);
    }

    public final void setCancellable(Ob.f fVar) {
        setDisposable(new CancellableDisposable(fVar));
    }

    public final void setDisposable(io.reactivex.rxjava3.disposables.b bVar) {
        this.serial.update(bVar);
    }

    public boolean signalError(Throwable th) {
        return errorDownstream(th);
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return D0.c.l(getClass().getSimpleName(), "{", super.toString(), "}");
    }

    public final boolean tryOnError(Throwable th) {
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("tryOnError called with a null Throwable.");
        }
        return signalError(th);
    }

    public void onRequested() {
    }

    public void onUnsubscribed() {
    }
}
