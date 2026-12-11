package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class NaturalOrdering extends AbstractC1253n3 implements Serializable {
    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private static final long serialVersionUID = 0;
    private transient AbstractC1253n3 nullsFirst;
    private transient AbstractC1253n3 nullsLast;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends Comparable<?>> AbstractC1253n3 nullsFirst() {
        AbstractC1253n3 abstractC1253n3 = this.nullsFirst;
        if (abstractC1253n3 != null) {
            return abstractC1253n3;
        }
        AbstractC1253n3 abstractC1253n3NullsFirst = super.nullsFirst();
        this.nullsFirst = abstractC1253n3NullsFirst;
        return abstractC1253n3NullsFirst;
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends Comparable<?>> AbstractC1253n3 nullsLast() {
        AbstractC1253n3 abstractC1253n3 = this.nullsLast;
        if (abstractC1253n3 != null) {
            return abstractC1253n3;
        }
        AbstractC1253n3 abstractC1253n3NullsLast = super.nullsLast();
        this.nullsLast = abstractC1253n3NullsLast;
        return abstractC1253n3NullsLast;
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends Comparable<?>> AbstractC1253n3 reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }
}
