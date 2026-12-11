package com.google.common.collect;

import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class MultimapBuilder$EnumSetSupplier<V extends Enum<V>> implements com.google.common.base.C, Serializable {
    private final Class<V> clazz;

    public MultimapBuilder$EnumSetSupplier(Class<V> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    @Override // com.google.common.base.C
    public Set<V> get() {
        return EnumSet.noneOf(this.clazz);
    }
}
