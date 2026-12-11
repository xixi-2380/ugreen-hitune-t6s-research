package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReverseOrdering<T> extends AbstractC1253n3 implements Serializable {
    private static final long serialVersionUID = 0;
    final AbstractC1253n3 forwardOrder;

    public ReverseOrdering(AbstractC1253n3 abstractC1253n3) {
        abstractC1253n3.getClass();
        this.forwardOrder = abstractC1253n3;
    }

    @Override // java.util.Comparator
    public int compare(T t3, T t8) {
        return this.forwardOrder.compare(t8, t3);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.forwardOrder.equals(((ReverseOrdering) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E max(E e10, E e11) {
        return (E) this.forwardOrder.min(e10, e11);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E min(E e10, E e11) {
        return (E) this.forwardOrder.max(e10, e11);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends T> AbstractC1253n3 reverse() {
        return this.forwardOrder;
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E max(E e10, E e11, E e12, E... eArr) {
        return (E) this.forwardOrder.min(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E min(E e10, E e11, E e12, E... eArr) {
        return (E) this.forwardOrder.max(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E max(Iterator<E> it) {
        return (E) this.forwardOrder.min(it);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E min(Iterator<E> it) {
        return (E) this.forwardOrder.max(it);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) this.forwardOrder.min(iterable);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) this.forwardOrder.max(iterable);
    }
}
