package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f34996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f34997b;

    public p(q qVar) {
        this.f34997b = qVar;
        this.f34996a = qVar.f34998a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34996a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f34997b.f34999b.invoke(this.f34996a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
