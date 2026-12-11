package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Suppliers$ThreadSafeSupplier<T> implements C, Serializable {
    private static final long serialVersionUID = 0;
    final C delegate;

    public Suppliers$ThreadSafeSupplier(C c) {
        c.getClass();
        this.delegate = c;
    }

    @Override // com.google.common.base.C
    public T get() {
        T t3;
        synchronized (this.delegate) {
            t3 = (T) this.delegate.get();
        }
        return t3;
    }

    public String toString() {
        return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
    }
}
