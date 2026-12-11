package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class L implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f34504a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34504a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f34504a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
