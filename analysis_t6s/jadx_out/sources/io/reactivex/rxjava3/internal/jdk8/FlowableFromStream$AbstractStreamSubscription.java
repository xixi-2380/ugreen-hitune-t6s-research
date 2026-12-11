package io.reactivex.rxjava3.internal.jdk8;

import com.facebook.imagepipeline.nativecode.b;
import com.google.android.exoplayer2.AbstractC1141j;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.d;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableFromStream$AbstractStreamSubscription<T> extends AtomicLong implements d {
    private static final long serialVersionUID = -9082954702547571853L;
    volatile boolean cancelled;
    AutoCloseable closeable;
    Iterator<T> iterator;
    boolean once;

    public FlowableFromStream$AbstractStreamSubscription(Iterator<T> it, AutoCloseable autoCloseable) {
        this.iterator = it;
        this.closeable = autoCloseable;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        request(1L);
    }

    @Override // io.reactivex.rxjava3.operators.g
    public void clear() {
        this.iterator = null;
        AutoCloseable autoCloseable = this.closeable;
        this.closeable = null;
        if (autoCloseable != null) {
            int i3 = a.f32736b;
            try {
                AbstractC1141j.x(autoCloseable);
            } catch (Throwable th) {
                b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        Iterator<T> it = this.iterator;
        if (it == null) {
            return true;
        }
        if (!this.once || it.hasNext()) {
            return false;
        }
        clear();
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean offer(T t3) {
        throw new UnsupportedOperationException();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public T poll() {
        Iterator<T> it = this.iterator;
        if (it == null) {
            return null;
        }
        if (!this.once) {
            this.once = true;
        } else if (!it.hasNext()) {
            clear();
            return null;
        }
        T next = this.iterator.next();
        Objects.requireNonNull(next, "The Stream's Iterator.next() returned a null value");
        return next;
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j) == 0) {
            run(j);
        }
    }

    @Override // io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        if ((i3 & 1) == 0) {
            return 0;
        }
        lazySet(Long.MAX_VALUE);
        return 1;
    }

    public abstract void run(long j);

    public boolean offer(T t3, T t8) {
        throw new UnsupportedOperationException();
    }
}
