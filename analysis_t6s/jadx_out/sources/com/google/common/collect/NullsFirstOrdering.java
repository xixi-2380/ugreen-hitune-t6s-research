package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class NullsFirstOrdering<T> extends AbstractC1253n3 implements Serializable {
    private static final long serialVersionUID = 0;
    final AbstractC1253n3 ordering;

    public NullsFirstOrdering(AbstractC1253n3 abstractC1253n3) {
        this.ordering = abstractC1253n3;
    }

    @Override // java.util.Comparator
    public int compare(T t3, T t8) {
        if (t3 == t8) {
            return 0;
        }
        if (t3 == null) {
            return -1;
        }
        if (t8 == null) {
            return 1;
        }
        return this.ordering.compare(t3, t8);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.ordering.equals(((NullsFirstOrdering) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends T> AbstractC1253n3 nullsLast() {
        return this.ordering.nullsLast();
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends T> AbstractC1253n3 reverse() {
        return this.ordering.reverse().nullsLast();
    }

    public String toString() {
        return this.ordering + ".nullsFirst()";
    }

    @Override // com.google.common.collect.AbstractC1253n3
    public <S extends T> AbstractC1253n3 nullsFirst() {
        return this;
    }
}
