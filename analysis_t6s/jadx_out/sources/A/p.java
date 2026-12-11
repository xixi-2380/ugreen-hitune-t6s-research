package A;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f37a = o.f33e.f36d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38b;
    public int c;

    public final void a(Object[] objArr, int i3, int i10) {
        this.f37a = objArr;
        this.f38b = i3;
        this.c = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.f38b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
