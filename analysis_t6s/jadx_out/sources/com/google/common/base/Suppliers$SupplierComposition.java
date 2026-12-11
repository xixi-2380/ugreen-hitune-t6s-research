package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Suppliers$SupplierComposition<F, T> implements C, Serializable {
    private static final long serialVersionUID = 0;
    final p function;
    final C supplier;

    public Suppliers$SupplierComposition(p pVar, C c) {
        pVar.getClass();
        this.function = pVar;
        c.getClass();
        this.supplier = c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierComposition) {
            Suppliers$SupplierComposition suppliers$SupplierComposition = (Suppliers$SupplierComposition) obj;
            if (this.function.equals(suppliers$SupplierComposition.function) && this.supplier.equals(suppliers$SupplierComposition.supplier)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.base.C
    public T get() {
        return (T) this.function.apply(this.supplier.get());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.supplier});
    }

    public String toString() {
        return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
    }
}
