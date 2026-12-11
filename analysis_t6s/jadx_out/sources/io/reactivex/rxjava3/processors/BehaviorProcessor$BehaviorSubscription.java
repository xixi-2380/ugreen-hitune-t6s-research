package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class BehaviorProcessor$BehaviorSubscription<T> extends AtomicLong implements Ae.d, io.reactivex.rxjava3.internal.util.a {
    private static final long serialVersionUID = 3293175281126227086L;
    volatile boolean cancelled;
    final Ae.c downstream;
    boolean emitting;
    boolean fastPath;
    long index;
    boolean next;
    io.reactivex.rxjava3.internal.util.b queue;
    final b state;

    public BehaviorProcessor$BehaviorSubscription(Ae.c cVar, b bVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        throw null;
    }

    public void emitFirst() {
        if (this.cancelled) {
            return;
        }
        synchronized (this) {
            try {
                if (this.cancelled) {
                    return;
                }
                if (!this.next) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void emitLoop() {
        io.reactivex.rxjava3.internal.util.b bVar;
        while (!this.cancelled) {
            synchronized (this) {
                try {
                    bVar = this.queue;
                    if (bVar == null) {
                        this.emitting = false;
                        return;
                    }
                    this.queue = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            bVar.c(this);
        }
    }

    public void emitNext(Object obj, long j) {
        if (this.cancelled) {
            return;
        }
        if (!this.fastPath) {
            synchronized (this) {
                try {
                    if (this.cancelled) {
                        return;
                    }
                    if (this.index == j) {
                        return;
                    }
                    if (this.emitting) {
                        io.reactivex.rxjava3.internal.util.b bVar = this.queue;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.queue = bVar;
                        }
                        bVar.b(obj);
                        return;
                    }
                    this.next = true;
                    this.fastPath = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    public boolean isFull() {
        return get() == 0;
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        if (this.cancelled) {
            return true;
        }
        if (NotificationLite.isComplete(obj)) {
            this.downstream.onComplete();
            return true;
        }
        if (NotificationLite.isError(obj)) {
            this.downstream.onError(NotificationLite.getError(obj));
            return true;
        }
        long j = get();
        if (j == 0) {
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return true;
        }
        this.downstream.onNext(NotificationLite.getValue(obj));
        if (j == Long.MAX_VALUE) {
            return false;
        }
        decrementAndGet();
        return false;
    }
}
