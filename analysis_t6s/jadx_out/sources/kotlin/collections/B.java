package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f33829b;
    public int c;

    public B(Iterator iterator) {
        this.f33828a = 0;
        kotlin.jvm.internal.h.g(iterator, "iterator");
        this.f33829b = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f33828a) {
            case 0:
                return this.f33829b.hasNext();
            case 1:
                break;
            default:
                return this.c > 0 && this.f33829b.hasNext();
        }
        while (true) {
            int i3 = this.c;
            it = this.f33829b;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f33828a) {
            case 0:
                int i3 = this.c;
                this.c = i3 + 1;
                if (i3 >= 0) {
                    return new A(i3, this.f33829b.next());
                }
                t.g0();
                throw null;
            case 1:
                break;
            default:
                int i10 = this.c;
                if (i10 == 0) {
                    throw new NoSuchElementException();
                }
                this.c = i10 - 1;
                return this.f33829b.next();
        }
        while (true) {
            int i11 = this.c;
            it = this.f33829b;
            if (i11 > 0 && it.hasNext()) {
                it.next();
                this.c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f33828a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public B(kotlin.sequences.o oVar) {
        this.f33828a = 2;
        this.c = 10;
        this.f33829b = oVar.f34995a.iterator();
    }

    public B(kotlin.sequences.d dVar) {
        this.f33828a = 1;
        this.f33829b = dVar.f34979a.iterator();
        this.c = dVar.f34980b;
    }
}
