package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class O2 extends L2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f21713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L3 f21714b;

    public O2(Map map, L3 l3) {
        map.getClass();
        this.f21713a = map;
        l3.getClass();
        this.f21714b = l3;
    }

    @Override // com.google.common.collect.L2
    public final Iterator a() {
        Iterator it = this.f21713a.entrySet().iterator();
        L3 l3 = this.f21714b;
        l3.getClass();
        return new I2(it, new L3(l3, 2), 1);
    }

    @Override // com.google.common.collect.L2, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f21713a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f21713a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map = this.f21713a;
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return ((com.google.common.base.p) this.f21714b.f21699b).apply(obj2);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f21713a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map map = this.f21713a;
        if (!map.containsKey(obj)) {
            return null;
        }
        return ((com.google.common.base.p) this.f21714b.f21699b).apply(map.remove(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f21713a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C1245m0(this);
    }
}
