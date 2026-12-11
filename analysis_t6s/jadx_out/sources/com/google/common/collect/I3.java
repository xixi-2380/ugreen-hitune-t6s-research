package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I3 extends S2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StandardTable f21680e;

    public I3(StandardTable standardTable, Object obj) {
        this.f21680e = standardTable;
        obj.getClass();
        this.f21679d = obj;
    }

    @Override // com.google.common.collect.S2
    public final Set a() {
        return new G3(this, 0);
    }

    @Override // com.google.common.collect.S2
    public final Set b() {
        return new C1234k(this);
    }

    @Override // com.google.common.collect.S2
    public final Collection c() {
        return new H3(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f21680e.contains(obj, this.f21679d);
    }

    public final boolean d(com.google.common.base.w wVar) {
        Iterator it = this.f21680e.backingMap.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map map = (Map) entry.getValue();
            Object obj = this.f21679d;
            Object obj2 = map.get(obj);
            if (obj2 != null && wVar.apply(new ImmutableEntry(entry.getKey(), obj2))) {
                map.remove(obj);
                if (map.isEmpty()) {
                    it.remove();
                }
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.f21680e.get(obj, this.f21679d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f21680e.put(obj, this.f21679d, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return this.f21680e.remove(obj, this.f21679d);
    }
}
