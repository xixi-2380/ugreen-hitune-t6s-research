package androidx.compose.runtime.collection;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ListIterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10718b;

    public c(List list, int i3) {
        this.f10717a = list;
        this.f10718b = i3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f10717a.add(this.f10718b, obj);
        this.f10718b++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10718b < this.f10717a.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10718b > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i3 = this.f10718b;
        this.f10718b = i3 + 1;
        return this.f10717a.get(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10718b;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i3 = this.f10718b - 1;
        this.f10718b = i3;
        return this.f10717a.get(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10718b - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i3 = this.f10718b - 1;
        this.f10718b = i3;
        this.f10717a.remove(i3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f10717a.set(this.f10718b, obj);
    }
}
