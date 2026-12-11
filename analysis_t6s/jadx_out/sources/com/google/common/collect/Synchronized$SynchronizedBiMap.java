package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedBiMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements X, Serializable {
    private static final long serialVersionUID = 0;

    @RetainedWith
    private transient X inverse;
    private transient Set<V> valueSet;

    @Override // com.google.common.collect.X
    public V forcePut(K k, V v3) {
        V v8;
        synchronized (this.mutex) {
            v8 = (V) delegate().forcePut(k, v3);
        }
        return v8;
    }

    @Override // com.google.common.collect.X
    public X inverse() {
        X x;
        synchronized (this.mutex) {
            try {
                if (this.inverse == null) {
                    this.inverse = new Synchronized$SynchronizedBiMap(delegate().inverse(), this.mutex, this);
                }
                x = this.inverse;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x;
    }

    private Synchronized$SynchronizedBiMap(X x, Object obj, X x8) {
        super(x, obj);
        this.inverse = x8;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
    public Set<V> values() {
        Set<V> set;
        synchronized (this.mutex) {
            try {
                if (this.valueSet == null) {
                    this.valueSet = new Synchronized$SynchronizedSet(delegate().values(), this.mutex);
                }
                set = this.valueSet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, com.google.common.collect.Synchronized$SynchronizedObject
    public X delegate() {
        return (X) super.delegate();
    }
}
