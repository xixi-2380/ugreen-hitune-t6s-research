package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Suppliers$ExpiringMemoizingSupplier<T> implements C, Serializable {
    private static final long serialVersionUID = 0;
    final C delegate;
    final long durationNanos;
    volatile transient long expirationNanos;
    private transient Object lock = new Object();
    volatile transient T value;

    public Suppliers$ExpiringMemoizingSupplier(C c, long j) {
        this.delegate = c;
        this.durationNanos = j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.lock = new Object();
    }

    @Override // com.google.common.base.C
    public T get() {
        long j = this.expirationNanos;
        long jNanoTime = System.nanoTime();
        if (j == 0 || jNanoTime - j >= 0) {
            synchronized (this.lock) {
                try {
                    if (j == this.expirationNanos) {
                        T t3 = (T) this.delegate.get();
                        this.value = t3;
                        long j2 = jNanoTime + this.durationNanos;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.expirationNanos = j2;
                        return t3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Suppliers.memoizeWithExpiration(");
        sb2.append(this.delegate);
        sb2.append(", ");
        return D0.c.n(sb2, ", NANOS)", this.durationNanos);
    }
}
