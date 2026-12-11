package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F extends AbstractC1940j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33830a;

    public F(List delegate) {
        kotlin.jvm.internal.h.g(delegate, "delegate");
        this.f33830a = delegate;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        this.f33830a.add(s.r0(i3, this), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f33830a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return this.f33830a.get(s.q0(i3, this));
    }

    @Override // kotlin.collections.AbstractC1940j
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.f33830a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new androidx.compose.runtime.snapshots.B(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new androidx.compose.runtime.snapshots.B(this, 0);
    }

    @Override // kotlin.collections.AbstractC1940j
    public final Object removeAt(int i3) {
        return this.f33830a.remove(s.q0(i3, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        return this.f33830a.set(s.q0(i3, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        return new androidx.compose.runtime.snapshots.B(this, i3);
    }
}
