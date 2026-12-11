package Sc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4737b = true;
    public final Object c;

    public /* synthetic */ p(Object obj, int i3) {
        this.f4736a = i3;
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4736a) {
            case 0:
                break;
        }
        return this.f4737b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4736a) {
            case 0:
                if (!this.f4737b) {
                    throw new NoSuchElementException();
                }
                this.f4737b = false;
                return ((q) this.c).f4738a;
            default:
                if (!this.f4737b) {
                    throw new NoSuchElementException();
                }
                this.f4737b = false;
                return this.c;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4736a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException();
        }
    }
}
