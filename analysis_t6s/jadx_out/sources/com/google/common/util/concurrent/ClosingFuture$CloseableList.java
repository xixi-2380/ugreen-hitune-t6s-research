package com.google.common.util.concurrent;

import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ClosingFuture$CloseableList extends IdentityHashMap<AutoCloseable, Executor> implements Closeable {
    private volatile boolean closed;
    private final C1333v closer;
    private volatile CountDownLatch whenClosed;

    private ClosingFuture$CloseableList() {
        this.closer = new C1333v();
    }

    public void add(AutoCloseable autoCloseable, Executor executor) {
        executor.getClass();
        if (autoCloseable == null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    w.a(autoCloseable, executor);
                } else {
                    put(autoCloseable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <V, U> G applyAsyncClosingFunction(InterfaceC1331t interfaceC1331t, V v3) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            interfaceC1331t.apply();
            M m2 = w.f22113a;
            throw null;
        } catch (Throwable th) {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
            throw th;
        }
    }

    public <V, U> N applyClosingFunction(InterfaceC1332u interfaceC1332u, V v3) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            Object objApply = interfaceC1332u.apply();
            return objApply == null ? K.f22075b : new K(objApply);
        } finally {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                    w.a(entry.getKey(), entry.getValue());
                }
                clear();
                if (this.whenClosed != null) {
                    this.whenClosed.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CountDownLatch whenClosedCountDown() {
        if (this.closed) {
            return new CountDownLatch(0);
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    return new CountDownLatch(0);
                }
                com.google.common.base.y.r(this.whenClosed == null);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.whenClosed = countDownLatch;
                return countDownLatch;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ ClosingFuture$CloseableList(AbstractCallableC1330s abstractCallableC1330s) {
        this();
    }
}
