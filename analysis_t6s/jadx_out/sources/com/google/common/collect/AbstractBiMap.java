package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractBiMap<K, V> extends G0 implements X, Serializable {
    private static final long serialVersionUID = 0;
    private transient Map<K, V> delegate;
    private transient Set<Map.Entry<K, V>> entrySet;

    @RetainedWith
    transient AbstractBiMap<V, K> inverse;
    private transient Set<K> keySet;
    private transient Set<V> valueSet;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Inverse<K, V> extends AbstractBiMap<K, V> {
        private static final long serialVersionUID = 0;

        public Inverse(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            setInverse((AbstractBiMap) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        public K checkKey(K k) {
            return this.inverse.checkValue(k);
        }

        @Override // com.google.common.collect.AbstractBiMap
        public V checkValue(V v3) {
            return this.inverse.checkKey(v3);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.K0
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.G0, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    private AbstractBiMap(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
        this.delegate = map;
        this.inverse = abstractBiMap;
    }

    private V putInBothMaps(K k, V v3, boolean z10) {
        checkKey(k);
        checkValue(v3);
        boolean zContainsKey = containsKey(k);
        if (zContainsKey && com.google.common.base.y.u(v3, get(k))) {
            return v3;
        }
        if (z10) {
            inverse().remove(v3);
        } else {
            com.google.common.base.y.i(!containsValue(v3), "value already present: %s", v3);
        }
        V vPut = this.delegate.put(k, v3);
        updateInverseMap(k, zContainsKey, vPut, v3);
        return vPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V removeFromBothMaps(Object obj) {
        V vRemove = this.delegate.remove(obj);
        removeFromInverseMap(vRemove);
        return vRemove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFromInverseMap(V v3) {
        this.inverse.delegate.remove(v3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInverseMap(K k, boolean z10, V v3, V v8) {
        if (z10) {
            removeFromInverseMap(v3);
        }
        this.inverse.delegate.put(v8, k);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public boolean containsValue(Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C1194c c1194c = new C1194c(this, 0);
        this.entrySet = c1194c;
        return c1194c;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new C1184a(this, this.delegate.entrySet().iterator());
    }

    @Override // com.google.common.collect.X
    public V forcePut(K k, V v3) {
        return putInBothMaps(k, v3, true);
    }

    @Override // com.google.common.collect.X
    public X inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C1199d c1199d = new C1199d(this, 0);
        this.keySet = c1199d;
        return c1199d;
    }

    public AbstractBiMap<V, K> makeInverse(Map<V, K> map) {
        return new Inverse(map, this);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public V put(K k, V v3) {
        return putInBothMaps(k, v3, false);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public V remove(Object obj) {
        if (containsKey(obj)) {
            return removeFromBothMaps(obj);
        }
        return null;
    }

    public void setDelegates(Map<K, V> map, Map<V, K> map2) {
        com.google.common.base.y.r(this.delegate == null);
        com.google.common.base.y.r(this.inverse == null);
        com.google.common.base.y.f(map.isEmpty());
        com.google.common.base.y.f(map2.isEmpty());
        com.google.common.base.y.f(map != map2);
        this.delegate = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(AbstractBiMap<V, K> abstractBiMap) {
        this.inverse = abstractBiMap;
    }

    @Override // com.google.common.collect.K0
    public Map<K, V> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        C1194c c1194c = new C1194c(this, 1);
        this.valueSet = c1194c;
        return c1194c;
    }

    public AbstractBiMap(Map<K, V> map, Map<V, K> map2) {
        setDelegates(map, map2);
    }

    public /* synthetic */ AbstractBiMap(Map map, AbstractBiMap abstractBiMap, C1184a c1184a) {
        this(map, abstractBiMap);
    }

    public K checkKey(K k) {
        return k;
    }

    public V checkValue(V v3) {
        return v3;
    }
}
