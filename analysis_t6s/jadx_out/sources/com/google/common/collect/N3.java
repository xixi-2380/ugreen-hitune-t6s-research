package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class N3 extends L2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f21707b;
    public final /* synthetic */ StandardTable c;

    public N3(StandardTable standardTable, Object obj) {
        this.c = standardTable;
        obj.getClass();
        this.f21706a = obj;
    }

    @Override // com.google.common.collect.L2
    public final Iterator a() {
        d();
        Map map = this.f21707b;
        return map == null ? Iterators$EmptyModifiableIterator.INSTANCE : new com.google.common.base.k(this, map.entrySet().iterator());
    }

    public Map b() {
        return (Map) this.c.backingMap.get(this.f21706a);
    }

    public void c() {
        d();
        Map map = this.f21707b;
        if (map == null || !map.isEmpty()) {
            return;
        }
        this.c.backingMap.remove(this.f21706a);
        this.f21707b = null;
    }

    @Override // com.google.common.collect.L2, java.util.AbstractMap, java.util.Map
    public final void clear() {
        d();
        Map map = this.f21707b;
        if (map != null) {
            map.clear();
        }
        c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map map;
        d();
        return (obj == null || (map = this.f21707b) == null || !AbstractC1187a2.Z(obj, map)) ? false : true;
    }

    public final void d() {
        Map map = this.f21707b;
        if (map == null || (map.isEmpty() && this.c.backingMap.containsKey(this.f21706a))) {
            this.f21707b = b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map;
        d();
        if (obj == null || (map = this.f21707b) == null) {
            return null;
        }
        return AbstractC1187a2.a0(obj, map);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        Map map = this.f21707b;
        return (map == null || map.isEmpty()) ? this.c.put(this.f21706a, obj, obj2) : this.f21707b.put(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        d();
        Map map = this.f21707b;
        Object objRemove = null;
        if (map == null) {
            return null;
        }
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        c();
        return objRemove;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        Map map = this.f21707b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
