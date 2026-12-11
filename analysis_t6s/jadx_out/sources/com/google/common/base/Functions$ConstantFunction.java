package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Functions$ConstantFunction<E> implements p, Serializable {
    private static final long serialVersionUID = 0;
    private final E value;

    public Functions$ConstantFunction(E e10) {
        this.value = e10;
    }

    @Override // com.google.common.base.p
    public E apply(Object obj) {
        return this.value;
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return y.u(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e10 = this.value;
        if (e10 == null) {
            return 0;
        }
        return e10.hashCode();
    }

    public String toString() {
        return androidx.compose.foundation.text.o.s(new StringBuilder("Functions.constant("), this.value, ")");
    }
}
