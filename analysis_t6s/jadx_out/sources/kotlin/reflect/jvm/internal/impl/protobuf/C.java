package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.k f34483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f34484b;
    public int c;

    public C(D d10) {
        com.google.common.base.k kVar = new com.google.common.base.k(d10);
        this.f34483a = kVar;
        this.f34484b = new v(kVar.a());
        this.c = d10.f34486b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f34484b.hasNext()) {
            this.f34484b = new v(this.f34483a.a());
        }
        this.c--;
        return Byte.valueOf(this.f34484b.nextByte());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
