package kotlin.collections.builders;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ListIterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder.BuilderSubList f33840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33841b;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33842d;

    public a(ListBuilder.BuilderSubList builderSubList, int i3) {
        this.f33840a = builderSubList;
        this.f33841b = i3;
        this.f33842d = ((AbstractList) builderSubList).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f33840a.root).modCount != this.f33842d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i3 = this.f33841b;
        this.f33841b = i3 + 1;
        ListBuilder.BuilderSubList builderSubList = this.f33840a;
        builderSubList.add(i3, obj);
        this.c = -1;
        this.f33842d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f33841b < this.f33840a.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f33841b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i3 = this.f33841b;
        ListBuilder.BuilderSubList builderSubList = this.f33840a;
        if (i3 >= builderSubList.length) {
            throw new NoSuchElementException();
        }
        int i10 = this.f33841b;
        this.f33841b = i10 + 1;
        this.c = i10;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f33841b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i3 = this.f33841b;
        if (i3 <= 0) {
            throw new NoSuchElementException();
        }
        int i10 = i3 - 1;
        this.f33841b = i10;
        this.c = i10;
        ListBuilder.BuilderSubList builderSubList = this.f33840a;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f33841b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i3 = this.c;
        if (i3 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        ListBuilder.BuilderSubList builderSubList = this.f33840a;
        builderSubList.remove(i3);
        this.f33841b = this.c;
        this.c = -1;
        this.f33842d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i3 = this.c;
        if (i3 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f33840a.set(i3, obj);
    }
}
