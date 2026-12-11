package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1214g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f21848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21849b = null;
    public Collection c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f21850d = Iterators$EmptyModifiableIterator.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f21852f;

    public C1214g(AbstractMapBasedMultimap abstractMapBasedMultimap, int i3) {
        this.f21852f = i3;
        this.f21851e = abstractMapBasedMultimap;
        this.f21848a = abstractMapBasedMultimap.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21848a.hasNext() || this.f21850d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f21850d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f21848a.next();
            this.f21849b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.c = collection;
            this.f21850d = collection.iterator();
        }
        Object obj = this.f21849b;
        Object next = this.f21850d.next();
        switch (this.f21852f) {
            case 0:
                return new ImmutableEntry(obj, next);
            default:
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f21850d.remove();
        Collection collection = this.c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f21848a.remove();
        }
        AbstractMapBasedMultimap.access$210(this.f21851e);
    }
}
