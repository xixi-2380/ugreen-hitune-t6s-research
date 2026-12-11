package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1184a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry f21790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f21791b;
    public final /* synthetic */ AbstractBiMap c;

    public C1184a(AbstractBiMap abstractBiMap, Iterator it) {
        this.f21791b = it;
        this.c = abstractBiMap;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21791b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f21791b.next();
        this.f21790a = entry;
        return new C1189b(this.c, entry, 0);
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.f21790a;
        if (entry == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Object value = entry.getValue();
        this.f21791b.remove();
        this.c.removeFromInverseMap(value);
        this.f21790a = null;
    }
}
