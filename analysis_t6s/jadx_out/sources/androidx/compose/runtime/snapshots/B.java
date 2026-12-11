package androidx.compose.runtime.snapshots;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.F;
import kotlin.collections.G;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements ListIterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10896a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10897b;
    public final /* synthetic */ Object c;

    public B(G g3, int i3) {
        this.c = g3;
        this.f10897b = ((List) g3.f33832b).listIterator(kotlin.collections.s.r0(i3, g3));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f10896a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ListIterator listIterator = (ListIterator) this.f10897b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10896a) {
            case 0:
                return ((Ref$IntRef) this.f10897b).element < ((C) this.c).f10900d - 1;
            case 1:
                return ((ListIterator) this.f10897b).hasPrevious();
            default:
                return ((ListIterator) this.f10897b).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f10896a) {
            case 0:
                return ((Ref$IntRef) this.f10897b).element >= 0;
            case 1:
                return ((ListIterator) this.f10897b).hasNext();
            default:
                return ((ListIterator) this.f10897b).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f10896a) {
            case 0:
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.f10897b;
                int i3 = ref$IntRef.element + 1;
                C c = (C) this.c;
                q.a(i3, c.f10900d);
                ref$IntRef.element = i3;
                return c.get(i3);
            case 1:
                return ((ListIterator) this.f10897b).previous();
            default:
                return ((ListIterator) this.f10897b).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f10896a) {
            case 0:
                return ((Ref$IntRef) this.f10897b).element + 1;
            case 1:
                F f10 = (F) this.c;
                return kotlin.collections.t.a0(f10) - ((ListIterator) this.f10897b).previousIndex();
            default:
                G g3 = (G) this.c;
                return kotlin.collections.t.a0(g3) - ((ListIterator) this.f10897b).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f10896a) {
            case 0:
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.f10897b;
                int i3 = ref$IntRef.element;
                C c = (C) this.c;
                q.a(i3, c.f10900d);
                ref$IntRef.element = i3 - 1;
                return c.get(i3);
            case 1:
                return ((ListIterator) this.f10897b).next();
            default:
                return ((ListIterator) this.f10897b).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f10896a) {
            case 0:
                return ((Ref$IntRef) this.f10897b).element;
            case 1:
                F f10 = (F) this.c;
                return kotlin.collections.t.a0(f10) - ((ListIterator) this.f10897b).nextIndex();
            default:
                G g3 = (G) this.c;
                return kotlin.collections.t.a0(g3) - ((ListIterator) this.f10897b).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f10896a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ((ListIterator) this.f10897b).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f10896a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ((ListIterator) this.f10897b).set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public B(F f10, int i3) {
        this.c = f10;
        this.f10897b = f10.f33830a.listIterator(kotlin.collections.s.r0(i3, f10));
    }

    public B(Ref$IntRef ref$IntRef, C c) {
        this.f10897b = ref$IntRef;
        this.c = c;
    }
}
