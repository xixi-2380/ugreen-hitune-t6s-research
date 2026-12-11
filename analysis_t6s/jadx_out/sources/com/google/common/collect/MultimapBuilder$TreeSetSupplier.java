package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class MultimapBuilder$TreeSetSupplier<V> implements com.google.common.base.C, Serializable {
    private final Comparator<? super V> comparator;

    public MultimapBuilder$TreeSetSupplier(Comparator<? super V> comparator) {
        comparator.getClass();
        this.comparator = comparator;
    }

    @Override // com.google.common.base.C
    public SortedSet<V> get() {
        return new TreeSet(this.comparator);
    }
}
