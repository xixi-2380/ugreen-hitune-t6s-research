package com.google.common.collect;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1236k1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n4 f21903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21904b = null;
    public n4 c = J1.f21684d;

    public C1236k1(ImmutableMultimap immutableMultimap) {
        this.f21903a = immutableMultimap.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext() || this.f21903a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f21903a.next();
            this.f21904b = entry.getKey();
            this.c = ((ImmutableCollection) entry.getValue()).iterator();
        }
        Object obj = this.f21904b;
        Objects.requireNonNull(obj);
        return new ImmutableEntry(obj, this.c.next());
    }
}
