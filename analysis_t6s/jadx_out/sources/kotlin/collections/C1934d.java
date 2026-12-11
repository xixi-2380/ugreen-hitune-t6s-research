package kotlin.collections;

import androidx.core.view.C0896t;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: kotlin.collections.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1934d extends C0896t implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1936f f33848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1934d(AbstractC1936f abstractC1936f, int i3) {
        super(abstractC1936f, 2);
        this.f33848d = abstractC1936f;
        C1933c c1933c = AbstractC1936f.Companion;
        int size = abstractC1936f.size();
        c1933c.getClass();
        C1933c.c(i3, size);
        this.f12790b = i3;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12790b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12790b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f12790b - 1;
        this.f12790b = i3;
        return this.f33848d.get(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12790b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
