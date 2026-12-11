package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Suppliers$MemoizingSupplier<T> implements C, Serializable {
    private static final long serialVersionUID = 0;
    final C delegate;
    volatile transient boolean initialized;
    private transient Object lock = new Object();
    transient T value;

    public Suppliers$MemoizingSupplier(C c) {
        c.getClass();
        this.delegate = c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.lock = new Object();
    }

    @Override // com.google.common.base.C
    public T get() {
        if (!this.initialized) {
            synchronized (this.lock) {
                try {
                    if (!this.initialized) {
                        T t3 = (T) this.delegate.get();
                        this.value = t3;
                        this.initialized = true;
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
        return androidx.compose.foundation.text.o.s(new StringBuilder("Suppliers.memoize("), this.initialized ? androidx.compose.foundation.text.o.s(new StringBuilder("<supplier that returned "), this.value, ">") : this.delegate, ")");
    }
}
