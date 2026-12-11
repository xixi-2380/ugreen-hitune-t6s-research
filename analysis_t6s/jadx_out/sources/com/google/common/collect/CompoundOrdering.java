package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CompoundOrdering<T> extends AbstractC1253n3 implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<? super T>[] comparators;

    public CompoundOrdering(Iterable<? extends Comparator<? super T>> iterable) {
        this.comparators = (Comparator[]) (iterable instanceof Collection ? (Collection) iterable : AbstractC1187a2.O(iterable.iterator())).toArray(new Comparator[0]);
    }

    @Override // java.util.Comparator
    public int compare(T t3, T t8) {
        int i3 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.comparators;
            if (i3 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i3].compare(t3, t8);
            if (iCompare != 0) {
                return iCompare;
            }
            i3++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.comparators, ((CompoundOrdering) obj).comparators);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        return androidx.appcompat.widget.d1.p(Arrays.toString(this.comparators), ")", new StringBuilder("Ordering.compound("));
    }

    public CompoundOrdering(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.comparators = new Comparator[]{comparator, comparator2};
    }
}
