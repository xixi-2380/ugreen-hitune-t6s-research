package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ExplicitOrdering<T> extends AbstractC1253n3 implements Serializable {
    private static final long serialVersionUID = 0;
    final ImmutableMap<T, Integer> rankMap;

    public ExplicitOrdering(List<T> list) {
        this(AbstractC1187a2.H(list));
    }

    private int rank(final T t3) {
        Integer num = this.rankMap.get(t3);
        if (num != null) {
            return num.intValue();
        }
        throw new ClassCastException(t3) { // from class: com.google.common.collect.Ordering$IncomparableValueException
            private static final long serialVersionUID = 0;
            final Object value;

            {
                super(androidx.media3.common.d.f(t3, "Cannot compare value: "));
                this.value = t3;
            }
        };
    }

    @Override // java.util.Comparator
    public int compare(T t3, T t8) {
        return rank(t3) - rank(t8);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.rankMap.equals(((ExplicitOrdering) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public ExplicitOrdering(ImmutableMap<T, Integer> immutableMap) {
        this.rankMap = immutableMap;
    }
}
