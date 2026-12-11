package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReverseNaturalOrdering extends AbstractC1253n3 implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends Comparable<?>> AbstractC1253n3 reverse() {
        return AbstractC1253n3.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E max(E e10, E e11) {
        return (E) NaturalOrdering.INSTANCE.min(e10, e11);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E min(E e10, E e11) {
        return (E) NaturalOrdering.INSTANCE.max(e10, e11);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E max(E e10, E e11, E e12, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.min(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E min(E e10, E e11, E e12, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.max(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.min(it);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.max(it);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }
}
