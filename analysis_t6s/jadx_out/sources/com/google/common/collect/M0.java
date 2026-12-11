package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class M0 extends E0 implements Set {
    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return AbstractC1187a2.z(this, obj);
    }

    public int standardHashCode() {
        return AbstractC1187a2.G(this);
    }

    @Override // com.google.common.collect.E0
    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return AbstractC1187a2.X(this, collection);
    }
}
