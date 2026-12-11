package com.google.common.collect;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class K2 extends AbstractC1312z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21692a;

    public abstract Map a();

    public abstract InterfaceC1208e3 b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f21692a) {
            case 0:
                a().clear();
                break;
            case 1:
                b().clear();
                break;
            default:
                b().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f21692a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object objA0 = AbstractC1187a2.a0(key, a());
                    if (com.google.common.base.y.u(objA0, entry.getValue()) && (objA0 != null || a().containsKey(key))) {
                        return true;
                    }
                }
                return false;
            case 1:
                return b().contains(obj);
            default:
                if (obj instanceof InterfaceC1203d3) {
                    InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) obj;
                    if (interfaceC1203d3.getCount() > 0 && b().count(interfaceC1203d3.getElement()) == interfaceC1203d3.getCount()) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f21692a) {
            case 1:
                return b().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f21692a) {
            case 0:
                return a().isEmpty();
            case 1:
                return b().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f21692a) {
            case 0:
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    return a().keySet().remove(((Map.Entry) obj).getKey());
                }
                return false;
            case 1:
                return b().remove(obj, Integer.MAX_VALUE) > 0;
            default:
                if (!(obj instanceof InterfaceC1203d3)) {
                    return false;
                }
                InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) obj;
                Object element = interfaceC1203d3.getElement();
                int count = interfaceC1203d3.getCount();
                if (count != 0) {
                    return b().setCount(element, count, 0);
                }
                return false;
        }
    }

    @Override // com.google.common.collect.AbstractC1312z3, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f21692a) {
            case 0:
                try {
                    collection.getClass();
                    return AbstractC1187a2.X(this, collection);
                } catch (UnsupportedOperationException unused) {
                    return AbstractC1187a2.Y(this, collection.iterator());
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.AbstractC1312z3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f21692a) {
            case 0:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet(AbstractC1187a2.l(collection.size()));
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    return a().keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        switch (this.f21692a) {
            case 0:
                return a().size();
            default:
                return b().entrySet().size();
        }
    }
}
