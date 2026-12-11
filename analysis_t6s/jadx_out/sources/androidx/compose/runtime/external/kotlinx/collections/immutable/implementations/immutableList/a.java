package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10726b;

    public a(int i3, int i10) {
        this.f10725a = i3;
        this.f10726b = i10;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10725a < this.f10726b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10725a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10725a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10725a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
