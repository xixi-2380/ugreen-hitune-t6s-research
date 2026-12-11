package androidx.compose.runtime.snapshots;

import androidx.compose.ui.node.C0784p;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements ListIterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10974b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10976e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(C0784p c0784p, int i3, int i10) {
        this(c0784p, (i10 & 1) != 0 ? 0 : i3, 0, c0784p.f11743d);
        this.f10973a = 1;
    }

    public void a() {
        if (((AbstractList) ((ListBuilder) this.f10976e)).modCount != this.f10975d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f10973a) {
            case 0:
                b();
                p pVar = (p) this.f10976e;
                pVar.add(this.f10974b + 1, obj);
                this.c = -1;
                this.f10974b++;
                this.f10975d = pVar.d();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                ListBuilder listBuilder = (ListBuilder) this.f10976e;
                int i3 = this.f10974b;
                this.f10974b = i3 + 1;
                listBuilder.add(i3, obj);
                this.c = -1;
                this.f10975d = ((AbstractList) listBuilder).modCount;
                return;
        }
    }

    public void b() {
        if (((p) this.f10976e).d() != this.f10975d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10973a) {
            case 0:
                return this.f10974b < ((p) this.f10976e).size() - 1;
            case 1:
                return this.f10974b < this.f10975d;
            default:
                return this.f10974b < ((ListBuilder) this.f10976e).length;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f10973a) {
            case 0:
                return this.f10974b >= 0;
            case 1:
                return this.f10974b > this.c;
            default:
                return this.f10974b > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f10973a) {
            case 0:
                b();
                int i3 = this.f10974b + 1;
                this.c = i3;
                p pVar = (p) this.f10976e;
                q.a(i3, pVar.size());
                Object obj = pVar.get(i3);
                this.f10974b = i3;
                return obj;
            case 1:
                Object[] objArr = ((C0784p) this.f10976e).f11741a;
                int i10 = this.f10974b;
                this.f10974b = i10 + 1;
                Object obj2 = objArr[i10];
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (androidx.compose.ui.o) obj2;
            default:
                a();
                int i11 = this.f10974b;
                ListBuilder listBuilder = (ListBuilder) this.f10976e;
                if (i11 >= listBuilder.length) {
                    throw new NoSuchElementException();
                }
                int i12 = this.f10974b;
                this.f10974b = i12 + 1;
                this.c = i12;
                return listBuilder.backing[this.c];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f10973a) {
            case 0:
                return this.f10974b + 1;
            case 1:
                return this.f10974b - this.c;
            default:
                return this.f10974b;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f10973a) {
            case 0:
                b();
                int i3 = this.f10974b;
                p pVar = (p) this.f10976e;
                q.a(i3, pVar.size());
                int i10 = this.f10974b;
                this.c = i10;
                Object obj = pVar.get(i10);
                this.f10974b--;
                return obj;
            case 1:
                Object[] objArr = ((C0784p) this.f10976e).f11741a;
                int i11 = this.f10974b - 1;
                this.f10974b = i11;
                Object obj2 = objArr[i11];
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (androidx.compose.ui.o) obj2;
            default:
                a();
                int i12 = this.f10974b;
                if (i12 <= 0) {
                    throw new NoSuchElementException();
                }
                int i13 = i12 - 1;
                this.f10974b = i13;
                this.c = i13;
                return ((ListBuilder) this.f10976e).backing[this.c];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i3;
        switch (this.f10973a) {
            case 0:
                return this.f10974b;
            case 1:
                i3 = this.f10974b - this.c;
                break;
            default:
                i3 = this.f10974b;
                break;
        }
        return i3 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f10973a) {
            case 0:
                b();
                p pVar = (p) this.f10976e;
                pVar.remove(this.f10974b);
                this.f10974b--;
                this.c = -1;
                this.f10975d = pVar.d();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ListBuilder listBuilder = (ListBuilder) this.f10976e;
                a();
                int i3 = this.c;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                listBuilder.remove(i3);
                this.f10974b = this.c;
                this.c = -1;
                this.f10975d = ((AbstractList) listBuilder).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f10973a) {
            case 0:
                p pVar = (p) this.f10976e;
                b();
                int i3 = this.c;
                if (i3 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                pVar.set(i3, obj);
                this.f10975d = pVar.d();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                int i10 = this.c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((ListBuilder) this.f10976e).set(i10, obj);
                return;
        }
    }

    public v(C0784p c0784p, int i3, int i10, int i11) {
        this.f10973a = 1;
        this.f10976e = c0784p;
        this.f10974b = i3;
        this.c = i10;
        this.f10975d = i11;
    }

    public v(ListBuilder listBuilder, int i3) {
        this.f10973a = 2;
        this.f10976e = listBuilder;
        this.f10974b = i3;
        this.c = -1;
        this.f10975d = ((AbstractList) listBuilder).modCount;
    }

    public v(p pVar, int i3) {
        this.f10973a = 0;
        this.f10976e = pVar;
        this.f10974b = i3 - 1;
        this.c = -1;
        this.f10975d = pVar.d();
    }
}
