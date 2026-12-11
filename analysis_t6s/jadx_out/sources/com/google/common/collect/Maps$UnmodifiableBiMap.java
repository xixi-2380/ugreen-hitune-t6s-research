package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Maps$UnmodifiableBiMap<K, V> extends G0 implements X, Serializable {
    private static final long serialVersionUID = 0;
    final X delegate;

    @RetainedWith
    X inverse;
    final Map<K, V> unmodifiableMap;
    transient Set<V> values;

    public Maps$UnmodifiableBiMap(X x, X x8) {
        this.unmodifiableMap = Collections.unmodifiableMap(x);
        this.delegate = x;
        this.inverse = x8;
    }

    @Override // com.google.common.collect.X
    public V forcePut(K k, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.X
    public X inverse() {
        X x = this.inverse;
        if (x != null) {
            return x;
        }
        Maps$UnmodifiableBiMap maps$UnmodifiableBiMap = new Maps$UnmodifiableBiMap(this.delegate.inverse(), this);
        this.inverse = maps$UnmodifiableBiMap;
        return maps$UnmodifiableBiMap;
    }

    @Override // com.google.common.collect.K0
    public Map<K, V> delegate() {
        return this.unmodifiableMap;
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public Set<V> values() {
        Set<V> set = this.values;
        if (set != null) {
            return set;
        }
        Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.values());
        this.values = setUnmodifiableSet;
        return setUnmodifiableSet;
    }
}
