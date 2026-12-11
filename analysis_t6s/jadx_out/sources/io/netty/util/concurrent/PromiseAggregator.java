package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class PromiseAggregator<V, F extends Future<V>> implements GenericFutureListener<F> {
    private final Promise<?> aggregatePromise;
    private final boolean failPending;
    private Set<Promise<V>> pendingPromises;

    public PromiseAggregator(Promise<Void> promise, boolean z10) {
        if (promise == null) {
            throw new NullPointerException("aggregatePromise");
        }
        this.aggregatePromise = promise;
        this.failPending = z10;
    }

    @SafeVarargs
    public final PromiseAggregator<V, F> add(Promise<V>... promiseArr) {
        if (promiseArr == null) {
            throw new NullPointerException("promises");
        }
        if (promiseArr.length == 0) {
            return this;
        }
        synchronized (this) {
            try {
                if (this.pendingPromises == null) {
                    this.pendingPromises = new LinkedHashSet(promiseArr.length > 1 ? promiseArr.length : 2);
                }
                for (Promise<V> promise : promiseArr) {
                    if (promise != null) {
                        this.pendingPromises.add(promise);
                        promise.addListener((GenericFutureListener) this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public synchronized void operationComplete(F f10) throws Exception {
        try {
            Set<Promise<V>> set = this.pendingPromises;
            if (set == null) {
                this.aggregatePromise.setSuccess(null);
            } else {
                set.remove(f10);
                if (!f10.isSuccess()) {
                    Throwable thCause = f10.cause();
                    this.aggregatePromise.setFailure(thCause);
                    if (this.failPending) {
                        Iterator<Promise<V>> it = this.pendingPromises.iterator();
                        while (it.hasNext()) {
                            it.next().setFailure(thCause);
                        }
                    }
                } else if (this.pendingPromises.isEmpty()) {
                    this.aggregatePromise.setSuccess(null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public PromiseAggregator(Promise<Void> promise) {
        this(promise, true);
    }
}
