package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Functions$SupplierFunction<F, T> implements p, Serializable {
    private static final long serialVersionUID = 0;
    private final C supplier;

    @Override // com.google.common.base.p
    public T apply(F f10) {
        return (T) this.supplier.get();
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        return "Functions.forSupplier(" + this.supplier + ")";
    }

    private Functions$SupplierFunction(C c) {
        c.getClass();
        this.supplier = c;
    }
}
