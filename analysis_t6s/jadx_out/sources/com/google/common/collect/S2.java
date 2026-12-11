package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class S2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f21739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set f21740b;
    public transient Collection c;

    public abstract Set a();

    public Set b() {
        return new G3(this);
    }

    public Collection c() {
        return new C1245m0(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f21739a;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.f21739a = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set keySet() {
        Set set = this.f21740b;
        if (set != null) {
            return set;
        }
        Set setB = b();
        this.f21740b = setB;
        return setB;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.c;
        if (collection != null) {
            return collection;
        }
        Collection collectionC = c();
        this.c = collectionC;
        return collectionC;
    }
}
