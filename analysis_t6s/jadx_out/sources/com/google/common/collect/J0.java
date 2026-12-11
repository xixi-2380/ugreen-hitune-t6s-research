package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class J0 extends E0 implements InterfaceC1208e3 {
    @Override // com.google.common.collect.InterfaceC1208e3
    public int add(Object obj, int i3) {
        return delegate().add(obj, i3);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        return delegate().count(obj);
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public abstract InterfaceC1208e3 delegate();

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        return delegate().remove(obj, i3);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int setCount(Object obj, int i3) {
        return delegate().setCount(obj, i3);
    }

    public boolean standardAdd(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // com.google.common.collect.E0
    public boolean standardAddAll(Collection<Object> collection) {
        return AbstractC1187a2.i(this, collection);
    }

    @Override // com.google.common.collect.E0
    public void standardClear() {
        AbstractC1187a2.s(entrySet().iterator());
    }

    @Override // com.google.common.collect.E0
    public boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    public int standardCount(Object obj) {
        for (InterfaceC1203d3 interfaceC1203d3 : entrySet()) {
            if (com.google.common.base.y.u(interfaceC1203d3.getElement(), obj)) {
                return interfaceC1203d3.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(Object obj) {
        return AbstractC1187a2.y(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<Object> standardIterator() {
        return AbstractC1187a2.J(this);
    }

    @Override // com.google.common.collect.E0
    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // com.google.common.collect.E0
    public boolean standardRemoveAll(Collection<?> collection) {
        if (collection instanceof InterfaceC1208e3) {
            collection = ((InterfaceC1208e3) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // com.google.common.collect.E0
    public boolean standardRetainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof InterfaceC1208e3) {
            collection = ((InterfaceC1208e3) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean standardSetCount(Object obj, int i3, int i10) {
        return AbstractC1187a2.b0(this, obj, i3, i10);
    }

    public int standardSize() {
        Iterator it = entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) ((InterfaceC1203d3) it.next()).getCount();
        }
        return com.google.common.primitives.h.h(count);
    }

    @Override // com.google.common.collect.E0
    public String standardToString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public boolean setCount(Object obj, int i3, int i10) {
        return delegate().setCount(obj, i3, i10);
    }

    public int standardSetCount(Object obj, int i3) {
        AbstractC1187a2.o(i3, "count");
        int iCount = count(obj);
        int i10 = i3 - iCount;
        if (i10 > 0) {
            add(obj, i10);
            return iCount;
        }
        if (i10 < 0) {
            remove(obj, -i10);
        }
        return iCount;
    }
}
