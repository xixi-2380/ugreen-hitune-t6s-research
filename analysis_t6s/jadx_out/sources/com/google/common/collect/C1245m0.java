package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1245m0 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21920b;

    public /* synthetic */ C1245m0(Object obj, int i3) {
        this.f21919a = i3;
        this.f21920b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f21919a) {
            case 0:
                ((CompactHashMap) this.f21920b).clear();
                break;
            case 1:
                ((MapMakerInternalMap) this.f21920b).clear();
                break;
            case 2:
                ((M) this.f21920b).clear();
                break;
            default:
                ((Map) this.f21920b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f21919a) {
            case 1:
                return ((MapMakerInternalMap) this.f21920b).containsValue(obj);
            case 2:
                return ((M) this.f21920b).containsValue(obj);
            case 3:
                return ((Map) this.f21920b).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f21919a) {
            case 1:
                return ((MapMakerInternalMap) this.f21920b).isEmpty();
            case 2:
            default:
                return super.isEmpty();
            case 3:
                return ((Map) this.f21920b).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f21919a) {
            case 0:
                return ((CompactHashMap) this.f21920b).valuesIterator();
            case 1:
                return new C1212f2((MapMakerInternalMap) this.f21920b, 2);
            case 2:
                return ((M) this.f21920b).valuesIterator();
            default:
                return new L(((Map) this.f21920b).entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f21919a) {
            case 3:
                Map map = (Map) this.f21920b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (com.google.common.base.y.u(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f21919a) {
            case 3:
                Map map = (Map) this.f21920b;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f21919a) {
            case 3:
                Map map = (Map) this.f21920b;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f21919a) {
            case 0:
                return ((CompactHashMap) this.f21920b).size();
            case 1:
                return ((MapMakerInternalMap) this.f21920b).size();
            case 2:
                return ((M) this.f21920b).size();
            default:
                return ((Map) this.f21920b).size();
        }
    }

    public C1245m0(Map map) {
        this.f21919a = 3;
        this.f21920b = map;
    }
}
