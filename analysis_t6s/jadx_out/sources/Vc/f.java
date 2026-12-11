package Vc;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5389b;
    public final /* synthetic */ g c;

    public f(g gVar) {
        this.c = gVar;
        this.f5389b = ((AbstractList) gVar).modCount;
    }

    public final void a() {
        g gVar = this.c;
        int i3 = ((AbstractList) gVar).modCount;
        int i10 = this.f5389b;
        if (i3 == i10) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) gVar).modCount + "; expected: " + i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f5388a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5388a) {
            throw new NoSuchElementException();
        }
        this.f5388a = true;
        a();
        return this.c.f5391b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.c.clear();
    }
}
