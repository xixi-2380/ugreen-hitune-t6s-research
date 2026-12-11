package com.google.common.collect;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class MultimapBuilder$LinkedHashSetSupplier<V> implements com.google.common.base.C, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$LinkedHashSetSupplier(int i3) {
        AbstractC1187a2.o(i3, "expectedValuesPerKey");
        this.expectedValuesPerKey = i3;
    }

    @Override // com.google.common.base.C
    public Set<V> get() {
        return CompactLinkedHashSet.createWithExpectedSize(this.expectedValuesPerKey);
    }
}
