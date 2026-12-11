package androidx.collection;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8087a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.sequences.k f8088b;
    public final /* synthetic */ w c;

    public u(w wVar) {
        this.c = wVar;
        this.f8088b = p289y3.a.I(new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(wVar, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8088b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f8088b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i3 = this.f8087a;
        if (i3 != -1) {
            this.c.k(i3);
            this.f8087a = -1;
        }
    }
}
